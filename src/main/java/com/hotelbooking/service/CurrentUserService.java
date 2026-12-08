
package com.hotelbooking.service;

import com.hotelbooking.entity.User;
import com.hotelbooking.entity.UserRole;
import com.hotelbooking.repository.UserRepository;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CurrentUserService {

    private final UserRepository userRepository;

    public CurrentUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Get the currently authenticated user
    public User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {

            throw new AccessDeniedException(
                    "Authentication is required."
            );
        }

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Authenticated user was not found."
                        )
                );
    }

    // Get the customer ID of the currently authenticated customer
    public Long getCurrentCustomerId() {

        User user = getCurrentUser();

        if (user.getRole() != UserRole.CUSTOMER) {
            throw new AccessDeniedException(
                    "This operation is available to customers only."
            );
        }

        if (user.getCustomer() == null) {
            throw new AccessDeniedException(
                    "This account is not linked to a customer profile."
            );
        }

        return user.getCustomer().getId();
    }
}
