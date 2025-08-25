-- changeset srBob01:005-create-reservations.sql
CREATE TABLE reservations
(
    id              BIGSERIAL PRIMARY KEY,
    user_id         UUID        NOT NULL,
    room_type_id    BIGINT      NOT NULL,
    booking_type_id BIGINT      NOT NULL,
    payment_type_id BIGINT      NOT NULL,
    start_date      DATE        NOT NULL,
    end_date        DATE        NOT NULL,
    count_rooms     INTEGER     NOT NULL DEFAULT 1,
    price_total     NUMERIC     NOT NULL,
    status          VARCHAR(20) NOT NULL,
    idempotency_key UUID        NOT NULL,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT uk_reservation_key UNIQUE (idempotency_key),
    CONSTRAINT fk_res_bt FOREIGN KEY (booking_type_id) REFERENCES booking_types (id),
    CONSTRAINT fk_res_pt FOREIGN KEY (payment_type_id) REFERENCES payment_types (id),
    CONSTRAINT chk_dates CHECK (start_date < end_date)
);

CREATE INDEX idx_res_user ON reservations (user_id);
CREATE INDEX idx_res_status ON reservations (status);
CREATE INDEX idx_res_dates ON reservations (start_date, end_date);
