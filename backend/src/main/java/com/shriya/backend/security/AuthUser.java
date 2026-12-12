package com.shriya.backend.security;

/**
 * The logged-in user, taken from a valid JWT and stored as the
 * Spring Security principal for the current request.
 */
public record AuthUser(Long id, String email, String role) {

    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
}
