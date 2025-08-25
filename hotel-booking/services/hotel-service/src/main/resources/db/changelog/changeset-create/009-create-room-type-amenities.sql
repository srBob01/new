-- changeset srBob01:009-create-room-type-amenities.sql

CREATE TABLE room_type_amenities
(
    id           BIGSERIAL PRIMARY KEY,
    room_type_id BIGINT NOT NULL,
    amenity_id   BIGINT NOT NULL,
    CONSTRAINT fk_rta_room_type FOREIGN KEY (room_type_id) REFERENCES room_types (id) ON DELETE CASCADE,
    CONSTRAINT fk_rta_amenity FOREIGN KEY (amenity_id) REFERENCES amenities (id),
    CONSTRAINT uk_amenities_rt_a UNIQUE (room_type_id, amenity_id)
);

CREATE INDEX idx_rta_rt ON room_type_amenities (room_type_id);
CREATE INDEX idx_rta_am ON room_type_amenities (amenity_id);
