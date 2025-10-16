package ru.gl.ms_cs.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import ru.gl.ms_cs.entity.Session;
import ru.gl.ms_cs.repository.SessionRep;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SessionFilter extends OncePerRequestFilter {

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
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String sessionId = authHeader.substring(7);
        Optional<Session> sessionOpt = sessionRep.findByUuid(sessionId);
        if (sessionOpt.isEmpty() || sessionOpt.get().getExpiredAt().isBefore(LocalDateTime.now())) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        filterChain.doFilter(request, response);
    }

    private boolean isEndPointPublic(HttpServletRequest request) {
        return publicMatchers.stream().anyMatch(m -> m.matches(request));
    }
}
