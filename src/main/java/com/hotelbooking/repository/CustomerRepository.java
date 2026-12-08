
package com.hotelbooking.repository;

import com.hotelbooking.entity.Customer;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    // Find customer by email
    Optional<Customer> findByEmail(String email);

    // Check whether an email already exists
    boolean existsByEmail(String email);

    // Check duplicate email, excluding the current customer
    boolean existsByEmailAndIdNot(String email, Long id);

}
