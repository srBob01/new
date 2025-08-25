-- changeset srBob01:003-create-rooms.sql
CREATE TABLE rooms
(
    id           BIGSERIAL PRIMARY KEY,
    room_type_id BIGINT       NOT NULL,
    room_number  VARCHAR(255) NOT NULL,
    CONSTRAINT uk_rooms_rt_number UNIQUE (room_type_id, room_number)
);

CREATE INDEX idx_rooms_rt ON rooms (room_type_id);
