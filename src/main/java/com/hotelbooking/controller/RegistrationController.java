
package com.hotelbooking.controller;

import com.hotelbooking.dto.RegistrationRequest;
import com.hotelbooking.service.CustomerRegistrationService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {

    private final CustomerRegistrationService registrationService;

    public RegistrationController(
            CustomerRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    // Display customer registration form
    @GetMapping("/register")
    public String showRegistrationForm(
            org.springframework.ui.Model model) {

        model.addAttribute(
                "registrationRequest",
                new RegistrationRequest()
        );

        return "auth/register";
    }

    // Process customer registration
    @PostMapping("/register")
    public String registerCustomer(
            @Valid
            @ModelAttribute("registrationRequest")
            RegistrationRequest request,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        try {
            registrationService.registerCustomer(
                    request.getFullName(),
                    request.getEmail(),
                    request.getPassword(),
                    request.getPhone(),
                    request.getAddress()
            );

            return "redirect:/login?registered";

        } catch (IllegalArgumentException ex) {

            bindingResult.reject(
                    "registration.failed",
                    "Registration could not be completed. "
                    + "Check your details or use another email."
            );

            return "auth/register";
        }
    }
}
