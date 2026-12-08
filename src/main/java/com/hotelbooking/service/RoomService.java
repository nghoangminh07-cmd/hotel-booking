
package com.hotelbooking.service;

import com.hotelbooking.entity.Room;
import com.hotelbooking.repository.RoomRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class RoomService {

    private final RoomRepository roomRepository;

    // Constructor injection
    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // Get all rooms
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // Get active rooms only
public List<Room> getActiveRooms() {
    return roomRepository.findByStatus("ACTIVE");
}

    // Get room by ID
    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Room not found with ID: " + id
                    )
                );
    }

    // Create a new room
    @Transactional
    public Room createRoom(Room room) {

        if (room == null) {
            throw new IllegalArgumentException(
                "Room information is required."
            );
        }

        if (room.getRoomNumber() == null ||
                room.getRoomNumber().isBlank()) {
            throw new IllegalArgumentException(
                "Room number is required."
            );
        }

        String roomNumber = room.getRoomNumber().trim();

        if (roomRepository.existsByRoomNumber(roomNumber)) {
            throw new IllegalArgumentException(
                "Room number already exists."
            );
        }

        room.setRoomNumber(roomNumber);

        return roomRepository.save(room);
    }

    // Update room information
    @Transactional
    public Room updateRoom(Long id, Room roomDetails) {

        if (roomDetails == null) {
            throw new IllegalArgumentException(
                "Room information is required."
            );
        }

        if (roomDetails.getRoomNumber() == null ||
                roomDetails.getRoomNumber().isBlank()) {
            throw new IllegalArgumentException(
                "Room number is required."
            );
        }

        Room existingRoom = getRoomById(id);

        String roomNumber = roomDetails.getRoomNumber().trim();

        // Check duplicate room number, excluding current room
        if (roomRepository.existsByRoomNumberAndIdNot(roomNumber, id)) {
            throw new IllegalArgumentException(
                "Room number already exists."
            );
        }

        existingRoom.setRoomNumber(roomNumber);
        existingRoom.setRoomType(roomDetails.getRoomType());
        existingRoom.setPricePerNight(roomDetails.getPricePerNight());
        existingRoom.setCapacity(roomDetails.getCapacity());
        existingRoom.setStatus(roomDetails.getStatus());
        existingRoom.setDescription(roomDetails.getDescription());

        return roomRepository.save(existingRoom);
    }

    // Delete a room
    @Transactional
    public void deleteRoom(Long id) {

        if (!roomRepository.existsById(id)) {
            throw new IllegalArgumentException(
                "Room not found with ID: " + id
            );
        }

        roomRepository.deleteById(id);
    }
}
