
package com.hotelbooking.repository;

import com.hotelbooking.entity.Payment;
import com.hotelbooking.entity.PaymentStatus;
import com.hotelbooking.entity.TransactionType;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Get all transactions associated with a booking
    List<Payment> findByBooking_Id(Long bookingId);

    // Find transactions by booking, type and status
    List<Payment> findByBooking_IdAndTransactionTypeAndPaymentStatus(
            Long bookingId,
            TransactionType transactionType,
            PaymentStatus paymentStatus
    );

    // Find refunds associated with an original payment
    List<Payment> findByOriginalPayment_IdAndTransactionTypeAndPaymentStatus(
            Long originalPaymentId,
            TransactionType transactionType,
            PaymentStatus paymentStatus
    );

    // Get all transactions belonging to a customer
    List<Payment> findByBooking_Customer_Id(Long customerId);

    // Find a transaction belonging to a specific customer
    Optional<Payment> findByIdAndBooking_Customer_Id(
            Long paymentId,
            Long customerId
    );
}
