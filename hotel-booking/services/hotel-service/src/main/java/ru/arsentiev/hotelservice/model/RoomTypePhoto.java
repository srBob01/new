package ru.arsentiev.hotelservice.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;

import static jakarta.persistence.FetchType.LAZY;
import static jakarta.persistence.GenerationType.IDENTITY;
import static org.hibernate.annotations.OnDeleteAction.CASCADE;

@Entity
@Table(name = "room_type_photos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomTypePhoto {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "room_type_id", nullable = false)
    @OnDelete(action = CASCADE)
    private RoomType roomType;

    @Column(name = "url", nullable = false)
    private String url;

    @Column(name = "display_order", nullable = false)
    private int displayOrder;
}
