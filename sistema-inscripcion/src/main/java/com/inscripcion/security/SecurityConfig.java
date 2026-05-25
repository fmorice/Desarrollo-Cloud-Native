package com.inscripcion.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de seguridad para exponer endpoints públicos y H2 Console.
 */
@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Deshabilita CSRF
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin())) // Permite frames para H2 Console
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/cursos/**", "/inscripciones/**", "/h2-console/**").permitAll()
                .anyRequest().authenticated()
            );
        return http.build();
    }
}
