package com.intrasupport.config;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import com.intrasupport.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/** FR/EN: Classe de configuration Spring. / Spring configuration class. */
@Configuration
@EnableMethodSecurity
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final UserDetailsService userDetailsService;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter, UserDetailsService userDetailsService) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    // FR/EN: Bean Spring injecte automatiquement. / Spring bean injected automatically.
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // This block defines the global security rules of the API.
        http
                // We disable CSRF because this API is stateless and uses JWT tokens.
                .csrf(csrf -> csrf.disable())
                // Allow requests coming from the frontend dev server.
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                // Stateless = Spring Security does not keep server-side sessions.
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Login endpoint is public.
                        .requestMatchers("/api/auth/login", "/actuator/health").permitAll()
                        // Reading users is allowed for admin and technician.
                        .requestMatchers(HttpMethod.GET, "/api/users/**").hasAnyRole("ADMIN", "TECHNICIAN")
                        // Creating/updating/deleting users is admin only.
                        .requestMatchers("/api/users/**").hasRole("ADMIN")
                        // Every other endpoint requires authentication.
                        .anyRequest().authenticated()
                )
                // Use our custom auth provider (DB users + BCrypt password).
                .authenticationProvider(authenticationProvider())
                // Check JWT token before default username/password filter.
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    // FR/EN: Bean Spring injecte automatiquement. / Spring bean injected automatically.
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    // FR/EN: Bean Spring injecte automatiquement. / Spring bean injected automatically.
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    // FR/EN: Bean Spring injecte automatiquement. / Spring bean injected automatically.
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    // FR/EN: Bean Spring injecte automatiquement. / Spring bean injected automatically.
    public CorsConfigurationSource corsConfigurationSource() {
        // CORS settings for browser calls from frontend to backend.
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:5173"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
