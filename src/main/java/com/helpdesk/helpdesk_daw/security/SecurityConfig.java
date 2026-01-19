package com.helpdesk.helpdesk_daw.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de seguridad para API REST con Basic Authentication
 * Las restricciones por ROL se aplican en los CONTROLADORES, no aquí
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    /**
     * Configuración de seguridad para API REST
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Deshabilitar CSRF (no necesario para APIs REST stateless)
                .csrf(csrf -> csrf.disable())

                // Configurar autorización de solicitudes
                .authorizeHttpRequests(auth -> auth
                        // Endpoints públicos (si los necesitas, por ejemplo /api/health)
                        // .requestMatchers("/api/public/**").permitAll()

                        // IMPORTANTE: Todos los demás endpoints requieren autenticación
                        // Las restricciones por ROL se harán en los CONTROLADORES
                        .anyRequest().authenticated()
                )

                // Habilitar Basic Authentication
                .httpBasic(Customizer.withDefaults())

                // Configurar como STATELESS (sin sesiones, ideal para APIs)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Configurar UserDetailsService personalizado
                .userDetailsService(userDetailsService);

        return http.build();
    }
}