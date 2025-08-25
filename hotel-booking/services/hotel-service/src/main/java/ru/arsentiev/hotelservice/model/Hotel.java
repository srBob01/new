package ru.arsentiev.hotelservice.model;

import jakarta.persistence.*;
import lombok.*;

import static jakarta.persistence.FetchType.EAGER;
import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "hotels")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hotel {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "stars", nullable = false)
    private int stars;

    @Column(name = "distance_to_center_meters", nullable = false)
    private int distanceToCenterMeters;

    @Column(name = "address", nullable = false)
    private String address;

    @ManyToOne(fetch = EAGER)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @ManyToOne(fetch = EAGER)
    @JoinColumn(name = "payment_type_id", nullable = false)
    private PaymentType paymentType;

    @ManyToOne(fetch = EAGER)
    @JoinColumn(name = "booking_type_id", nullable = false)
    private BookingType bookingType;
}
