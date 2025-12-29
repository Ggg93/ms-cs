package ru.gl.ms_cs.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.hc.core5.http.HttpHeaders;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class ActuatorTokenFilter extends OncePerRequestFilter {

    private final String actuatorToken;

    public ActuatorTokenFilter(String actuatorToken) {
        this.actuatorToken = actuatorToken;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
//        System.out.println("ActuatorTokenFilter called: " + request.getRequestURI());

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
