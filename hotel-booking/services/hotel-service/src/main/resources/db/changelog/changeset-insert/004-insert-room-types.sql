--changeset arsentiev:insert-room-types

-- =============================================================================
-- ChangeSet: arsentiev:insert-room-types
-- Description: Insert room types
-- =============================================================================

-- Москва (10 отелей)

-- Hotel 1 (ID=1): "The Ritz-Carlton"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (1, 'Presidential Suite', 'Самый большой номер с лучшими видами', 25000.00, 120, 6),
       (1, 'Executive Suite', 'Удобная гостиная и спальня', 18000.00, 80, 4),
       (1, 'Deluxe King', 'Просторная комната с кроватью King', 13000.00, 50, 2),
       (1, 'Deluxe Twin', 'Две односпальные кровати', 13000.00, 50, 2);

-- Hotel 2 (ID=2): "Marriott Grand"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (2, 'Royal Suite', 'Люкс с отдельной гостиной', 20000.00, 100, 5),
       (2, 'Junior Suite', 'Небольшой люкс с балконом', 15000.00, 70, 3),
       (2, 'King Room', 'Комната с кроватью King', 9000.00, 40, 2);

-- Hotel 3 (ID=3): "AZIMUT Hotel"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (3, 'Family Suite', 'Просторный номер для семьи', 12000.00, 65, 4),
       (3, 'Standard Double', 'Комфортная кровать для двоих', 7000.00, 30, 2),
       (3, 'Standard Single', 'Односпальная комната', 5000.00, 20, 1);

-- Hotel 4 (ID=4): "Hilton Leningradskaya"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (4, 'Presidential Suite', 'VIP-лицевой номер', 23000.00, 110, 6),
       (4, 'Executive King', 'King bed + рабочая зона', 14000.00, 55, 2),
       (4, 'Standard Twin', 'Twin beds', 8000.00, 35, 2);

-- Hotel 5 (ID=5): "Novotel City"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (5, 'City Suite', 'Comfort + балкон', 11000.00, 60, 3),
       (5, 'Superior Double', 'Большая кровать', 8500.00, 45, 2),
       (5, 'Superior Single', 'Односпальная', 6000.00, 25, 1);

-- Hotel 6 (ID=6): "Ibis Centre"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (6, 'Comfort King', 'King bed + вид на город', 9000.00, 42, 2),
       (6, 'Comfort Twin', 'Twin beds + современный дизайн', 9000.00, 42, 2),
       (6, 'Economy Single', 'Уютная односпальная комната', 4500.00, 18, 1);

-- Hotel 7 (ID=7): "DoubleTree by Hilton"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (7, 'Executive Suite', 'Спальня + гостиная', 17000.00, 85, 4),
       (7, 'Deluxe King', 'King bed + рабочий уголок', 12000.00, 50, 2),
       (7, 'Standard Double', 'Double bed', 8000.00, 30, 2);

-- Hotel 8 (ID=8): "Crowne Plaza"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (8, 'Royal Suite', 'Шикарный люкс', 21000.00, 95, 5),
       (8, 'Business King', 'King bed + рабочая зона', 13000.00, 48, 2),
       (8, 'Business Twin', 'Twin beds + стол', 13000.00, 48, 2);

-- Hotel 9 (ID=9): "Mercure Arbat"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (9, 'Deluxe Suite', 'Люкс с гостиной зоной', 14000.00, 70, 3),
       (9, 'Superior Double', 'Double bed + вид', 9000.00, 40, 2),
       (9, 'Standard Single', 'Односпальная', 5000.00, 22, 1);

-- Hotel 10 (ID=10): "Holiday Inn Sokolniki"
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (10, 'Family Suite', 'Для семьи до 4 человек', 12500.00, 68, 4),
       (10, 'King Room', 'King bed + рабочий стол', 8500.00, 45, 2),
       (10, 'Single Room', 'Односпальная', 4800.00, 20, 1);

-- Санкт-Петербург (8 отелей)

