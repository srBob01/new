-- changeset srBob01:009-room-assignments.sql
CREATE TABLE room_assignments
(
    id                   BIGSERIAL PRIMARY KEY,
    room_type_id         BIGINT       NOT NULL,
    room_number          VARCHAR(255) NOT NULL,
    reservation_id       BIGINT       NOT NULL,
    index_in_reservation INTEGER      NOT NULL,
    CONSTRAINT uk_ra_res_idx UNIQUE (room_type_id, reservation_id, index_in_reservation)
);
CREATE INDEX idx_ra_type_number ON room_assignments (room_type_id, room_number);
