-- changeset srBob01:001-create-amenities
CREATE TABLE amenities
(
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL
);