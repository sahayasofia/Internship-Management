package com.shriya.backend.security;

import com.shriya.backend.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * Reads "Authorization: Bearer <token>", validates the JWT and, if it is valid,
 * marks the request as authenticated with the user's role (ROLE_STUDENT / ROLE_ADMIN).
 *
 * An invalid or missing token simply leaves the request anonymous; the rules in
 * SecurityConfig then decide whether the endpoint needs a login (401) or not.
 *
 * Not a @Component on purpose: it is added only to the security filter chain,
 * so Spring Boot does not register it a second time as a plain servlet filter.
 */
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    public JwtAuthFilter(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain
    ) throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")
                && SecurityContextHolder.getContext().getAuthentication() == null) {

            String token = header.substring(7);

            try {
                String email = jwtService.extractEmail(token);

                userRepository.findByEmail(email).ifPresent(user -> {
                    AuthUser principal = new AuthUser(
                            user.getId(),
                            user.getEmail(),
                            user.getRole().name()
                    );

                    var authentication = new UsernamePasswordAuthenticationToken(
                            principal,
                            null,
                            List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
                    );

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                });

            } catch (Exception ignored) {
                // Expired, tampered or malformed token: continue as anonymous.
            }
        }

        chain.doFilter(request, response);
    }
}
