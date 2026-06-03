package com.intrasupport.security;

/*
 * FR: Ce fichier fait partie du projet IntraSupport.
 * Il est commente pour aider un debutant a comprendre le role de chaque bloc.
 * EN: This file is part of the IntraSupport project.
 * It includes beginner-friendly comments to explain each main block.
 */

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
/** FR/EN: Classe principale du fichier. / Main class of this file. */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    public JwtAuthenticationFilter(JwtService jwtService, CustomUserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        // Read the Authorization header from the HTTP request.
        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        // If there is no Bearer token, continue without authenticating.
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Remove "Bearer " prefix to keep only the token value.
        String token = authHeader.substring(7);
        // Extract the user email stored in token subject.
        String username = jwtService.extractUsername(token);

        // Authenticate only if no authentication is already present in context.
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // Load user from database using email from token.
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            // Validate signature + expiration + username coherence.
            if (jwtService.isTokenValid(token, userDetails)) {
                // Create authenticated identity object for Spring Security.
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                // Store authentication so controllers can access current user.
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // Continue request lifecycle.
        filterChain.doFilter(request, response);
    }
}
