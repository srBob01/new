--changeset arsentiev:insert-room-type-availability
-- Description: Generate availability for next 30 days for room_type IDs 1–130

INSERT INTO room_type_availability (room_type_id, date, total_rooms, available_rooms)
SELECT rt.id,
       d.day::date, 3,
       3
FROM generate_series(current_date, current_date + interval '29 days', interval '1 day') AS d(day)
         CROSS JOIN
         (SELECT id FROM room_types WHERE id BETWEEN 1 AND 130) AS rt;
