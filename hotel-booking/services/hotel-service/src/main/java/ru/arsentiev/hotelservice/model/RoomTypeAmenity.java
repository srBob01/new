package ru.arsentiev.hotelservice.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;

import static jakarta.persistence.FetchType.LAZY;
import static jakarta.persistence.GenerationType.IDENTITY;
import static org.hibernate.annotations.OnDeleteAction.CASCADE;

@Entity
@Table(name = "room_type_amenities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomTypeAmenity {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "room_type_id", nullable = false)
    @OnDelete(action = CASCADE)
    private RoomType roomType;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "amenity_id", nullable = false)
    private Amenity amenity;
}

