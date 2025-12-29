package ru.gl.ms_cs.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import ru.gl.ms_cs.repository.SessionRep;

@Configuration
public class SecurityConfig {

    private static final String[] PUBLIC_ENDPOINTS = {
            "/api/auth/login",
            "/api/auth/checkSession",
            "/api/agent/checkConnection",
            "/api/agent/auth",
            "/api/test/health",
            "/api/test/testConnection",
            "/appmgmt/**"
    };

    private final SessionRep sessionRep;
    private final BruteforceDefenseFilter bruteforceFilter;
    private SessionFilter sessionFilter;

    @Autowired
    public SecurityConfig(SessionRep sessionRep, BruteforceDefenseFilter bruteforceFilter) {
        this.sessionRep = sessionRep;
        this.bruteforceFilter = bruteforceFilter;
    }

    @Bean
    public SessionFilter createCustomSessionFilter() {
        sessionFilter = new SessionFilter(sessionRep, PUBLIC_ENDPOINTS);
        return sessionFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable) // что это?
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(PUBLIC_ENDPOINTS).permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(sessionFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(bruteforceFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
