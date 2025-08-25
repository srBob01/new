package ru.arsentiev.hotelservice.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomTypeBigDto {
    private Long id;
    private String hotelName;
    private String cityName;
    private int stars;
    private String bookingType;
    private String paymentType;
    private String name;
    private String description;
    private BigDecimal pricePerDay;
    private BigDecimal pricePerPeriod;
    private BigDecimal area;
    private int maxOccupancy;
    private List<String> amenities;
    private List<String> bedTypes;
    private List<String> photoUrls;
}
