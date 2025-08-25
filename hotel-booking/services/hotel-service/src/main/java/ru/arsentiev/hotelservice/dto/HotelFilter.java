package ru.arsentiev.hotelservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HotelFilter {
    private String cityName;
    private String hotelName;

    private Integer starsMin;

    private Long paymentTypeId;
    private Long bookingTypeId;

    private HotelSortType hotelSortType;
}
