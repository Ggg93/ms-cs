package ru.gl.ms_cs.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import ru.gl.ms_cs.service.BruteforceDefenseService;

import java.io.IOException;

@Component
public class BruteforceDefenseFilter extends OncePerRequestFilter {

    private final BruteforceDefenseService service;

    public BruteforceDefenseFilter(BruteforceDefenseService service) {
        this.service = service;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        if (isLoginRequest(request)) {
            String ip = request.getRemoteAddr();
            if (service.isBlocked(ip)) {
                response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
                response.getWriter().write("Easy there! Take a break! :)");
                return;
            }
        }

        filterChain.doFilter(request, response);
    }

    private boolean isLoginRequest(HttpServletRequest request) {
        return request.getRequestURI().equalsIgnoreCase("/api/auth/login")
                && request.getMethod().equalsIgnoreCase("POST");
    }
}
