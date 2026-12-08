
package com.hotelbooking.controller;

import com.hotelbooking.entity.UserRole;
import com.hotelbooking.service.CurrentUserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final CurrentUserService currentUserService;

    // Constructor injection
    public HomeController(CurrentUserService currentUserService) {
        this.currentUserService = currentUserService;
    }

    // Display dashboard according to the current user's role
    @GetMapping("/")
    public String showDashboard(Model model) {

        UserRole role = currentUserService.getCurrentUser().getRole();

        model.addAttribute("roleName", role.name());

        model.addAttribute(
            "isCustomer",
            role == UserRole.CUSTOMER
        );

        model.addAttribute(
            "isManager",
            role == UserRole.MANAGER
        );

        model.addAttribute(
            "isAdmin",
            role == UserRole.ADMIN
        );

        return "dashboard";
    }
}
