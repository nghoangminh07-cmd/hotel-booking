
package com.hotelbooking.controller;

import com.hotelbooking.entity.UserRole;

import com.hotelbooking.service.UserManagementService;
import com.hotelbooking.service.CurrentUserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UserManagementController {

    private final UserManagementService userManagementService;
    private final CurrentUserService currentUserService;

    // Constructor injection
    public UserManagementController(
            UserManagementService userManagementService,
            CurrentUserService currentUserService) {

        this.userManagementService = userManagementService;
        this.currentUserService = currentUserService;
    }

    // Display all user accounts - admin only
    @GetMapping("/admin/users")
    public String listUsers(Model model) {

        model.addAttribute(
            "users",
            userManagementService.getAllUsers()
        );

        // Identify the currently authenticated administrator
        model.addAttribute(
            "currentUserId",
            currentUserService.getCurrentUser().getId()
        );

        return "admin/users/list";
    }

    // Display user editing form - admin only
    @GetMapping("/admin/users/{id}/edit")
    public String showEditForm(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
            "user",
            userManagementService.getUserById(id)
        );

        model.addAttribute(
            "roles",
            UserRole.values()
        );

        return "admin/users/edit";
    }

    // Update user account - admin only
    @PostMapping("/admin/users/{id}/edit")
    public String updateUser(
            @PathVariable Long id,
            @RequestParam String email,
            @RequestParam UserRole role,
            @RequestParam(defaultValue = "false") boolean enabled,
            RedirectAttributes redirectAttributes) {

        try {

            userManagementService.updateUserAccount(
                id,
                email,
                role,
                enabled
            );

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "User account updated successfully."
            );

            return "redirect:/admin/users";

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/admin/users/" + id + "/edit";
        }
    }

    // Delete user account - admin only
    @PostMapping("/admin/users/{id}/delete")
    public String deleteUser(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {

            userManagementService.deleteUserAccount(id);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "User account deleted successfully."
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );
        }

        return "redirect:/admin/users";
    }
}