-- Hotel 11 (ID=11): Four Seasons
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (11, 'Presidential Suite', 'Роскошный люкс с видом на Дворцовую', 30000.00, 130, 6),
       (11, 'Royal Suite', 'Шикарный люкс с гостиной зоной', 22000.00, 90, 4),
       (11, 'Deluxe King', 'Просторная комната с кроватью King', 15000.00, 55, 2),
       (11, 'Superior Double', 'Комната с большой двуспальной кроватью', 11000.00, 45, 2);

-- Hotel 12 (ID=12): Grand Hotel Europe
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (12, 'Heritage Suite', 'Люкс в историческом стиле с панорамой', 28000.00, 120, 5),
       (12, 'Executive Suite', 'Люкс с отделённой гостиной', 20000.00, 85, 3),
       (12, 'Deluxe King', 'Современный номер King-size', 14000.00, 50, 2),
       (12, 'Classic Twin', 'Две односпальные кровати', 12000.00, 48, 2);

-- Hotel 13 (ID=13): W Hotel
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (13, 'Extreme WOW Suite', 'Авторский дизайнерский люкс', 25000.00, 115, 4),
       (13, 'Marvelous Suite', 'Просторный номер с панорамными окнами', 18000.00, 75, 3),
       (13, 'Spectacular Room', 'Уникальный стильный номер', 12000.00, 50, 2),
       (13, 'Wonderful Room', 'Комфортный номер с угловым диваном', 9000.00, 30, 2);

-- Hotel 14 (ID=14): Corinthia Palace
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (14, 'Presidential Suite', 'Люкс с высокими потолками', 27000.00, 125, 5),
       (14, 'Royal Suite', 'Люкс с гостиной и рабочей зоной', 21000.00, 90, 4),
       (14, 'Deluxe Double', 'Широкая двуспальная кровать', 15000.00, 50, 2),
       (14, 'Deluxe Single', 'Односпальная комната повышенной комфортности', 10000.00, 28, 1);

-- Hotel 15 (ID=15): Park Inn Nevsky
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (15, 'Executive Suite', 'Люкс с раскладывающимся диваном', 18000.00, 70, 4),
       (15, 'Business King', 'King-size и рабочая зона', 13000.00, 48, 2),
       (15, 'Business Twin', 'Twin beds + современный дизайн', 13000.00, 48, 2),
       (15, 'Standard Single', 'Односпальная комната', 7000.00, 22, 1);

-- Hotel 16 (ID=16): Ibis Styles Ligovsky
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (16, 'Stylish Suite', 'Ярко оформленный люкс', 14000.00, 65, 3),
       (16, 'Premium Double', 'Двуспальная кровать и зона отдыха', 9000.00, 40, 2),
       (16, 'Premium Single', 'Односпальная с дизайнерским интерьером', 8000.00, 25, 1);

-- Hotel 17 (ID=17): Novotel Ligovsky
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (17, 'Family Room', 'До 4 гостей, раскладывающийся диван', 15000.00, 60, 4),
       (17, 'Superior Double', 'Кровать Double + доп. места', 10000.00, 45, 2),
       (17, 'Superior Single', 'Односпальная с дополнительным креслом', 8000.00, 30, 1);

-- Hotel 18 (ID=18): Holiday Inn Kamenny
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (18, 'Kamenny Suite', 'Угловой люкс с видом на реку', 16000.00, 80, 4),
       (18, 'Club King', 'King-size + доступ в лаундж', 12000.00, 50, 2),
       (18, 'Standard Twin', 'Twin beds + рабочий стол', 9000.00, 35, 2);

-- Новосибирск (5 отелей)

-- Hotel 19 (ID=19): Park Inn Radisson
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (19, 'Executive Suite', 'Люкс с отдельной гостиной и спальней', 14000.00, 75, 4),
       (19, 'Business King', 'King-size кровать + рабочая зона', 10000.00, 48, 2),
       (19, 'Standard Twin', 'Две односпальные кровати', 10000.00, 48, 2),
       (19, 'Standard Single', 'Уютная односпальная комната', 6000.00, 22, 1);

