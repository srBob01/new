-- changeset srBob01:004-create-cities
CREATE EXTENSION IF NOT EXISTS pg_trgm;

CREATE TABLE cities
(
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL
);

CREATE INDEX idx_cities_name_trgm
    ON cities USING gin (name gin_trgm_ops);