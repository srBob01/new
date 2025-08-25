package ru.arsentiev.hotelservice.model;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;

import static jakarta.persistence.FetchType.LAZY;
import static jakarta.persistence.GenerationType.IDENTITY;
import static org.hibernate.annotations.OnDeleteAction.CASCADE;

@Entity
@Table(name = "room_type_beds")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomTypeBed {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "room_type_id", nullable = false)
    @OnDelete(action = CASCADE)
    private RoomType roomType;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "bed_type_id", nullable = false)
    private BedType bedType;

    @Column(name = "quantity", nullable = false)
    private int quantity;
}