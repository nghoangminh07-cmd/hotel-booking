
package com.hotelbooking.repository;

import com.hotelbooking.entity.Room;

import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Long> {

    // Check whether a room number already exists
    boolean existsByRoomNumber(String roomNumber);

    // Check duplicate room number, excluding current room
    boolean existsByRoomNumberAndIdNot(String roomNumber, Long id);

    // Get rooms by status
    List<Room> findByStatus(String status);

    // Lock a room while processing booking operations
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM Room r WHERE r.id = :id")
    Optional<Room> findByIdForUpdate(@Param("id") Long id);

}
