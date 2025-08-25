-- changeset srBob01:006-create-hotels.sql

CREATE TABLE hotels
(
    id                        BIGSERIAL PRIMARY KEY,
    name                      VARCHAR(255) NOT NULL,
    stars                     INTEGER      NOT NULL,
    distance_to_center_meters INTEGER      NOT NULL,
    address                   VARCHAR(255) NOT NULL,
    city_id                   BIGINT       NOT NULL,
    payment_type_id           BIGINT       NOT NULL,
    booking_type_id           BIGINT       NOT NULL,
    CONSTRAINT fk_hotels_city FOREIGN KEY (city_id) REFERENCES cities (id),
    CONSTRAINT fk_hotels_payment FOREIGN KEY (payment_type_id) REFERENCES payment_types (id),
    CONSTRAINT fk_hotels_booking FOREIGN KEY (booking_type_id) REFERENCES booking_types (id)
);

CREATE INDEX idx_hotels_name_trgm
    ON hotels USING gin (name gin_trgm_ops);
CREATE INDEX idx_hotels_distance ON hotels (distance_to_center_meters);
CREATE INDEX idx_hotels_stars ON hotels (stars);
CREATE INDEX idx_hotels_city ON hotels (city_id);
CREATE INDEX idx_hotels_payment ON hotels (payment_type_id);
CREATE INDEX idx_hotels_booking ON hotels (booking_type_id);
