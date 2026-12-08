
package com.hotelbooking.controller;

import com.hotelbooking.entity.Room;
import com.hotelbooking.entity.UserRole;

import com.hotelbooking.service.RoomService;
import com.hotelbooking.service.CurrentUserService;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
public class RoomController {

    private final RoomService roomService;
    private final CurrentUserService currentUserService;

    // Constructor injection
    public RoomController(
            RoomService roomService,
            CurrentUserService currentUserService) {

        this.roomService = roomService;
        this.currentUserService = currentUserService;
    }

    // Display rooms according to the current user's role
    @GetMapping("/rooms")
    public String listRooms(Model model) {

        UserRole role = currentUserService.getCurrentUser().getRole();

        boolean isCustomer = (role == UserRole.CUSTOMER);

        if (isCustomer) {

            // Customers can only view active rooms
            model.addAttribute(
                "rooms",
                roomService.getActiveRooms()
            );

        } else if (role == UserRole.MANAGER
                || role == UserRole.ADMIN) {

            // Staff can view all rooms
            model.addAttribute(
                "rooms",
                roomService.getAllRooms()
            );

        } else {

            throw new AccessDeniedException(
                "You are not allowed to view rooms."
            );
        }

        model.addAttribute("isCustomer", isCustomer);

        return "rooms/list";
    }

    // Display room creation form - manager and admin only
    @GetMapping("/rooms/new")
    public String showCreateForm() {

        requireStaffRole();

        return "rooms/form";
    }

    // Create a new room - manager and admin only
    @PostMapping("/rooms")
    public String createRoom(
            @RequestParam String roomNumber,
            @RequestParam String roomType,
            @RequestParam BigDecimal pricePerNight,
            @RequestParam Integer capacity,
            @RequestParam(required = false) String description,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            Room room = new Room(
                roomNumber,
                roomType,
                pricePerNight,
                capacity,
                description
            );

            roomService.createRoom(room);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Room created successfully."
            );

            return "redirect:/rooms";

        } catch (IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/rooms/new";
        }
    }

    // Display room editing form - manager and admin only
    @GetMapping("/rooms/{id}/edit")
    public String showEditForm(
            @PathVariable Long id,
            Model model) {

        requireStaffRole();

        model.addAttribute(
            "room",
            roomService.getRoomById(id)
        );

        return "rooms/edit";
    }

    // Update room information - manager and admin only
    @PostMapping("/rooms/{id}/edit")
    public String updateRoom(
            @PathVariable Long id,
            @RequestParam String roomNumber,
            @RequestParam String roomType,
            @RequestParam BigDecimal pricePerNight,
            @RequestParam Integer capacity,
            @RequestParam String status,
            @RequestParam(required = false) String description,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            Room roomDetails = new Room(
                roomNumber,
                roomType,
                pricePerNight,
                capacity,
                description
            );

            roomDetails.setStatus(status);

            roomService.updateRoom(id, roomDetails);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Room updated successfully."
            );

            return "redirect:/rooms";

        } catch (IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/rooms/" + id + "/edit";
        }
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
