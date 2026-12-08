
package com.hotelbooking.service;

import com.hotelbooking.entity.Customer;
import com.hotelbooking.entity.User;
import com.hotelbooking.entity.UserRole;

import com.hotelbooking.repository.CustomerRepository;
import com.hotelbooking.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class CustomerRegistrationService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerRegistrationService(
            CustomerRepository customerRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Long registerCustomer(
            String fullName,
            String email,
            String rawPassword,
            String phone,
            String address) {

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException(
                    "Full name must not be empty."
            );
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Email must not be empty."
            );
        }

        if (rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalArgumentException(
                    "Password must not be empty."
            );
        }

        if (rawPassword.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        if (rawPassword.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException(
                    "Password exceeds the BCrypt 72-byte limit."
            );
        }

        String normalizedEmail =
                email.trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException(
                    "An account with this email already exists."
            );
        }

        if (customerRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException(
                    "An existing customer profile requires "
                    + "ownership verification before account linking."
            );
        }

        Customer customer = customerRepository.save(
                new Customer(
                        fullName.trim(),
                        normalizedEmail,
                        phone,
                        address
                )
        );

        String encodedPassword =
                passwordEncoder.encode(rawPassword);

        User user = new User(
                normalizedEmail,
                encodedPassword,
                UserRole.CUSTOMER,
                customer
        );

        User savedUser = userRepository.save(user);

        return savedUser.getId();
    }
}
