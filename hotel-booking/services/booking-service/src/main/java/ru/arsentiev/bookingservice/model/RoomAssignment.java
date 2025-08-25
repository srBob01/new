package ru.arsentiev.bookingservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "room_assignments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "room_type_id", nullable = false)
    private Long roomTypeId;
    @Column(name = "room_number", nullable = false)
    private String roomNumber;
    @Column(name = "reservation_id", nullable = false)
    private Long reservationId;
    @Column(name = "index_in_reservation", nullable = false)
    private Integer indexInReservation;
}

