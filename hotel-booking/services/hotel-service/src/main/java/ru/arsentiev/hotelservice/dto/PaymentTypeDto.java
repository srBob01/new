package ru.arsentiev.hotelservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentTypeDto {
    private Long id;
    private String name;
}
