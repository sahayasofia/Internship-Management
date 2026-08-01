package com.shriya.backend.controller;

import com.shriya.backend.dto.RegisterRequest;
import com.shriya.backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import com.shriya.backend.dto.LoginRequest;
import com.shriya.backend.dto.AuthResponse;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    private final JdbcTemplate jdbcTemplate;

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
public AuthResponse login(@RequestBody LoginRequest request) {
    System.out.println("LOGIN API HIT");
    return authService.login(request);
}

@GetMapping("/ping")
public String ping() {
    return "Auth controller is working";
}

@GetMapping("/debug/users")
public Object users() {
    return jdbcTemplate.queryForList(
        "SELECT id,email FROM users"
    );
}
}
