-- changeset srBob01:008-create-reservation-locks.sql
CREATE TABLE reservation_locks
(
    id           BIGSERIAL PRIMARY KEY,
    user_id      UUID        NOT NULL,
    room_type_id BIGINT      NOT NULL,
    start_date   DATE        NOT NULL,
    end_date     DATE        NOT NULL,
    expires_at   TIMESTAMPTZ NOT NULL,
    CONSTRAINT uk_reservation_lock UNIQUE (user_id, room_type_id, start_date, end_date)
);

CREATE INDEX idx_reservation_locks_expires_at
    ON reservation_locks (expires_at);