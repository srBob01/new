-- changeset srBob01:001-create-booking-types.sql
CREATE TABLE booking_types
(
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL,
    code VARCHAR(50) UNIQUE  NOT NULL -- будет хранить один из enum-кодов
);
