package ru.gl.ms_cs.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.autoconfigure.security.servlet.EndpointRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import ru.gl.ms_cs.repository.SessionRep;
import ru.gl.ms_cs.service.ConfigService;

@Configuration
public class SecurityConfig {

    private static final String[] PUBLIC_ENDPOINTS = {
            "/api/auth/login",
            "/api/auth/checkSession",
            "/api/agent/checkConnection",
            "/api/agent/auth",
            "/api/test/health",
            "/api/test/testConnection",
    };

    private final SessionRep sessionRep;
    private final BruteforceDefenseFilter bruteforceFilter;
    private final String actuatorToken;
    private final ConfigService configService;

    @Autowired
    public SecurityConfig(
            SessionRep sessionRep,
            BruteforceDefenseFilter bruteforceFilter,
            @Value("${actuator.token}") String actuatorToken,
            ConfigService configService) {
        this.sessionRep = sessionRep;
        this.bruteforceFilter = bruteforceFilter;
        this.actuatorToken = actuatorToken;
        this.configService = configService;
    }

//    @Bean
//    public SessionFilter createCustomSessionFilter() {
//        sessionFilter = new SessionFilter(sessionRep, PUBLIC_ENDPOINTS);
//        return sessionFilter;
//    }

    @Bean
    @Order(1)
    public SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
        return http
                .securityMatcher("/api/**")
                .csrf(AbstractHttpConfigurer::disable)
                .cors(AbstractHttpConfigurer::disable)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(PUBLIC_ENDPOINTS).permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(new SessionFilter(sessionRep, PUBLIC_ENDPOINTS), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(bruteforceFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    @Order(2)
    public SecurityFilterChain actuatorFilterChain(HttpSecurity http) throws Exception {
        return http
                .securityMatcher(EndpointRequest.toAnyEndpoint())
                .csrf(AbstractHttpConfigurer::disable)
                .cors(AbstractHttpConfigurer::disable)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .addFilterBefore(new ActuatorTokenFilter(actuatorToken, configService), UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    @Order(3)
    public SecurityFilterChain defaultFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth.anyRequest().denyAll())
                .build();
    }
}
