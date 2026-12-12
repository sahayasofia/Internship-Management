package com.shriya.backend.config;

import com.shriya.backend.entity.User;
import com.shriya.backend.enums.Role;
import com.shriya.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;

/**
 * Creates the first admin account on an empty database.
 *
 * Set ADMIN_EMAIL and ADMIN_PASSWORD to choose the login. If ADMIN_PASSWORD is
 * not set, a random password is generated and printed once in the log.
 * An existing admin is never modified, so a password changed in the
 * admin profile page stays changed after a restart.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String email;

    @Value("${app.admin.password:}")
    private String password;

    @Override
    public void run(String... args) {

        if (userRepository.existsByEmail(email)) {
            log.info("Admin account {} already exists", email);
            return;
        }

        String initialPassword = password;
        boolean generated = initialPassword == null || initialPassword.isBlank();

        if (generated) {
            byte[] bytes = new byte[12];
            new SecureRandom().nextBytes(bytes);
            initialPassword = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        }

        User admin = User.builder()
                .fullName("Admin")
                .email(email)
                .password(passwordEncoder.encode(initialPassword))
                .role(Role.ADMIN)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(admin);

        if (generated) {
            log.warn("Created admin account {} with generated password: {} "
                    + "(set ADMIN_PASSWORD to choose your own, and change it after logging in)",
                    email, initialPassword);
        } else {
            log.info("Created admin account {}", email);
        }
    }
}
