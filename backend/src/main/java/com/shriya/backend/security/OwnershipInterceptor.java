package com.shriya.backend.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;

import java.util.Map;

/**
 * Stops a student from reading or changing another user's data through any
 * endpoint that has a {userId} path variable, e.g. /api/profile/{userId},
 * /api/applications/user/{userId}, /api/saved/user/{userId}.
 *
 * Admins are allowed through for every user.
 */
@Component
public class OwnershipInterceptor implements HandlerInterceptor {

    @Override
    @SuppressWarnings("unchecked")
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        Map<String, String> vars = (Map<String, String>)
                request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);

        if (vars == null || !vars.containsKey("userId")) {
            return true;
        }

        AuthUser user = CurrentUser.get();

        if (user == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Login required");
            return false;
        }

        if (user.isAdmin() || String.valueOf(user.id()).equals(vars.get("userId"))) {
            return true;
        }

        response.sendError(HttpServletResponse.SC_FORBIDDEN, "You can only access your own data");
        return false;
    }
}
