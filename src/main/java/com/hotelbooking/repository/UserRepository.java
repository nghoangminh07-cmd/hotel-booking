
package com.hotelbooking.repository;

import com.hotelbooking.entity.User;
import com.hotelbooking.entity.UserRole;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find account by email
    Optional<User> findByEmail(String email);

    // Check whether an email already exists
    boolean existsByEmail(String email);

    // Check email uniqueness when updating an account
    boolean existsByEmailAndIdNot(String email, Long id);

    // Count active administrators
    long countByRoleAndEnabledTrue(UserRole role);
}
