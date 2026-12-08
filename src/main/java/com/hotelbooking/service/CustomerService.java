
package com.hotelbooking.service;

import com.hotelbooking.entity.Customer;
import com.hotelbooking.repository.CustomerRepository;
import com.hotelbooking.repository.BookingRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final BookingRepository bookingRepository;

    // Constructor injection
    public CustomerService(
            CustomerRepository customerRepository,
            BookingRepository bookingRepository) {

        this.customerRepository = customerRepository;
        this.bookingRepository = bookingRepository;
    }

    // Get all customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get customer by ID
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Customer not found with ID: " + id
                    )
                );
    }

    // Create a new customer
    @Transactional
    public Customer createCustomer(Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException(
                "Customer information is required."
            );
        }

        if (customer.getFullName() == null ||
                customer.getFullName().isBlank()) {
            throw new IllegalArgumentException(
                "Customer name is required."
            );
        }

        if (customer.getEmail() == null ||
                customer.getEmail().isBlank()) {
            throw new IllegalArgumentException(
                "Customer email is required."
            );
        }

        String email = customer.getEmail().trim();

        if (customerRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                "Email already exists."
            );
        }

        customer.setFullName(customer.getFullName().trim());
        customer.setEmail(email);

        return customerRepository.save(customer);
    }

    // Update customer information
    @Transactional
    public Customer updateCustomer(Long id, Customer customerDetails) {

        if (customerDetails == null) {
            throw new IllegalArgumentException(
                "Customer information is required."
            );
        }

        if (customerDetails.getFullName() == null ||
                customerDetails.getFullName().isBlank()) {
            throw new IllegalArgumentException(
                "Customer name is required."
            );
        }

        if (customerDetails.getEmail() == null ||
                customerDetails.getEmail().isBlank()) {
            throw new IllegalArgumentException(
                "Customer email is required."
            );
        }

        Customer existingCustomer = getCustomerById(id);

        String email = customerDetails.getEmail().trim();

        if (customerRepository.existsByEmailAndIdNot(email, id)) {
            throw new IllegalArgumentException(
                "Email already exists."
            );
        }

        existingCustomer.setFullName(
            customerDetails.getFullName().trim()
        );

        existingCustomer.setEmail(email);
        existingCustomer.setPhone(customerDetails.getPhone());
        existingCustomer.setAddress(customerDetails.getAddress());

        return customerRepository.save(existingCustomer);
    }

    // Delete a customer
    @Transactional
    public void deleteCustomer(Long id) {

        // Check whether customer exists
        getCustomerById(id);

        // Prevent deletion if the customer has booking history
        if (bookingRepository.existsByCustomer_Id(id)) {
            throw new IllegalStateException(
                "Cannot delete customer because booking records exist."
            );
        }

        customerRepository.deleteById(id);
    }
}
