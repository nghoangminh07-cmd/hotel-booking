
package com.hotelbooking.controller;

import com.hotelbooking.entity.Customer;
import com.hotelbooking.entity.UserRole;

import com.hotelbooking.service.CustomerService;
import com.hotelbooking.service.CurrentUserService;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class CustomerController {

    private final CustomerService customerService;
    private final CurrentUserService currentUserService;

    // Constructor injection
    public CustomerController(
            CustomerService customerService,
            CurrentUserService currentUserService) {

        this.customerService = customerService;
        this.currentUserService = currentUserService;
    }

    // Display customers according to the current user's role
    @GetMapping("/customers")
    public String listCustomers(Model model) {

        UserRole role = currentUserService.getCurrentUser().getRole();

        if (role == UserRole.CUSTOMER) {

            // Customers can only view their own profile
            Customer customer = customerService.getCustomerById(
                currentUserService.getCurrentCustomerId()
            );

            model.addAttribute(
                "customers",
                List.of(customer)
            );

            model.addAttribute("isCustomer", true);

        } else if (role == UserRole.MANAGER
                || role == UserRole.ADMIN) {

            // Staff can view all customers
            model.addAttribute(
                "customers",
                customerService.getAllCustomers()
            );

            model.addAttribute("isCustomer", false);

        } else {

            throw new AccessDeniedException(
                "You are not allowed to view customers."
            );
        }

        return "customers/list";
    }

    // Display customer creation form - manager and admin only
    @GetMapping("/customers/new")
    public String showCreateForm() {

        requireStaffRole();

        return "customers/form";
    }

    // Save a new customer - manager and admin only
    @PostMapping("/customers")
    public String createCustomer(
            @RequestParam("fullName") String fullName,
            @RequestParam("email") String email,
            @RequestParam(value = "phone", required = false) String phone,
            @RequestParam(value = "address", required = false) String address,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            Customer customer = new Customer(
                fullName,
                email,
                phone,
                address
            );

            customerService.createCustomer(customer);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Customer created successfully."
            );

            return "redirect:/customers";

        } catch (IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/customers/new";
        }
    }

    // Display customer editing form - manager and admin only
    @GetMapping("/customers/{id}/edit")
    public String showEditForm(
            @PathVariable Long id,
            Model model) {

        requireStaffRole();

        model.addAttribute(
            "customer",
            customerService.getCustomerById(id)
        );

        return "customers/edit";
    }

    // Update customer information - manager and admin only
    @PostMapping("/customers/{id}/edit")
    public String updateCustomer(
            @PathVariable Long id,
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String address,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            Customer customerDetails = new Customer(
                fullName,
                email,
                phone,
                address
            );

            customerService.updateCustomer(id, customerDetails);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Customer updated successfully."
            );

            return "redirect:/customers";

        } catch (IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/customers/" + id + "/edit";
        }
    }

    // Delete a customer - manager and admin only
    @PostMapping("/customers/{id}/delete")
    public String deleteCustomer(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            customerService.deleteCustomer(id);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Customer deleted successfully."
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );
        }

        return "redirect:/customers";
    }

    // Ensure that the current user is a manager or admin
    private void requireStaffRole() {

        UserRole role = currentUserService.getCurrentUser().getRole();

        if (role != UserRole.MANAGER
                && role != UserRole.ADMIN) {

            throw new AccessDeniedException(
                "You do not have permission to perform this action."
            );
        }
    }
}
