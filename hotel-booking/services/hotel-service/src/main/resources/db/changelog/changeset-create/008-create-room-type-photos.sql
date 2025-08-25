-- changeset srBob01:008-create-room-type-photos.sql

CREATE TABLE room_type_photos
(
    id            BIGSERIAL PRIMARY KEY,
    room_type_id  BIGINT       NOT NULL,
    url           VARCHAR(255) NOT NULL,
    display_order INTEGER      NOT NULL,
    CONSTRAINT fk_rtp_room_type FOREIGN KEY (room_type_id) REFERENCES room_types (id) ON DELETE CASCADE,
    CONSTRAINT uk_photos_rt_url UNIQUE (room_type_id, url)
);

CREATE INDEX idx_rtp_rt ON room_type_photos (room_type_id);
