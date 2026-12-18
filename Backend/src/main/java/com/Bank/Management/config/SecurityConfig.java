package com.Bank.Management.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:4200", "http://localhost:4300", "http://localhost:4800", "http://localhost:4802"));
        configuration.setAllowedMethods(
                List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
        );
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/clients/total-balance")
                        .hasAnyAuthority("ALL", "TRANSACTIONS")
                        .requestMatchers(HttpMethod.GET, "/api/clients/by-account/**")
                        .hasAnyAuthority("ALL", "FIND_CLIENT")
                        .requestMatchers(HttpMethod.GET, "/api/clients")
                        .hasAnyAuthority("ALL", "LIST_CLIENTS")
                        .requestMatchers(HttpMethod.GET, "/api/clients/*")
                        .hasAnyAuthority("ALL", "FIND_CLIENT")
                        .requestMatchers(HttpMethod.POST, "/api/clients")
                        .hasAnyAuthority("ALL", "ADD_CLIENT")
                        .requestMatchers(HttpMethod.POST,
                                "/api/clients/*/deposit",
                                "/api/clients/*/withdraw")
                        .hasAnyAuthority("ALL", "TRANSACTIONS")
                        .requestMatchers(HttpMethod.PUT, "/api/clients/*")
                        .hasAnyAuthority("ALL", "UPDATE_CLIENT")
                        .requestMatchers(HttpMethod.DELETE, "/api/clients/*")
                        .hasAnyAuthority("ALL", "DELETE_CLIENT")

                        .requestMatchers("/api/users/**")
                        .hasAnyAuthority("ALL", "MANAGE_USERS")
                        .requestMatchers("/api/login-logs/**")
                        .hasAnyAuthority("ALL", "LOGIN_LOG")
                        .requestMatchers("/api/transfers/**")
                        .hasAnyAuthority("ALL", "TRANSACTIONS")

                        .requestMatchers(
                                "/api/persons/**",
                                "/api/currencies/**",
                                "/api/countries/**")
                        .hasAuthority("ALL")


                        .requestMatchers("/api/**").denyAll()
                        .anyRequest().permitAll()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}