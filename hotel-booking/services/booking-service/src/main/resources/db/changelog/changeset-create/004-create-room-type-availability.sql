-- changeset srBob01:004-create-room-type-availability.sql
CREATE TABLE room_type_availability
(
    id              BIGSERIAL PRIMARY KEY,
    room_type_id    BIGINT  NOT NULL,
    date            DATE    NOT NULL,
    total_rooms     INTEGER NOT NULL,
    available_rooms INTEGER NOT NULL,
    CONSTRAINT uk_rta_rt_date UNIQUE (room_type_id, date)
);

CREATE INDEX idx_rta_date ON room_type_availability (date);
