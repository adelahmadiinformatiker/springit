package com.adelahmadi.springit.config;

import java.util.Optional;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;

import com.adelahmadi.springit.domain.User;

/**
 * Implementation of AuditorAware to provide the current auditor (user) for
 * auditing purposes.
 */
public class AuditorAwareImpl implements AuditorAware<String> {

    /*
     * Get the current authenticated user's email or a default value if no user is
     * authenticated
     */
    @Override
    @org.springframework.lang.NonNull
    public Optional<String> getCurrentAuditor() {

        // Get authentication from security context
        var authentication = SecurityContextHolder.getContext().getAuthentication();

        /*
         * If no authentication or user is anonymous, return a default email
         * Otherwise, return the authenticated user's email
         */
        if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal() == null
                || "anonymousUser".equals(authentication.getPrincipal())) {
            return Optional.of("master@gmail.com"); // Default auditor if no user is authenticated
        }

        // Return the email of the authenticated user
        return Optional.ofNullable(((User) authentication.getPrincipal()).getEmail());
    }
}
