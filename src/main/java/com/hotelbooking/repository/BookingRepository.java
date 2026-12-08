
package com.hotelbooking.repository;

import com.hotelbooking.entity.Booking;
import com.hotelbooking.entity.BookingStatus;

import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Check overlapping bookings for a room
    boolean existsByRoom_IdAndStatusInAndCheckInDateLessThanAndCheckOutDateGreaterThan(
            Long roomId,
            Collection<BookingStatus> statuses,
            LocalDate checkOutDate,
            LocalDate checkInDate
    );

    // Check overlapping bookings, excluding the current booking
    boolean existsByRoom_IdAndIdNotAndStatusInAndCheckInDateLessThanAndCheckOutDateGreaterThan(
            Long roomId,
            Long bookingId,
            Collection<BookingStatus> statuses,
            LocalDate checkOutDate,
            LocalDate checkInDate
    );

    // Check whether a customer has existing bookings
    boolean existsByCustomer_Id(Long customerId);

    // Lock a booking while processing financial transactions
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT b FROM Booking b WHERE b.id = :id")
    Optional<Booking> findByIdForUpdate(@Param("id") Long id);

    // Get all bookings by customer
    List<Booking> findByCustomer_Id(Long customerId);

    // Find a booking belonging to a specific customer
    Optional<Booking> findByIdAndCustomer_Id(
            Long bookingId,
            Long customerId
    );

    // Lock a booking belonging to a specific customer
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT b FROM Booking b
        WHERE b.id = :bookingId
        AND b.customer.id = :customerId
        """)
    Optional<Booking> findByIdAndCustomer_IdForUpdate(
            @Param("bookingId") Long bookingId,
            @Param("customerId") Long customerId
    );

}
