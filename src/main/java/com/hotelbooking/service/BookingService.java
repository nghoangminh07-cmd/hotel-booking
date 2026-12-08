
package com.hotelbooking.service;

import com.hotelbooking.entity.Booking;
import com.hotelbooking.entity.BookingStatus;
import com.hotelbooking.entity.Customer;
import com.hotelbooking.entity.Room;

import com.hotelbooking.repository.BookingRepository;
import com.hotelbooking.repository.CustomerRepository;
import com.hotelbooking.repository.RoomRepository;
import com.hotelbooking.repository.PaymentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final RoomRepository roomRepository;
    private final PaymentRepository paymentRepository;
    private final CurrentUserService currentUserService;

    // Constructor injection
    public BookingService(
            BookingRepository bookingRepository,
            CustomerRepository customerRepository,
            RoomRepository roomRepository,
            PaymentRepository paymentRepository,
            CurrentUserService currentUserService) {

        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
        this.roomRepository = roomRepository;
        this.paymentRepository = paymentRepository;
        this.currentUserService = currentUserService;
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get all bookings belonging to the current customer
    public List<Booking> getBookingsForCurrentCustomer() {

        Long customerId =
                currentUserService.getCurrentCustomerId();

        return bookingRepository.findByCustomer_Id(customerId);
    }

    // Get a booking belonging to the current customer
    public Booking getBookingForCurrentCustomer(Long bookingId) {

        Long customerId =
                currentUserService.getCurrentCustomerId();

        return bookingRepository
                .findByIdAndCustomer_Id(bookingId, customerId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Booking not found."
                        )
                );
    }

    // Get booking by ID
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Booking not found with ID: " + id
                    )
                );
    }

    // Check whether a booking has financial transactions
    private boolean hasPaymentTransactions(Long bookingId) {
        return !paymentRepository.findByBooking_Id(bookingId).isEmpty();
    }

    // Lock room for booking operations
    private Room lockRoom(Long roomId) {
        return roomRepository.findByIdForUpdate(roomId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Room not found with ID: " + roomId
                    )
                );
    }

    // Create a new booking with room-level locking
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Booking createBooking(
            Long customerId,
            Long roomId,
            LocalDate checkInDate,
            LocalDate checkOutDate) {

        // Validate booking dates
        if (checkInDate == null || checkOutDate == null) {
            throw new IllegalArgumentException(
                "Check-in and check-out dates are required."
            );
        }

        if (!checkOutDate.isAfter(checkInDate)) {
            throw new IllegalArgumentException(
                "Check-out date must be after check-in date."
            );
        }

        // Find customer
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Customer not found with ID: " + customerId
                    )
                );

        // Find and lock room
        Room room = lockRoom(roomId);

        // Check room status
        if (!"ACTIVE".equalsIgnoreCase(room.getStatus())) {
            throw new IllegalStateException(
                "This room is not available for booking."
            );
        }

        // Booking statuses that block room availability
        List<BookingStatus> blockingStatuses = List.of(
            BookingStatus.PENDING,
            BookingStatus.CONFIRMED,
            BookingStatus.CHECKED_IN
        );

        // Check overlapping bookings
        boolean hasConflict =
            bookingRepository
                .existsByRoom_IdAndStatusInAndCheckInDateLessThanAndCheckOutDateGreaterThan(
                    roomId,
                    blockingStatuses,
                    checkOutDate,
                    checkInDate
                );

        if (hasConflict) {
            throw new IllegalStateException(
                "Room is already booked for the selected dates."
            );
        }

        // Calculate number of nights
        long nights = ChronoUnit.DAYS.between(
            checkInDate,
            checkOutDate
        );

        // Calculate total booking amount
        BigDecimal totalAmount =
            room.getPricePerNight()
                .multiply(BigDecimal.valueOf(nights));

        // Create and save booking
        Booking booking = new Booking(
            customer,
            room,
            checkInDate,
            checkOutDate,
            totalAmount
        );

        return bookingRepository.save(booking);
    }

    // Update an existing booking with financial protection
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Booking updateBooking(
            Long bookingId,
            Long customerId,
            Long roomId,
            LocalDate checkInDate,
            LocalDate checkOutDate) {

        // Lock existing booking
        Booking existingBooking =
            bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Booking not found with ID: " + bookingId
                    )
                );

        // Only pending or confirmed bookings can be updated
        if (existingBooking.getStatus() != BookingStatus.PENDING
                && existingBooking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException(
                "Only pending or confirmed bookings can be updated."
            );
        }

        // Prevent modification after financial transactions exist
        if (hasPaymentTransactions(bookingId)) {
            throw new IllegalStateException(
                "Bookings with payment transactions cannot be modified."
            );
        }

        // Validate booking dates
        if (checkInDate == null || checkOutDate == null) {
            throw new IllegalArgumentException(
                "Check-in and check-out dates are required."
            );
        }

        if (!checkOutDate.isAfter(checkInDate)) {
            throw new IllegalArgumentException(
                "Check-out date must be after check-in date."
            );
        }

        // Find customer
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Customer not found with ID: " + customerId
                    )
                );

        // Get current and target room IDs
        Long currentRoomId = existingBooking.getRoom().getId();

        // Lock both rooms in ascending ID order
        Room room;

        if (currentRoomId.equals(roomId)) {

            room = lockRoom(roomId);

        } else if (currentRoomId.compareTo(roomId) < 0) {

            lockRoom(currentRoomId);
            room = lockRoom(roomId);

        } else {

            room = lockRoom(roomId);
            lockRoom(currentRoomId);
        }

        // Check room status
        if (!"ACTIVE".equalsIgnoreCase(room.getStatus())) {
            throw new IllegalStateException(
                "This room is not available for booking."
            );
        }

        // Booking statuses that block room availability
        List<BookingStatus> blockingStatuses = List.of(
            BookingStatus.PENDING,
            BookingStatus.CONFIRMED,
            BookingStatus.CHECKED_IN
        );

        // Check overlapping bookings
        boolean hasConflict =
            bookingRepository
                .existsByRoom_IdAndIdNotAndStatusInAndCheckInDateLessThanAndCheckOutDateGreaterThan(
                    roomId,
                    bookingId,
                    blockingStatuses,
                    checkOutDate,
                    checkInDate
                );

        if (hasConflict) {
            throw new IllegalStateException(
                "Room is already booked for the selected dates."
            );
        }

        // Recalculate booking amount
        long nights = ChronoUnit.DAYS.between(
            checkInDate,
            checkOutDate
        );

        BigDecimal totalAmount =
            room.getPricePerNight()
                .multiply(BigDecimal.valueOf(nights));

        // Update booking information
        existingBooking.setCustomer(customer);
        existingBooking.setRoom(room);
        existingBooking.setCheckInDate(checkInDate);
        existingBooking.setCheckOutDate(checkOutDate);
        existingBooking.setTotalAmount(totalAmount);

        return bookingRepository.save(existingBooking);
    }

    // Cancel an existing booking with financial protection
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Booking cancelBooking(Long bookingId) {

        // Lock booking before cancellation
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Booking not found with ID: " + bookingId
                    )
                );

        // Only pending or confirmed bookings can be cancelled
        if (booking.getStatus() != BookingStatus.PENDING
                && booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException(
                "Only pending or confirmed bookings can be cancelled."
            );
        }

        // Prevent cancellation after financial transactions exist
        if (hasPaymentTransactions(bookingId)) {
            throw new IllegalStateException(
                "Bookings with payment transactions cannot be cancelled."
            );
        }

        // Lock associated room
        lockRoom(booking.getRoom().getId());

        // Preserve booking history
        booking.setStatus(BookingStatus.CANCELLED);

        return bookingRepository.save(booking);
    }

    // Cancel a booking belonging to the current customer
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Booking cancelBookingForCurrentCustomer(Long bookingId) {

        // Get the authenticated customer's ID
        Long customerId =
                currentUserService.getCurrentCustomerId();

        // Lock booking and verify ownership
        Booking booking =
                bookingRepository.findByIdAndCustomer_IdForUpdate(
                        bookingId,
                        customerId
                )
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Booking not found."
                    )
                );

        // Only pending or confirmed bookings can be cancelled
        if (booking.getStatus() != BookingStatus.PENDING
                && booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException(
                "Only pending or confirmed bookings can be cancelled."
            );
        }

        // Prevent cancellation after financial transactions exist
        if (hasPaymentTransactions(bookingId)) {
            throw new IllegalStateException(
                "Bookings with payment transactions cannot be cancelled."
            );
        }

        // Lock associated room
        lockRoom(booking.getRoom().getId());

        // Preserve booking history
        booking.setStatus(BookingStatus.CANCELLED);

        return bookingRepository.save(booking);
    }

    // Confirm an existing booking with booking-level locking
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Booking confirmBooking(Long bookingId) {

        // Lock booking before confirmation
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Booking not found with ID: " + bookingId
                    )
                );

        // Validate current status
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new IllegalStateException(
                "Only pending bookings can be confirmed."
            );
        }

        // Update booking status
        booking.setStatus(BookingStatus.CONFIRMED);

        return bookingRepository.save(booking);
    }

    // Check in a customer with booking-level locking
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Booking checkInBooking(Long bookingId) {

        // Lock booking before check-in
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Booking not found with ID: " + bookingId
                    )
                );

        // Validate current status
        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException(
                "Only confirmed bookings can be checked in."
            );
        }

        // Validate scheduled check-in date
        if (LocalDate.now().isBefore(booking.getCheckInDate())) {
            throw new IllegalStateException(
                "Cannot check in before the scheduled check-in date."
            );
        }

        // Update booking status
        booking.setStatus(BookingStatus.CHECKED_IN);

        return bookingRepository.save(booking);
    }

    // Check out a customer with booking and room locking
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Booking checkOutBooking(Long bookingId) {

        // Lock booking first
        Booking booking = bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Booking not found with ID: " + bookingId
                    )
                );

        // Validate booking status
        if (booking.getStatus() != BookingStatus.CHECKED_IN) {
            throw new IllegalStateException(
                "Only checked-in bookings can be checked out."
            );
        }

        // Lock associated room
        Room room = lockRoom(booking.getRoom().getId());

        // Record actual check-out time
        LocalDateTime actualCheckOut = LocalDateTime.now();
        LocalDate actualCheckOutDate = actualCheckOut.toLocalDate();

        // Validate actual check-out date
        if (actualCheckOutDate.isBefore(booking.getCheckInDate())) {
            throw new IllegalStateException(
                "Actual check-out date cannot be before check-in date."
            );
        }

        // Calculate actual number of nights
        long actualNights = ChronoUnit.DAYS.between(
            booking.getCheckInDate(),
            actualCheckOutDate
        );

        // Calculate actual accommodation amount
        BigDecimal actualAmount =
            room.getPricePerNight()
                .multiply(BigDecimal.valueOf(actualNights));

        // Preserve original booking amount
        booking.setActualCheckOutDate(actualCheckOut);
        booking.setActualAmount(actualAmount);

        // Update booking status
        booking.setStatus(BookingStatus.CHECKED_OUT);

        return bookingRepository.save(booking);
    }
}
