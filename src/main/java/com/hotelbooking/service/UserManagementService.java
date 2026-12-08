
package com.hotelbooking.service;

import com.hotelbooking.entity.User;
import com.hotelbooking.entity.UserRole;

import com.hotelbooking.repository.UserRepository;
import com.hotelbooking.repository.CustomerRepository;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class UserManagementService {

    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final CurrentUserService currentUserService;

    // Constructor injection
    public UserManagementService(
            UserRepository userRepository,
            CustomerRepository customerRepository,
            CurrentUserService currentUserService) {

        this.userRepository = userRepository;
        this.customerRepository = customerRepository;
        this.currentUserService = currentUserService;
    }

    // Ensure that the current user is an administrator
    private User requireAdmin() {

        User currentUser = currentUserService.getCurrentUser();

        if (currentUser.getRole() != UserRole.ADMIN) {

            throw new AccessDeniedException(
                "Only administrators can manage user accounts."
            );
        }

        return currentUser;
    }

    // Find user by ID
    private User findRequiredUser(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "User account not found with ID: " + id
                    )
                );
    }

    // Protect the last active administrator
    private void ensureAnotherActiveAdminExists() {

        long activeAdminCount =
            userRepository.countByRoleAndEnabledTrue(UserRole.ADMIN);

        if (activeAdminCount <= 1) {

            throw new IllegalStateException(
                "The system must have at least one active administrator."
            );
        }
    }

    // Get all user accounts - admin only
    public List<User> getAllUsers() {

        requireAdmin();

        return userRepository.findAll();
    }

    // Get user account by ID - admin only
    public User getUserById(Long id) {

        requireAdmin();

        return findRequiredUser(id);
    }

    // Update email, role and account status - admin only
    @Transactional
    public User updateUserAccount(
            Long id,
            String email,
            UserRole newRole,
            boolean enabled) {

        User currentUser = requireAdmin();

        // Validate email
        if (email == null || email.isBlank()) {

            throw new IllegalArgumentException(
                "Email is required."
            );
        }

        String normalizedEmail =
            email.trim().toLowerCase(Locale.ROOT);

        if (normalizedEmail.length() > 150) {

            throw new IllegalArgumentException(
                "Email must not exceed 150 characters."
            );
        }

        // Validate role
        if (newRole == null) {

            throw new IllegalArgumentException(
                "User role is required."
            );
        }

        User targetUser = findRequiredUser(id);

        // Check email uniqueness in user accounts
        if (userRepository.existsByEmailAndIdNot(
                normalizedEmail,
                id)) {

            throw new IllegalArgumentException(
                "This email address is already registered."
            );
        }

        // Check email uniqueness in the linked customer profile
        if (targetUser.getCustomer() != null
                && customerRepository.existsByEmailAndIdNot(
                    normalizedEmail,
                    targetUser.getCustomer().getId())) {

            throw new IllegalArgumentException(
                "This email address is already used by another customer."
            );
        }

        boolean isCurrentUser =
            currentUser.getId().equals(targetUser.getId());

        // Prevent administrator from changing their own login email
        if (isCurrentUser
                && !normalizedEmail.equalsIgnoreCase(currentUser.getEmail())) {

            throw new AccessDeniedException(
                "You cannot change your own login email."
            );
        }

        // Prevent administrator from demoting or disabling themselves
        if (isCurrentUser
                && (newRole != UserRole.ADMIN || !enabled)) {

            throw new AccessDeniedException(
                "You cannot change your own administrator role "
                + "or disable your own account."
            );
        }

        // Prevent removing the last active administrator
        boolean removingActiveAdmin =
            targetUser.getRole() == UserRole.ADMIN
            && targetUser.isEnabled()
            && (newRole != UserRole.ADMIN || !enabled);

        if (removingActiveAdmin) {
            ensureAnotherActiveAdminExists();
        }

        // Update login account email
        targetUser.setEmail(normalizedEmail);

        // Keep linked customer profile email synchronized
        if (targetUser.getCustomer() != null) {
            targetUser.getCustomer().setEmail(normalizedEmail);
        }

        // Update role and account status
        targetUser.setRole(newRole);
        targetUser.setEnabled(enabled);

        return userRepository.save(targetUser);
    }

    // Delete a user account - admin only
    @Transactional
    public void deleteUserAccount(Long id) {

        User currentUser = requireAdmin();

        User targetUser = findRequiredUser(id);

        // Prevent administrator from deleting their own account
        if (currentUser.getId().equals(targetUser.getId())) {

            throw new AccessDeniedException(
                "You cannot delete your own administrator account."
            );
        }

        // Protect the last active administrator
        if (targetUser.getRole() == UserRole.ADMIN
                && targetUser.isEnabled()) {

            ensureAnotherActiveAdminExists();
        }

        // Delete only the login account.
        // The linked Customer and business history remain intact.
        userRepository.delete(targetUser);
    }
}
