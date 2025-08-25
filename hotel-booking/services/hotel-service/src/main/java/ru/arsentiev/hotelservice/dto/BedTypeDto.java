package ru.arsentiev.hotelservice.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BedTypeDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal widthCm;
}
