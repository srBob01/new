-- changeset srBob01:007-create-room-types.sql

CREATE TABLE room_types
(
    id            BIGSERIAL PRIMARY KEY,
    hotel_id      BIGINT         NOT NULL,
    name          VARCHAR(255)   NOT NULL,
    description   TEXT,
    price         NUMERIC(10, 2) NOT NULL,
    area          INTEGER        NOT NULL,
    max_occupancy INTEGER        NOT NULL,
    CONSTRAINT fk_room_types_hotel FOREIGN KEY (hotel_id) REFERENCES hotels (id) ON DELETE CASCADE
);

CREATE INDEX idx_room_types_hotel ON room_types (hotel_id);
CREATE INDEX idx_room_types_price ON room_types (price);
CREATE INDEX idx_room_types_occupancy ON room_types (max_occupancy);

CREATE INDEX idx_rt_price_occupancy_id
    ON room_types (price, max_occupancy, id);
