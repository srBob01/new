package ru.arsentiev.hotelservice.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomTypeShortDto {
    private Long id;
    private String hotelName;
    private int stars;
    private String name;
    private BigDecimal pricePerDay;
    private BigDecimal pricePerPeriod;
    private List<String> photoUrls;
}
