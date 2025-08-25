package ru.arsentiev.hotelservice.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomFilterWithList {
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
    private List<Long> amenityIds;
    private List<Long> bedTypeIds;
}
