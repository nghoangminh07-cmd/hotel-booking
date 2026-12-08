
package com.hotelbooking.service;

import com.hotelbooking.entity.Booking;
import com.hotelbooking.entity.BookingStatus;
import com.hotelbooking.entity.Payment;
import com.hotelbooking.entity.PaymentMethod;
import com.hotelbooking.entity.PaymentStatus;
import com.hotelbooking.entity.TransactionType;
import com.hotelbooking.entity.UserRole;

import com.hotelbooking.repository.BookingRepository;
import com.hotelbooking.repository.PaymentRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final CurrentUserService currentUserService;

    @PersistenceContext
    private EntityManager entityManager;

    // Constructor injection
    public PaymentService(
            PaymentRepository paymentRepository,
            BookingRepository bookingRepository,
            CurrentUserService currentUserService) {

        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
        this.currentUserService = currentUserService;
    }

    // Get all transactions - manager and admin only
    public List<Payment> getAllPayments() {

        requireStaffRole();

        return paymentRepository.findAll();
    }

    // Get transactions belonging to the current customer
    public List<Payment> getPaymentsForCurrentCustomer() {

        Long customerId = currentUserService.getCurrentCustomerId();

        return paymentRepository.findByBooking_Customer_Id(customerId);
    }

    // Get a transaction belonging to the current customer
    public Payment getPaymentForCurrentCustomer(Long paymentId) {

        Long customerId = currentUserService.getCurrentCustomerId();

        return paymentRepository
                .findByIdAndBooking_Customer_Id(paymentId, customerId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Payment not found."
                    )
                );
    }

    // Get transaction by ID - manager and admin only
    public Payment getPaymentById(Long id) {

        requireStaffRole();

        return findRequiredPaymentById(id);
    }

    // Internal transaction lookup
    private Payment findRequiredPaymentById(Long id) {

        return paymentRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Payment not found with ID: " + id
                    )
                );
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

    // Find and lock a booking according to the current user's role
    private Booking lockBookingForCurrentUser(Long bookingId) {

        UserRole role = currentUserService.getCurrentUser().getRole();

        if (role == UserRole.CUSTOMER) {

            Long customerId =
                currentUserService.getCurrentCustomerId();

            return bookingRepository
                    .findByIdAndCustomer_IdForUpdate(
                        bookingId,
                        customerId
                    )
                    .orElseThrow(() ->
                        new IllegalArgumentException(
                            "Booking not found."
                        )
                    );
        }

        if (role == UserRole.MANAGER
                || role == UserRole.ADMIN) {

            return bookingRepository.findByIdForUpdate(bookingId)
                    .orElseThrow(() ->
                        new IllegalArgumentException(
                            "Booking not found with ID: " + bookingId
                        )
                    );
        }

        throw new AccessDeniedException(
            "You are not allowed to access this booking."
        );
    }

    // Get the required amount for a booking
    private BigDecimal getRequiredAmount(Booking booking) {

        BigDecimal requiredAmount =
            booking.getActualAmount() != null
                ? booking.getActualAmount()
                : booking.getTotalAmount();

        if (requiredAmount == null) {
            throw new IllegalStateException(
                "Booking amount is not available."
            );
        }

        return requiredAmount;
    }

    // Calculate transaction amount by type and status
    private BigDecimal sumTransactions(
            List<Payment> transactions,
            TransactionType type,
            PaymentStatus status) {

        return transactions.stream()
            .filter(p -> p.getTransactionType() == type)
            .filter(p -> p.getPaymentStatus() == status)
            .map(Payment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Create a new payment with ownership verification and booking-level locking
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Payment createPayment(
            Long bookingId,
            BigDecimal amount,
            PaymentMethod paymentMethod) {

        // Validate amount
        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "Payment amount must be greater than zero."
            );
        }

        // Validate payment method
        if (paymentMethod == null) {
            throw new IllegalArgumentException(
                "Payment method is required."
            );
        }

        // Find and lock booking according to the current user's role.
        // Customers can only access their own bookings.
        Booking booking = lockBookingForCurrentUser(bookingId);

        // Prevent payment for cancelled bookings
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalStateException(
                "Cannot create payment for a cancelled booking."
            );
        }

        // Get all booking transactions
        List<Payment> transactions =
            paymentRepository.findByBooking_Id(bookingId);

        // Calculate completed payments
        BigDecimal completedPayments = sumTransactions(
            transactions,
            TransactionType.PAYMENT,
            PaymentStatus.COMPLETED
        );

        // Calculate completed refunds
        BigDecimal completedRefunds = sumTransactions(
            transactions,
            TransactionType.REFUND,
            PaymentStatus.COMPLETED
        );

        // Calculate pending payments
        BigDecimal pendingPayments = sumTransactions(
            transactions,
            TransactionType.PAYMENT,
            PaymentStatus.PENDING
        );

        // Determine required amount
        BigDecimal requiredAmount = getRequiredAmount(booking);

        // Calculate remaining amount due
        BigDecimal remainingAmount =
            requiredAmount
                .subtract(completedPayments)
                .add(completedRefunds)
                .subtract(pendingPayments);

        if (remainingAmount.compareTo(BigDecimal.ZERO) < 0) {
            remainingAmount = BigDecimal.ZERO;
        }

        // Prevent overpayment
        if (amount.compareTo(remainingAmount) > 0) {
            throw new IllegalArgumentException(
                "Payment amount exceeds the remaining amount due."
            );
        }

        // Create payment transaction
        Payment payment = new Payment(
            booking,
            amount,
            paymentMethod
        );

        payment.setTransactionType(TransactionType.PAYMENT);

        return paymentRepository.save(payment);
    }

    // Validate a pending payment before confirmation
    private void validatePaymentCompletion(
            Booking booking,
            Payment currentPayment) {

        List<Payment> transactions =
            paymentRepository.findByBooking_Id(booking.getId());

        // Calculate completed payments
        BigDecimal completedPayments = sumTransactions(
            transactions,
            TransactionType.PAYMENT,
            PaymentStatus.COMPLETED
        );

        // Calculate completed refunds
        BigDecimal completedRefunds = sumTransactions(
            transactions,
            TransactionType.REFUND,
            PaymentStatus.COMPLETED
        );

        // Exclude current pending payment
        BigDecimal otherPendingPayments = transactions.stream()
            .filter(p -> !p.getId().equals(currentPayment.getId()))
            .filter(p -> p.getTransactionType() == TransactionType.PAYMENT)
            .filter(p -> p.getPaymentStatus() == PaymentStatus.PENDING)
            .map(Payment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal requiredAmount = getRequiredAmount(booking);

        // Calculate amount available for this confirmation
        BigDecimal remainingAmount =
            requiredAmount
                .subtract(completedPayments)
                .add(completedRefunds)
                .subtract(otherPendingPayments);

        if (remainingAmount.compareTo(BigDecimal.ZERO) < 0) {
            remainingAmount = BigDecimal.ZERO;
        }

        // Prevent confirmation exceeding the current booking amount
        if (currentPayment.getAmount().compareTo(remainingAmount) > 0) {
            throw new IllegalStateException(
                "Payment amount exceeds the remaining amount due "
                + "at confirmation."
            );
        }
    }

    // Validate a pending refund before confirmation
    private void validateRefundCompletion(
            Booking booking,
            Payment currentRefund) {

        // Find original payment
        if (currentRefund.getOriginalPayment() == null) {
            throw new IllegalStateException(
                "Original payment is required for refund confirmation."
            );
        }

        Long originalPaymentId =
            currentRefund.getOriginalPayment().getId();

        Payment originalPayment =
            findRequiredPaymentById(originalPaymentId);

        // Refresh original payment state
        entityManager.refresh(originalPayment);

        if (originalPayment.getTransactionType()
                != TransactionType.PAYMENT) {
            throw new IllegalStateException(
                "Refund must be linked to an original payment."
            );
        }

        if (originalPayment.getPaymentStatus()
                != PaymentStatus.COMPLETED) {
            throw new IllegalStateException(
                "Original payment must be completed before refund."
            );
        }

        // Get all transactions belonging to the booking
        List<Payment> transactions =
            paymentRepository.findByBooking_Id(booking.getId());

        // Calculate completed payments
        BigDecimal totalPaid = sumTransactions(
            transactions,
            TransactionType.PAYMENT,
            PaymentStatus.COMPLETED
        );

        // Calculate completed refunds
        BigDecimal completedRefunds = sumTransactions(
            transactions,
            TransactionType.REFUND,
            PaymentStatus.COMPLETED
        );

        // Exclude current refund from pending refunds
        BigDecimal otherPendingRefunds = transactions.stream()
            .filter(p -> !p.getId().equals(currentRefund.getId()))
            .filter(p -> p.getTransactionType() == TransactionType.REFUND)
            .filter(p -> p.getPaymentStatus() == PaymentStatus.PENDING)
            .map(Payment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal requiredAmount = getRequiredAmount(booking);

        // Calculate remaining refundable amount for booking
        BigDecimal remainingBookingRefund =
            totalPaid
                .subtract(requiredAmount)
                .subtract(completedRefunds)
                .subtract(otherPendingRefunds);

        if (remainingBookingRefund.compareTo(BigDecimal.ZERO) < 0) {
            remainingBookingRefund = BigDecimal.ZERO;
        }

        // Get refunds linked to original payment
        List<Payment> originalRefunds =
            paymentRepository
                .findByOriginalPayment_IdAndTransactionTypeAndPaymentStatus(
                    originalPaymentId,
                    TransactionType.REFUND,
                    PaymentStatus.COMPLETED
                );

        List<Payment> originalPendingRefunds =
            paymentRepository
                .findByOriginalPayment_IdAndTransactionTypeAndPaymentStatus(
                    originalPaymentId,
                    TransactionType.REFUND,
                    PaymentStatus.PENDING
                );

        // Calculate completed refund amount for original payment
        BigDecimal originalRefunded = originalRefunds.stream()
            .map(Payment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Exclude current refund from original pending refunds
        BigDecimal originalOtherPending = originalPendingRefunds.stream()
            .filter(p -> !p.getId().equals(currentRefund.getId()))
            .map(Payment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal remainingOriginalRefund =
            originalPayment.getAmount()
                .subtract(originalRefunded)
                .subtract(originalOtherPending);

        // Check original payment refund limit
        if (currentRefund.getAmount().compareTo(remainingOriginalRefund) > 0) {
            throw new IllegalStateException(
                "Refund amount exceeds the remaining refundable amount "
                + "of the original payment at confirmation."
            );
        }

        // Check overall booking refund limit
        if (currentRefund.getAmount().compareTo(remainingBookingRefund) > 0) {
            throw new IllegalStateException(
                "Refund amount exceeds the remaining refundable amount "
                + "of the booking at confirmation."
            );
        }
    }

    // Update payment or refund status - manager and admin only
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Payment updatePaymentStatus(
            Long id,
            PaymentStatus paymentStatus) {

        requireStaffRole();

        if (paymentStatus == null) {
            throw new IllegalArgumentException(
                "Payment status is required."
            );
        }

        // Find transaction to identify its booking
        Payment paymentReference = findRequiredPaymentById(id);

        Long bookingId = paymentReference.getBooking().getId();

        // Lock booking before updating transaction status
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Booking not found with ID: " + bookingId
                    )
                );

        // Reload transaction after obtaining lock
        Payment payment = findRequiredPaymentById(id);

        // Refresh current payment state
        entityManager.refresh(payment);

        // Allow repeated requests with the same status
        if (payment.getPaymentStatus() == paymentStatus) {
            return payment;
        }

        // Only pending transactions can change status
        if (payment.getPaymentStatus() != PaymentStatus.PENDING) {
            throw new IllegalStateException(
                "Only pending transactions can be updated."
            );
        }

        // New transactions can only be completed or failed
        if (paymentStatus != PaymentStatus.COMPLETED
                && paymentStatus != PaymentStatus.FAILED) {
            throw new IllegalArgumentException(
                "Transaction can only be completed or failed."
            );
        }

        // Revalidate limits before completing the transaction
        if (paymentStatus == PaymentStatus.COMPLETED) {

            if (payment.getTransactionType() == TransactionType.PAYMENT) {

                validatePaymentCompletion(booking, payment);

            } else if (payment.getTransactionType() == TransactionType.REFUND) {

                validateRefundCompletion(booking, payment);

            } else {

                throw new IllegalStateException(
                    "Unsupported transaction type."
                );
            }
        }

        // Update transaction status
        payment.setPaymentStatus(paymentStatus);

        // Record transaction completion time
        if (paymentStatus == PaymentStatus.COMPLETED
                && payment.getPaymentDate() == null) {

            payment.setPaymentDate(LocalDateTime.now());
        }

        return paymentRepository.save(payment);
    }

    // Create a refund transaction - manager and admin only
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Payment createRefund(
            Long originalPaymentId,
            BigDecimal amount,
            PaymentMethod refundMethod) {

        requireStaffRole();

        // Validate refund amount
        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "Refund amount must be greater than zero."
            );
        }

        // Validate refund method
        if (refundMethod == null) {
            throw new IllegalArgumentException(
                "Refund method is required."
            );
        }

        // Find original payment to identify its booking
        Payment paymentReference =
            findRequiredPaymentById(originalPaymentId);

        Long bookingId = paymentReference.getBooking().getId();

        // Lock booking before checking refund limits
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Booking not found with ID: " + bookingId
                    )
                );

        // Reload original payment
        Payment originalPayment =
            findRequiredPaymentById(originalPaymentId);

        entityManager.refresh(originalPayment);

        // Only PAYMENT transactions can be refunded
        if (originalPayment.getTransactionType()
                != TransactionType.PAYMENT) {
            throw new IllegalArgumentException(
                "Refund must be linked to an original payment."
            );
        }

        // Only completed payments can be refunded
        if (originalPayment.getPaymentStatus()
                != PaymentStatus.COMPLETED) {
            throw new IllegalStateException(
                "Only completed payments can be refunded."
            );
        }

        // Get all booking transactions
        List<Payment> bookingTransactions =
            paymentRepository.findByBooking_Id(bookingId);

        // Calculate total successfully paid
        BigDecimal totalPaid = sumTransactions(
            bookingTransactions,
            TransactionType.PAYMENT,
            PaymentStatus.COMPLETED
        );

        // Calculate completed refunds
        BigDecimal completedRefunds = sumTransactions(
            bookingTransactions,
            TransactionType.REFUND,
            PaymentStatus.COMPLETED
        );

        // Calculate pending refunds
        BigDecimal pendingRefunds = sumTransactions(
            bookingTransactions,
            TransactionType.REFUND,
            PaymentStatus.PENDING
        );

        // Determine required booking amount
        BigDecimal requiredAmount = getRequiredAmount(booking);

        // Calculate remaining refundable amount
        BigDecimal remainingBookingRefund =
            totalPaid
                .subtract(requiredAmount)
                .subtract(completedRefunds)
                .subtract(pendingRefunds);

        if (remainingBookingRefund.compareTo(BigDecimal.ZERO) < 0) {
            remainingBookingRefund = BigDecimal.ZERO;
        }

        // Get refunds linked to original payment
        List<Payment> originalCompletedRefunds =
            paymentRepository
                .findByOriginalPayment_IdAndTransactionTypeAndPaymentStatus(
                    originalPaymentId,
                    TransactionType.REFUND,
                    PaymentStatus.COMPLETED
                );

        List<Payment> originalPendingRefunds =
            paymentRepository
                .findByOriginalPayment_IdAndTransactionTypeAndPaymentStatus(
                    originalPaymentId,
                    TransactionType.REFUND,
                    PaymentStatus.PENDING
                );

        // Calculate completed refund amount
        BigDecimal originalRefunded =
            originalCompletedRefunds.stream()
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calculate pending refund amount
        BigDecimal originalPending =
            originalPendingRefunds.stream()
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calculate remaining refundable amount for original payment
        BigDecimal remainingOriginalRefund =
            originalPayment.getAmount()
                .subtract(originalRefunded)
                .subtract(originalPending);

        // Check original payment refund limit
        if (amount.compareTo(remainingOriginalRefund) > 0) {
            throw new IllegalArgumentException(
                "Refund amount exceeds the remaining refundable amount "
                + "of the original payment."
            );
        }

        // Check overall booking refund limit
        if (amount.compareTo(remainingBookingRefund) > 0) {
            throw new IllegalArgumentException(
                "Refund amount exceeds the remaining refundable amount "
                + "of the booking."
            );
        }

        // Create refund transaction
        Payment refund = new Payment(
            booking,
            amount,
            refundMethod
        );

        refund.setTransactionType(TransactionType.REFUND);
        refund.setOriginalPayment(originalPayment);

        return paymentRepository.save(refund);
    }
}