-- Hotel 20 (ID=20): Marins Park
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (20, 'Park Suite', 'Просторный номер c диваном-кроватью', 12000.00, 65, 3),
       (20, 'Superior Double', 'Большая двуспальная кровать', 8000.00, 40, 2),
       (20, 'Superior Single', 'Односпальная комната с креслом', 7000.00, 25, 1);

-- Hotel 21 (ID=21): Ibis Centre
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (21, 'Comfort King', 'King-size кровать + вид на город', 9000.00, 42, 2),
       (21, 'Comfort Twin', 'Twin beds + современный дизайн', 9000.00, 42, 2),
       (21, 'Economy Single', 'Бюджетная односпальная комната', 5000.00, 18, 1);

-- Hotel 22 (ID=22): Holiday Inn
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (22, 'Family Suite', 'Номер для семьи до 4 человек', 13000.00, 70, 4),
       (22, 'King Room', 'King-size кровать + рабочая зона', 9500.00, 50, 2),
       (22, 'Standard Double', 'Двуспальная кровать', 8000.00, 35, 2),
       (22, 'Standard Single', 'Односпальная комната', 5500.00, 20, 1);

-- Hotel 23 (ID=23): AZIMUT
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (23, 'Grand Suite', 'Просторный люкс с панорамным видом', 15000.00, 80, 5),
       (23, 'Junior Suite', 'Уютный люкс с дополнительным диваном', 11000.00, 60, 3),
       (23, 'Double Room', 'Двуспальная кровать + рабочий уголок', 7000.00, 35, 2),
       (23, 'Single Room', 'Односпальная комната', 5000.00, 22, 1);


-- Екатеринбург (5 отелей)

-- Hotel 24 (ID=24): Hyatt Regency
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (24, 'Presidential Suite', 'Просторный люкс с гостиной и видом на город', 27000.00, 115, 6),
       (24, 'Club Executive King', 'King-size кровать + клубный лаунж', 16000.00, 60, 2),
       (24, 'Deluxe Double', 'Уютная комната с двуспальной кроватью', 10000.00, 45, 2),
       (24, 'Standard Single', 'Односпальная комната эконом', 5500.00, 22, 1);

-- Hotel 25 (ID=25): Hilton Garden Inn
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (25, 'Garden Suite', 'Люкс с дополнительной зоной отдыха', 15000.00, 70, 4),
       (25, 'King Room', 'King-size кровать + мини-бар', 12000.00, 50, 2),
       (25, 'Double Room', 'Двуспальная кровать и рабочий стол', 8500.00, 35, 2),
       (25, 'Single Room', 'Односпальная комната эконом', 5000.00, 20, 1);

-- Hotel 26 (ID=26): Ibis Centre
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (26, 'Premium Twin', 'Twin кровати + современный дизайн', 9500.00, 42, 2),
       (26, 'Premium Single', 'Односпальная комната с рабочей зоной', 7000.00, 25, 1),
       (26, 'Economy Double', 'Двуспальная кровать без излишеств', 6000.00, 30, 2);

-- Hotel 27 (ID=27): Mercure
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (27, 'Executive Suite', 'Люкс с мягкой зоной для отдыха', 14000.00, 65, 3),
       (27, 'Superior King', 'King-size кровать + вид на город', 11000.00, 48, 2),
       (27, 'Standard Twin', 'Twin кровати + современный интерьер', 9000.00, 42, 2),
       (27, 'Standard Single', 'Уютная односпальная комната', 5500.00, 22, 1);

-- Hotel 28 (ID=28): Park Inn
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (28, 'Family Room', 'Номер для семьи до 4 человек с диваном-кроватью', 12000.00, 68, 4),
       (28, 'Business King', 'King-size кровать + рабочее место', 9000.00, 45, 2),
       (28, 'Comfort Single', 'Односпальная комната с удобствами', 6000.00, 20, 1);

-- Нижний Новгород (4 отеля)

-- Hotel 29 (ID=29): Mercure
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (29, 'Executive Suite', 'Люкс с гостиной зоной и рабочим столом', 12000.00, 70, 4),
       (29, 'Superior Double', 'Двуспальная кровать + большой шкаф', 9000.00, 45, 2),
       (29, 'Standard Single', 'Уютная односпальная комната', 6000.00, 25, 1);

