package ru.arsentiev.hotelservice.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.FetchType.LAZY;
import static jakarta.persistence.GenerationType.IDENTITY;
import static org.hibernate.annotations.OnDeleteAction.CASCADE;

@Entity
@Table(name = "room_types")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class RoomType {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    @OnDelete(action = CASCADE)
    private Hotel hotel;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "area", nullable = false)
    private Integer area;

    @Column(name = "max_occupancy", nullable = false)
    private int maxOccupancy;

    @OneToMany(mappedBy = "roomType", fetch = LAZY)
    @Builder.Default
    private Set<RoomTypePhoto> photos = new HashSet<>();

    @OneToMany(mappedBy = "roomType", fetch = LAZY)
    @Builder.Default
    private Set<RoomTypeAmenity> amenities = new HashSet<>();

    @OneToMany(mappedBy = "roomType", fetch = LAZY)
    @Builder.Default
    private Set<RoomTypeBed> beds = new HashSet<>();

    @OneToMany(mappedBy = "roomType", fetch = LAZY)
    @Builder.Default
    private Set<RoomTypeAvailability> availability = new HashSet<>();
}
