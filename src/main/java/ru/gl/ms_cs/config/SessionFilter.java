package ru.gl.ms_cs.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.web.filter.OncePerRequestFilter;
import ru.gl.ms_cs.dto.auth.AuthInfo;
import ru.gl.ms_cs.entity.Session;
import ru.gl.ms_cs.repository.SessionRep;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SessionFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(SessionFilter.class);
    private final SessionRep sessionRep;
    private final List<PathPatternRequestMatcher> publicMatchers;

    public SessionFilter(SessionRep sessionRep, String... publicEndpoints) {
        this.sessionRep = sessionRep;

        var builder = PathPatternRequestMatcher.withDefaults();
        this.publicMatchers = Arrays.stream(publicEndpoints)
                .map(builder::matcher)
                .toList();
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        if (isEndPointPublic(request)) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            log.info("UNAUTHORIZED REQUEST: authHeader is wrong or missing!");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String sessionId = authHeader.substring(7);
        AuthInfo authInfo = null;
        Optional<Session> sessionOpt = sessionRep.findByUuid(sessionId);
        if (sessionOpt.isEmpty() || sessionOpt.get().getExpiredAt().isBefore(LocalDateTime.now())) {
            log.info("UNAUTHORIZED REQUEST: unknown session!");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        } else {
            authInfo = sessionRep.findAuthInfoByUuid(sessionOpt.get().getUuid()).get();
        }

        // добавляем Authentication в контекст
        Session session = sessionOpt.get();
        UsernamePasswordAuthenticationToken auth;
        if (authInfo.serverId() == null) {
            auth = new UsernamePasswordAuthenticationToken(
                    authInfo,
                    null,
                    List.of(new SimpleGrantedAuthority("ROLE_" + authInfo.roleName())));
        } else {
            auth = new UsernamePasswordAuthenticationToken(
                    authInfo,
                    null,
                    List.of(new SimpleGrantedAuthority("ROLE_AGENT")));
        }
        SecurityContextHolder.getContext().setAuthentication(auth);

        filterChain.doFilter(request, response);
    }

    private boolean isEndPointPublic(HttpServletRequest request) {
        return publicMatchers.stream().anyMatch(m -> m.matches(request));
    }
}
