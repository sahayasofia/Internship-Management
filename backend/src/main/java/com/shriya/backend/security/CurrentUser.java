package com.shriya.backend.security;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;

/**
 * Helpers for reading the logged-in user inside controllers and interceptors.
 */
public final class CurrentUser {

    private CurrentUser() {
    }

    /** The logged-in user, or null for anonymous requests. */
    public static AuthUser get() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof AuthUser user) {
            return user;
        }
        return null;
    }

    /**
     * Returns the user id a request is allowed to act for.
     * Admins may act for any user; a student always acts as themself,
     * whatever id the client sent.
     */
    public static Long resolveUserId(Long requestedUserId) {
        AuthUser user = get();
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Login required");
        }
        if (user.isAdmin()) {
            return requestedUserId;
        }
        return user.id();
    }
}
