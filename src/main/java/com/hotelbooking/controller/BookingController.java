
package com.hotelbooking.controller;

import com.hotelbooking.entity.UserRole;

import com.hotelbooking.service.BookingService;
import com.hotelbooking.service.CustomerService;
import com.hotelbooking.service.RoomService;
import com.hotelbooking.service.CurrentUserService;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.format.annotation.DateTimeFormat;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
public class BookingController {

    private final BookingService bookingService;
    private final CustomerService customerService;
    private final RoomService roomService;
    private final CurrentUserService currentUserService;

    // Constructor injection
    public BookingController(
            BookingService bookingService,
            CustomerService customerService,
            RoomService roomService,
            CurrentUserService currentUserService) {

        this.bookingService = bookingService;
        this.customerService = customerService;
        this.roomService = roomService;
        this.currentUserService = currentUserService;
    }

    // Display bookings according to the current user's role
    @GetMapping("/bookings")
    public String listBookings(Model model) {

        UserRole role = currentUserService.getCurrentUser().getRole();

        boolean isCustomer = (role == UserRole.CUSTOMER);

        if (isCustomer) {

            model.addAttribute(
                "bookings",
                bookingService.getBookingsForCurrentCustomer()
            );

        } else {

            model.addAttribute(
                "bookings",
                bookingService.getAllBookings()
            );
        }

        model.addAttribute("isCustomer", isCustomer);

        return "bookings/list";
    }

    // Display booking creation form according to user role
    @GetMapping("/bookings/new")
    public String showCreateForm(Model model) {

        UserRole role = currentUserService.getCurrentUser().getRole();

        boolean isCustomer = (role == UserRole.CUSTOMER);

        if (!isCustomer) {

            model.addAttribute(
                "customers",
                customerService.getAllCustomers()
            );
        }

        model.addAttribute("isCustomer", isCustomer);

        model.addAttribute(
            "rooms",
            roomService.getActiveRooms()
        );

        return "bookings/form";
    }

    // Create a new booking
    @PostMapping("/bookings")
    public String createBooking(
            @RequestParam(required = false) Long customerId,
            @RequestParam Long roomId,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate checkInDate,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate checkOutDate,

            RedirectAttributes redirectAttributes) {

        try {

            UserRole role = currentUserService.getCurrentUser().getRole();

            if (role == UserRole.CUSTOMER) {

                // Always use the authenticated customer's ID
                customerId = currentUserService.getCurrentCustomerId();

            } else if (role == UserRole.MANAGER
                    || role == UserRole.ADMIN) {

                if (customerId == null) {
                    throw new IllegalArgumentException(
                        "Please select a customer."
                    );
                }

            } else {

                throw new AccessDeniedException(
                    "You are not allowed to create bookings."
                );
            }

            bookingService.createBooking(
                customerId,
                roomId,
                checkInDate,
                checkOutDate
            );

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Booking created successfully."
            );

            return "redirect:/bookings";

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/bookings/new";
        }
    }

    // Display booking editing form
    @GetMapping("/bookings/{id}/edit")
    public String showEditForm(
            @PathVariable Long id,
            Model model) {

        requireStaffRole();

        model.addAttribute(
            "booking",
            bookingService.getBookingById(id)
        );

        model.addAttribute(
            "customers",
            customerService.getAllCustomers()
        );

        model.addAttribute(
            "rooms",
            roomService.getActiveRooms()
        );

        return "bookings/edit";
    }

    // Update an existing booking
    @PostMapping("/bookings/{id}/edit")
    public String updateBooking(
            @PathVariable Long id,
            @RequestParam Long customerId,
            @RequestParam Long roomId,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate checkInDate,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate checkOutDate,

            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            bookingService.updateBooking(
                id,
                customerId,
                roomId,
                checkInDate,
                checkOutDate
            );

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Booking updated successfully."
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/bookings/" + id + "/edit";
        }

        return "redirect:/bookings";
    }

    // Confirm an existing booking
    @PostMapping("/bookings/{id}/confirm")
    public String confirmBooking(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            bookingService.confirmBooking(id);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Booking confirmed successfully."
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );
        }

        return "redirect:/bookings";
    }

    // Cancel an existing booking according to user role
    @PostMapping("/bookings/{id}/cancel")
    public String cancelBooking(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {

            UserRole role = currentUserService.getCurrentUser().getRole();

            if (role == UserRole.CUSTOMER) {

                bookingService.cancelBookingForCurrentCustomer(id);

            } else if (role == UserRole.MANAGER
                    || role == UserRole.ADMIN) {

                bookingService.cancelBooking(id);

            } else {

                throw new AccessDeniedException(
                    "You are not allowed to cancel bookings."
                );
            }

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Booking cancelled successfully."
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );
        }

        return "redirect:/bookings";
    }

    // Check in a customer
    @PostMapping("/bookings/{id}/check-in")
    public String checkInBooking(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            bookingService.checkInBooking(id);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Customer checked in successfully."
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );
        }

        return "redirect:/bookings";
    }

    // Check out a customer
    @PostMapping("/bookings/{id}/check-out")
    public String checkOutBooking(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            bookingService.checkOutBooking(id);

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Customer checked out successfully."
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );
        }

        return "redirect:/bookings";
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
