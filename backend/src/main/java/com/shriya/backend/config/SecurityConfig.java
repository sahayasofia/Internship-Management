package com.shriya.backend.config;

import com.shriya.backend.repository.UserRepository;
import com.shriya.backend.security.JwtAuthFilter;
import com.shriya.backend.security.JwtService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtService jwtService,
            UserRepository userRepository
    ) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .formLogin(form -> form.disable())
                .httpBasic(httpBasic -> httpBasic.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Not logged in -> 401 (the frontend then sends the user to the login page)
                .exceptionHandling(e -> e.authenticationEntryPoint(
                        new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .addFilterBefore(
                        new JwtAuthFilter(jwtService, userRepository),
                        UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth

                        // ---------- Public ----------
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/error").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/health", "/api/public/**").permitAll()
                        .requestMatchers("/uploads/**").permitAll()
                        // Browsing internships: list, search, filters, latest, count and details.
                        // (/recommended/{userId} and /{id}/match/{userId} need a login.)
                        .requestMatchers(HttpMethod.GET, "/api/internships", "/api/internships/*").permitAll()

                        // ---------- Admin only ----------
                        .requestMatchers("/api/admin/**", "/api/profile/admin/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/internships/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/internships/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/internships/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/applications", "/api/applications/filter").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/applications/*/status").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/notifications").hasRole("ADMIN")

                        // ---------- Everything else needs a login ----------
                        // Per-user data (/{userId} paths) is further checked by OwnershipInterceptor.
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}
