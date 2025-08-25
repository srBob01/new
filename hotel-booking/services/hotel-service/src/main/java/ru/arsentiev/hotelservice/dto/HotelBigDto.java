package ru.arsentiev.hotelservice.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HotelBigDto {
    private Long id;
    private String name;
    private String cityName;
    private int stars;
    private int distanceToCenterMeters;
    private String address;
    private String paymentType;
    private String bookingType;
}
