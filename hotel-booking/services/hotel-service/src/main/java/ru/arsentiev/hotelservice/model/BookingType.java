package ru.arsentiev.hotelservice.model;

import jakarta.persistence.*;
import lombok.*;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "booking_types")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingType {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "code", nullable = false)
    private BookingTypeCode code;
}
