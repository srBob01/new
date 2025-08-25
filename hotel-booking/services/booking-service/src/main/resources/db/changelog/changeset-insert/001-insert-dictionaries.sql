-- changeset arsentiev:insert-dictionaries.sql
INSERT INTO booking_types (id, name, code)
VALUES (1, 'Бесплатная отмена', 'FREE_CANCELLATION'),
       (2, 'Без возможности отмены', 'NON_CANCELLABLE');

INSERT INTO payment_types (id, name, timing)
VALUES (1, 'Онлайн (QR-код)', 'IMMEDIATE'),
       (2, 'Наличными при прибытии', 'ON_ARRIVAL'),
       (3, 'Картой при прибытии', 'ON_ARRIVAL');