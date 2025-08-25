-- changeset srBob01:011-create-room-type-availability.sql

CREATE TABLE room_type_availability
(
    id              BIGSERIAL PRIMARY KEY,
    room_type_id    BIGINT  NOT NULL,
    date            DATE    NOT NULL,
    total_rooms     INTEGER NOT NULL,
    available_rooms INTEGER NOT NULL,
    CONSTRAINT uk_avail_rt_date UNIQUE (room_type_id, date),
    CONSTRAINT fk_rta_room_type FOREIGN KEY (room_type_id) REFERENCES room_types (id) ON DELETE CASCADE
);

CREATE INDEX idx_avail_date ON room_type_availability (date);
