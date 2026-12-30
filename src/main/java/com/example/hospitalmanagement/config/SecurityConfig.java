
package com.example.hospitalmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS)
            )

            .authorizeHttpRequests(auth -> auth

                // Public homepage and login
                .requestMatchers(
                    "/", "/index.html",
                    "/api/auth/register",
                    "/api/auth/login"
                ).permitAll()

                // Admin can add doctors
                .requestMatchers(HttpMethod.POST, "/api/doctors")
                    .hasRole("ADMIN")

                // Authenticated users can view doctors
                .requestMatchers(HttpMethod.GET, "/api/doctors")
                    .authenticated()

                .requestMatchers("/api/doctors/active")
                    .authenticated()

                // Doctor permissions
                .requestMatchers(
                    "/api/appointments/doctor/**",
                    "/api/appointments/*/complete"
                ).hasRole("DOCTOR")

                // Patient permissions
                .requestMatchers(
                    "/api/appointments/**"
                ).hasRole("PATIENT")

                // All other requests
                .anyRequest().authenticated()
            )

            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
