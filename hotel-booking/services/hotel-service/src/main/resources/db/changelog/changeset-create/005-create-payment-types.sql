-- changeset srBob01:005-create-payment-types.sql

CREATE TABLE payment_types
(
    id     BIGSERIAL PRIMARY KEY,
    name   VARCHAR(255) NOT NULL UNIQUE,
    timing VARCHAR(50)  NOT NULL

);