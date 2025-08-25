-- changeset srBob01:002-create-bed-types
CREATE TABLE bed_types
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(255) UNIQUE NOT NULL,
    description TEXT,
    width_cm    INT                 NOT NULL
);