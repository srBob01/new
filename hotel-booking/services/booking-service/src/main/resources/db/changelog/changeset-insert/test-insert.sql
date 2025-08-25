-- 1) INSERT (A): бронь, заканчивается 2025-06-01
INSERT INTO reservations (user_id, room_type_id, booking_type_id, payment_type_id,
                          start_date, end_date, count_rooms, price_total, status, idempotency_key)
VALUES ( gen_random_uuid() -- user_id
       , 1 -- room_type_id = 1
       , 1 -- booking_type_id
       , 1 -- payment_type_id
       , '2025-05-28'
       , '2025-06-01' -- end_date = день теста ⇒ выселить
       , 1
       , 100.00
       , 'CONFIRMED'
       , gen_random_uuid());

-- 2) INSERT (B): бронь, продолжающаяся (start 2025-05-29, end 2025-06-05)
INSERT INTO reservations (user_id, room_type_id, booking_type_id, payment_type_id,
                          start_date, end_date, count_rooms, price_total, status, idempotency_key)
VALUES ( gen_random_uuid()
       , 1 -- тот же room_type_id = 1
       , 1
       , 1
       , '2025-05-29'
       , '2025-06-05'
       , 1
       , 120.00
       , 'CONFIRMED'
       , gen_random_uuid());

-- 3) INSERT (C): новая бронь, самому start_date = 2025-06-01, count_rooms = 2
INSERT INTO reservations (user_id, room_type_id, booking_type_id, payment_type_id,
                          start_date, end_date, count_rooms, price_total, status, idempotency_key)
VALUES ( gen_random_uuid()
       , 1
       , 1
       , 1
       , '2025-06-01' -- «сегодня»
       , '2025-06-04'
       , 2
       , 200.00
       , 'CONFIRMED'
       , gen_random_uuid());

-- (Пусть PostgreSQL сам сгенерирует id для этих INSERT'ов:
--  предположим, получилось id = 100, 101, 102 соответственно.)

-- 4) Вручную создаём «существующие» room_assignments для A (100) и B (101):
INSERT INTO room_assignments (room_type_id, room_number, reservation_id, index_in_reservation)
VALUES (1, '1', 1, 1),
       (1, '2', 2, 1);
