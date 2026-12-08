
package com.hotelbooking.controller;

import com.hotelbooking.entity.Payment;
import com.hotelbooking.entity.PaymentMethod;
import com.hotelbooking.entity.PaymentStatus;
import com.hotelbooking.entity.TransactionType;
import com.hotelbooking.entity.UserRole;

import com.hotelbooking.service.PaymentService;
import com.hotelbooking.service.BookingService;
import com.hotelbooking.service.CurrentUserService;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
public class PaymentController {

    private final PaymentService paymentService;
    private final BookingService bookingService;
    private final CurrentUserService currentUserService;

    // Constructor injection
    public PaymentController(
            PaymentService paymentService,
            BookingService bookingService,
            CurrentUserService currentUserService) {

        this.paymentService = paymentService;
        this.bookingService = bookingService;
        this.currentUserService = currentUserService;
    }

    // Display transactions according to the current user's role
    @GetMapping("/payments")
    public String listPayments(Model model) {

        UserRole role = currentUserService.getCurrentUser().getRole();

        boolean isCustomer = (role == UserRole.CUSTOMER);

        if (isCustomer) {

            model.addAttribute(
                "payments",
                paymentService.getPaymentsForCurrentCustomer()
            );

        } else if (role == UserRole.MANAGER
                || role == UserRole.ADMIN) {

            model.addAttribute(
                "payments",
                paymentService.getAllPayments()
            );

        } else {

            throw new AccessDeniedException(
                "You are not allowed to view payments."
            );
        }

        model.addAttribute("isCustomer", isCustomer);

        return "payments/list";
    }

    // Display payment creation form according to user role
    @GetMapping("/payments/new")
    public String showCreateForm(Model model) {

        UserRole role = currentUserService.getCurrentUser().getRole();

        boolean isCustomer = (role == UserRole.CUSTOMER);

        if (isCustomer) {

            // Customers can only select their own bookings
            model.addAttribute(
                "bookings",
                bookingService.getBookingsForCurrentCustomer()
            );

        } else if (role == UserRole.MANAGER
                || role == UserRole.ADMIN) {

            // Staff can select bookings belonging to any customer
            model.addAttribute(
                "bookings",
                bookingService.getAllBookings()
            );

        } else {

            throw new AccessDeniedException(
                "You are not allowed to create payments."
            );
        }

        model.addAttribute("isCustomer", isCustomer);

        model.addAttribute(
            "paymentMethods",
            PaymentMethod.values()
        );

        return "payments/form";
    }

    // Create a new payment
    @PostMapping("/payments")
    public String createPayment(
            @RequestParam Long bookingId,
            @RequestParam BigDecimal amount,
            @RequestParam PaymentMethod paymentMethod,
            RedirectAttributes redirectAttributes) {

        try {

            // PaymentService verifies booking ownership
            paymentService.createPayment(
                bookingId,
                amount,
                paymentMethod
            );

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Payment created successfully."
            );

            return "redirect:/payments";

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/payments/new";
        }
    }

    // Display refund creation form - manager and admin only
    @GetMapping("/payments/{id}/refund")
    public String showRefundForm(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            Payment originalPayment =
                paymentService.getPaymentById(id);

            // Only original payment transactions can be refunded
            if (originalPayment.getTransactionType()
                    != TransactionType.PAYMENT) {

                throw new IllegalArgumentException(
                    "Only payment transactions can be refunded."
                );
            }

            // Only completed payments can be refunded
            if (originalPayment.getPaymentStatus()
                    != PaymentStatus.COMPLETED) {

                throw new IllegalStateException(
                    "Only completed payments can be refunded."
                );
            }

            model.addAttribute(
                "originalPayment",
                originalPayment
            );

            model.addAttribute(
                "paymentMethods",
                PaymentMethod.values()
            );

            return "payments/refund-form";

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/payments";
        }
    }

    // Create a refund transaction - manager and admin only
    @PostMapping("/payments/{id}/refund")
    public String createRefund(
            @PathVariable Long id,
            @RequestParam BigDecimal amount,
            @RequestParam PaymentMethod refundMethod,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            paymentService.createRefund(
                id,
                amount,
                refundMethod
            );

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Refund transaction created successfully."
            );

            return "redirect:/payments";

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );

            return "redirect:/payments/" + id + "/refund";
        }
    }

    // Update payment or refund status - manager and admin only
    @PostMapping("/payments/{id}/status")
    public String updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus paymentStatus,
            RedirectAttributes redirectAttributes) {

        requireStaffRole();

        try {
            paymentService.updatePaymentStatus(
                id,
                paymentStatus
            );

            redirectAttributes.addFlashAttribute(
                "successMessage",
                "Transaction status updated successfully."
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                "errorMessage",
                ex.getMessage()
            );
        }

        return "redirect:/payments";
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
