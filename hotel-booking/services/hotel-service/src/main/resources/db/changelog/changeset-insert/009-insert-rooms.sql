-- changeset srBob01:003-insert-rooms.sql
INSERT INTO rooms (room_type_id, room_number)
SELECT rt_id,
       ((rt_id - 1) * 3 + seq_num) ::text AS room_number
FROM generate_series(1, 130) AS gs(rt_id)
         CROSS JOIN (VALUES (1), (2), (3)) AS s(seq_num);