-- Hotel 30 (ID=30): Park Inn
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (30, 'Business King', 'King-size кровать + рабочая зона', 13000.00, 50, 2),
       (30, 'Standard Double', 'Двуспальная кровать + вид во двор', 8000.00, 35, 2),
       (30, 'Economy Single', 'Бюджетная односпальная комната', 5000.00, 20, 1);

-- Hotel 31 (ID=31): Ibis
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (31, 'Comfort Suite', 'Просторный номер с диваном-кроватью', 14000.00, 65, 3),
       (31, 'Comfort Double', 'Двуспальная кровать + рабочий стол', 9000.00, 40, 2),
       (31, 'Comfort Single', 'Односпальная с современным дизайном', 6000.00, 22, 1);

-- Hotel 32 (ID=32): Hilton Garden
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES (32, 'Garden Suite', 'Люкс с панорамными окнами', 16000.00, 75, 4),
       (32, 'Deluxe King', 'King-size кровать + мини-бар', 10000.00, 48, 2),
       (32, 'Standard Twin', 'Twin кровати + рабочее пространство', 8500.00, 35, 2),
       (32, 'Standard Single', 'Односпальная комната эконом', 5500.00, 20, 1);

-- Казань (4 отеля)
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES
    -- Hotel 33: Kazan Palace
    (33, 'Presidential Suite', 'Люкс с видом на Кремль и просторной гостиной зоной', 22000.00, 110, 6),
    (33, 'Executive King', 'King-size кровать + рабочая зона', 14000.00, 55, 2),
    (33, 'Deluxe Double', 'Двуспальная кровать + вид во двор', 10000.00, 45, 2),
    (33, 'Standard Single', 'Односпальная комната эконом', 6000.00, 25, 1),

    -- Hotel 34: Ibis
    (34, 'Comfort Twin', 'Twin кровати + современный дизайн', 9500.00, 42, 2),
    (34, 'Comfort Single', 'Односпальная комната с рабочей зоной', 7000.00, 25, 1),

    -- Hotel 35: Mercure
    (35, 'Business Suite', 'Просторный люкс с мягкой зоной для отдыха', 16000.00, 75, 4),
    (35, 'Business King', 'King-size кровать + доступ в бизнес-центр', 11000.00, 50, 2),
    (35, 'Standard Double', 'Двуспальная кровать стационарной модели', 8000.00, 40, 2),
    (35, 'Standard Single', 'Бюджетная односпальная комната', 5500.00, 20, 1),

    -- Hotel 36: Park Inn
    (36, 'Family Room', 'Номер для семьи до 4 человек с диваном-кроватью', 12000.00, 65, 4),
    (36, 'Superior Double', 'Двуспальная кровать + дополнительное кресло', 9000.00, 45, 2),
    (36, 'Standard Single', 'Односпальная комната эконом', 6000.00, 20, 1);

-- Челябинск (3 отеля)
INSERT INTO room_types (hotel_id, name, description, price, area, max_occupancy)
VALUES
    -- Hotel 37: Hilton Garden Inn
    (37, 'Executive Suite', 'Люкс с отдельной гостиной и спальней', 15000.00, 80, 4),
    (37, 'Deluxe King', 'King-size кровать + мини-бар', 10000.00, 50, 2),
    (37, 'Standard Single', 'Односпальная комната эконом', 5500.00, 20, 1),

    -- Hotel 38: Ibis Styles
    (38, 'Stylish Double', 'Двуспальная кровать + дизайнерский интерьер', 8000.00, 35, 2),
    (38, 'Stylish Single', 'Односпальная с яркими акцентами', 6500.00, 22, 1),

    -- Hotel 39: Park Inn
    (39, 'Business Suite', 'Номер с диваном-кроватью и рабочей зоной', 11000.00, 70, 4),
    (39, 'Business King', 'King-size кровать + рабочее пространство', 9000.00, 48, 2),
    (39, 'Standard Twin', 'Twin кровати + современный дизайн', 7000.00, 42, 2);
