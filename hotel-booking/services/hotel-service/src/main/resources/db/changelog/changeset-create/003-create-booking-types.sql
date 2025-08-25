-- changeset srBob01:003-create-booking-types
CREATE TABLE booking_types
(
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL,
    code VARCHAR(50) UNIQUE  NOT NULL
);