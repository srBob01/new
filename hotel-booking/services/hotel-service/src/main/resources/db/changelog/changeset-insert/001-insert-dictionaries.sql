--changeset arsentiev:insert-manual

-- =============================================================================
-- ChangeSet: arsentiev:insert-amenities
-- Description: Insert room amenities
-- =============================================================================
--changeset arsentiev:insert-amenities
INSERT INTO amenities (id, name)
VALUES (1, 'Бесплатный Wi-Fi');
INSERT INTO amenities (id, name)
VALUES (2, 'Рабочий стол');
INSERT INTO amenities (id, name)
VALUES (3, 'Телевизор с плоским экраном');
INSERT INTO amenities (id, name)
VALUES (4, 'Утюг и гладильная доска');
INSERT INTO amenities (id, name)
VALUES (5, 'Кондиционер');
INSERT INTO amenities (id, name)
VALUES (6, 'Ванная комната');
INSERT INTO amenities (id, name)
VALUES (7, 'Сейф');
INSERT INTO amenities (id, name)
VALUES (8, 'Мини-бар');
INSERT INTO amenities (id, name)
VALUES (9, 'Балкон');


-- =============================================================================
-- ChangeSet: arsentiev:insert-bed-types
-- Description: Insert bed types
-- =============================================================================
--changeset arsentiev:insert-bed-types
INSERT INTO bed_types (id, name, description, width_cm)
VALUES (1, 'Односпальная (Single)', 'Стандартная односпальная кровать', 90);
INSERT INTO bed_types (id, name, description, width_cm)
VALUES (2, 'Двуспальная (Double)', 'Кровать для двоих', 140);
INSERT INTO bed_types (id, name, description, width_cm)
VALUES (3, 'Кинг (King)', 'Кровать «King-size»', 180);
INSERT INTO bed_types (id, name, description, width_cm)
VALUES (4, 'Диван-кровать двухместный', 'Раскладной диван на двух человек', 140);
INSERT INTO bed_types (id, name, description, width_cm)
VALUES (5, 'Диван-кровать одноместный', 'Раскладной диван на одного', 90);

-- =============================================================================
-- ChangeSet: arsentiev:insert-booking-types
-- Description: Insert booking types
-- =============================================================================
-- changeset arsentiev:insert-booking-types.sql
INSERT INTO booking_types (id, name, code)
VALUES (1, 'Бесплатная отмена', 'FREE_CANCELLATION'),
       (2, 'Без возможности отмены', 'NON_CANCELLABLE');

-- =============================================================================
-- ChangeSet: arsentiev:insert-payment-types
-- Description: Insert payment types
-- =============================================================================
-- changeset arsentiev:insert-payment-types.sql
INSERT INTO payment_types (id, name, timing)
VALUES (1, 'Онлайн (QR-код)', 'IMMEDIATE'),
       (2, 'Наличными при прибытии', 'ON_ARRIVAL'),
       (3, 'Картой при прибытии', 'ON_ARRIVAL');

