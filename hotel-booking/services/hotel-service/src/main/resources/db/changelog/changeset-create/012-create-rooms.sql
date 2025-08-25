-- changeset srBob01:012-create-rooms.sql

CREATE TABLE rooms
(
    id           BIGSERIAL PRIMARY KEY,
    room_type_id BIGINT       NOT NULL,
    room_number  VARCHAR(255) NOT NULL,
    CONSTRAINT uk_rooms_rt_number UNIQUE (room_type_id, room_number),
    CONSTRAINT fk_rooms_room_type FOREIGN KEY (room_type_id) REFERENCES room_types (id) ON DELETE CASCADE
);

CREATE INDEX idx_rooms_rt ON rooms (room_type_id);
