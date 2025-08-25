-- changeset srBob01:010-create-room-type-beds.sql

CREATE TABLE room_type_beds
(
    id           BIGSERIAL PRIMARY KEY,
    room_type_id BIGINT  NOT NULL,
    bed_type_id  BIGINT  NOT NULL,
    quantity     INTEGER NOT NULL,
    CONSTRAINT uk_rtb_rt_bt UNIQUE (room_type_id, bed_type_id),
    CONSTRAINT fk_rtb_room_type FOREIGN KEY (room_type_id) REFERENCES room_types (id) ON DELETE CASCADE,
    CONSTRAINT fk_rtb_bed_type FOREIGN KEY (bed_type_id) REFERENCES bed_types (id)
);

CREATE INDEX idx_rtb_rt ON room_type_beds (room_type_id);
CREATE INDEX idx_rtb_bt ON room_type_beds (bed_type_id);
