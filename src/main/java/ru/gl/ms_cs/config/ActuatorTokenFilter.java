package ru.gl.ms_cs.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.hc.core5.http.HttpHeaders;
import org.springframework.web.filter.OncePerRequestFilter;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.service.ConfigService;

import java.io.IOException;

public class ActuatorTokenFilter extends OncePerRequestFilter {

    private final String actuatorToken;
    private final ConfigService configService;

    public ActuatorTokenFilter(String actuatorToken, ConfigService configService) {
        this.actuatorToken = actuatorToken;
        this.configService = configService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        if (!configService.getBooleanValue(ConfigType.ACTUATOR_ENABLED.getKey())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (header == null || !header.startsWith("Bearer ")) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Wrong request");
            return;
        }

        String requestToken = header.substring(7);
        if (!requestToken.equals(actuatorToken)) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Wrong request");
            return;
        }

        filterChain.doFilter(request, response);
    }
}
