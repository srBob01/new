-- changeset srBob01:006-create-outbox-events.sql
CREATE TABLE outbox_events
(
    event_id       UUID PRIMARY KEY,
    aggregate_type VARCHAR(50) NOT NULL, -- e.g. 'Reservation'
    aggregate_id   BIGINT      NOT NULL, -- e.g. reservation_id
    event_type     VARCHAR(50) NOT NULL, -- e.g. 'ReservationCreated'
    payload        JSONB       NOT NULL,
    published      BOOLEAN     NOT NULL DEFAULT FALSE,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX idx_outbox_unpublished ON outbox_events (published, created_at);
CREATE INDEX idx_outbox_aggregate ON outbox_events (aggregate_type, aggregate_id);
