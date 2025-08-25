-- changeset srBob01:002-create-payment-types.sql
CREATE TABLE payment_types
(
    id     BIGSERIAL PRIMARY KEY,
    name   VARCHAR(255) UNIQUE NOT NULL,
    timing VARCHAR(50)         NOT NULL
);
