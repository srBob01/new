package ru.arsentiev.dto;

import java.time.LocalDate;
import java.util.UUID;

public class RoomTypeAvailabilityEvent {
    private UUID id;
    private Long roomTypeId;
    private LocalDate date;
    private int availableRooms;

    public RoomTypeAvailabilityEvent(UUID uuid, Long roomTypeId, LocalDate date, int availableRooms) {
        this.id = uuid;
        this.roomTypeId = roomTypeId;
        this.date = date;
        this.availableRooms = availableRooms;
    }

    public RoomTypeAvailabilityEvent() {
    }

    public Long getRoomTypeId() {
        return roomTypeId;
    }

    public void setRoomTypeId(Long roomTypeId) {
        this.roomTypeId = roomTypeId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(int availableRooms) {
        this.availableRooms = availableRooms;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}
