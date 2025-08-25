package ru.arsentiev.hotelservice.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomFilter {
    private String cityName;
    private String hotelName;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private Integer starsMin;
    private Integer maxOccupancy;
    private Integer countRooms;
    private Long bookingTypeId;
    private Long paymentTypeId;
    private RoomSortType roomSortType;
}
