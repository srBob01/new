--changeset arsentiev:insert-room-type-bed

-- =============================================================================
-- ChangeSet: arsentiev:insert-room-type-beds
-- Description: Assign bed configurations to each room_type (IDs 1–31)
-- =============================================================================

-- Москва (10 отелей)

INSERT INTO room_type_beds (room_type_id, bed_type_id, quantity)
VALUES
    -- Hotel 1, room_type IDs 1–4
    (1, 3, 2),  -- Presidential Suite: 2×King
    (1, 4, 1),  --               1×Double sofa
    (2, 3, 1),  -- Executive Suite: 1×King
    (2, 4, 1),  --                 1×Double sofa
    (3, 3, 1),  -- Deluxe King:    1×King
    (4, 1, 2),  -- Deluxe Twin:    2×Single
    -- Hotel 2, room_type IDs 5–7
    (5, 3, 2),  -- Royal Suite:    2×King
    (5, 5, 1),  --                 1×Single sofa
    (6, 3, 1),  -- Junior Suite:   1×King
    (6, 4, 1),  --                 1×Double sofa
    (7, 3, 1),  -- King Room:      1×King
    -- Hotel 3, room_type IDs 8–10
    (8, 3, 1),  -- Family Suite:   1×King
    (8, 1, 2),  --                 2×Single
    (9, 1, 2),  -- Standard Double:2×Single
    (10, 1, 1), -- Standard Single:1×Single
    -- Hotel 4, room_type IDs 11–13
    (11, 3, 2), -- Presidential Suite:2×King
    (11, 4, 1), --                  1×Double sofa
    (12, 3, 1), -- Executive King:    1×King
    (12, 5, 1), --                  1×Single sofa
    (13, 1, 2), -- Standard Twin:     2×Single
    -- Hotel 5, room_type IDs 14–16
    (14, 3, 1), -- City Suite:        1×King
    (14, 4, 1), --                    1×Double sofa
    (15, 1, 2), -- Superior Double:   2×Single
    (16, 1, 1), -- Superior Single:   1×Single
    -- Hotel 6, room_type IDs 17–19
    (17, 3, 1), -- Comfort King:      1×King
    (18, 1, 2), -- Comfort Twin:      2×Single
    (19, 1, 1), -- Economy Single:    1×Single
    -- Hotel 7, room_type IDs 20–22
    (20, 3, 1), -- Executive Suite:   1×King
    (20, 4, 1), --                    1×Double sofa
    (21, 3, 1), -- Deluxe King:       1×King
    (22, 1, 2), -- Standard Double:   2×Single
    -- Hotel 8, room_type IDs 23–25
    (23, 3, 2), -- Royal Suite:       2×King
    (24, 3, 1), -- Business King:     1×King
    (25, 1, 2), -- Business Twin:     2×Single
    -- Hotel 9, room_type IDs 26–28
    (26, 3, 1), -- Deluxe Suite:      1×King
    (26, 4, 1), --                    1×Double sofa
    (27, 1, 2), -- Superior Double:   2×Single
    (28, 1, 1), -- Standard Single:   1×Single
    -- Hotel 10, room_type IDs 29–31
    (29, 3, 1), -- Family Suite:      1×King
    (29, 1, 2), --                    2×Single
    (30, 3, 1), -- King Room:         1×King
    (31, 1, 1);
-- Single Room:       1×Single


-- Санкт-Петербург (8 отелей)

INSERT INTO room_type_beds (room_type_id, bed_type_id, quantity)
VALUES
    -- Hotel 11 (IDs 32–35)
    (32, 3, 2), -- Presidential Suite (2×King)
    (32, 4, 2), --                  (2×Double sofa)
    (33, 3, 2), -- Royal Suite     (2×King)
    (33, 4, 1), --                  (1×Double sofa)
    (34, 3, 2), -- Deluxe King     (2×King)
    (35, 1, 2), -- Superior Double (2×Single)

    -- Hotel 12 (IDs 36–39)
    (36, 3, 2), -- Heritage Suite  (2×King)
    (36, 4, 1), --                  (1×Double sofa)
    (37, 3, 1), -- Executive Suite (1×King)
    (37, 4, 1), --                  (1×Double sofa)
    (38, 3, 2), -- Deluxe King     (2×King)
    (39, 1, 2), -- Classic Twin    (2×Single)

    -- Hotel 13 (IDs 40–43)
    (40, 3, 2), -- Extreme WOW Suite (2×King)
    (40, 4, 1), --                    (1×Double sofa)
    (41, 3, 1), -- Marvelous Suite   (1×King)
    (41, 1, 2), --                    (2×Single)
    (42, 3, 2), -- Spectacular Room  (2×King)
    (43, 1, 2), -- Wonderful Room    (2×Single)

    -- Hotel 14 (IDs 44–47)
    (44, 3, 2), -- Presidential Suite (2×King)
    (44, 4, 1), --                    (1×Double sofa)
    (45, 3, 2), -- Royal Suite        (2×King)
    (46, 1, 2), -- Deluxe Double      (2×Single)
    (47, 1, 1), -- Deluxe Single      (1×Single)

    -- Hotel 15 (IDs 48–51)
    (48, 3, 1), -- Executive Suite    (1×King)
    (48, 4, 1), --                    (1×Double sofa)
    (49, 3, 2), -- Business King      (2×King)
    (50, 1, 2), -- Business Twin      (2×Single)
    (51, 1, 1), -- Standard Single    (1×Single)

    -- Hotel 16 (IDs 52–54)
    (52, 3, 1), -- Stylish Suite      (1×King)
    (52, 4, 1), --                    (1×Double sofa)
    (53, 1, 2), -- Premium Double     (2×Single)
    (54, 1, 1), -- Premium Single     (1×Single)

    -- Hotel 17 (IDs 55–57)
    (55, 4, 1), -- Family Room        (1×Double sofa)
    (55, 1, 2), --                    (2×Single)
    (56, 1, 2), -- Superior Double    (2×Single)
    (57, 1, 1), -- Superior Single    (1×Single)

    -- Hotel 18 (IDs 58–60)
    (58, 3, 1), -- Kamenny Suite      (1×King)
    (58, 4, 1), --                    (1×Double sofa)
    (59, 3, 1), -- Club King          (1×King)
    (60, 1, 2);
-- Standard Twin      (2×Single)

-- Новосибирск (5 отелей)

INSERT INTO room_type_beds (room_type_id, bed_type_id, quantity)
VALUES
    -- Hotel 19 (room_type IDs 61–64)
    (61, 2, 2), -- Executive Suite      (2×Double bed)
    (62, 3, 1), -- Business King        (1×King)
    (63, 1, 2), -- Standard Twin        (2×Single bed)
    (64, 1, 1), -- Standard Single      (1×Single bed)

    -- Hotel 20 (room_type IDs 65–67)
    (65, 4, 1), -- Park Suite           (1×Double sofa)
    (65, 1, 1), --                      (1×Single bed)
    (66, 2, 1), -- Superior Double      (1×Double bed)
    (67, 1, 1), -- Superior Single      (1×Single bed)

    -- Hotel 21 (room_type IDs 68–70)
    (68, 3, 1), -- Comfort King         (1×King)
    (68, 5, 1), --                      (1×Single sofa)
    (69, 1, 2), -- Comfort Twin         (2×Single bed)
    (70, 1, 1), -- Economy Single       (1×Single bed)

    -- Hotel 22 (room_type IDs 71–74)
    (71, 4, 1), -- Family Suite         (1×Double sofa)
    (71, 2, 1), --                      (1×Double bed)
    (72, 3, 2), -- King Room            (2×King)
    (73, 2, 1), -- Standard Double      (1×Double bed)
    (74, 1, 1), -- Standard Single      (1×Single bed)

    -- Hotel 23 (room_type IDs 75–78)
    (75, 2, 2), -- Grand Suite          (2×Double bed)
    (75, 1, 1), --                      (1×Single bed)
    (76, 4, 1), -- Junior Suite         (1×Double sofa)
    (76, 1, 1), --                      (1×Single bed)
    (77, 2, 1), -- Double Room          (1×Double bed)
    (78, 1, 1);
-- Single Room          (1×Single bed)

-- Екатеринбург (5 отелей)

INSERT INTO room_type_beds (room_type_id, bed_type_id, quantity)
VALUES
    -- Hotel 24 (room_type IDs 79–82)
    (79, 3, 3), -- Presidential Suite (3×King)
    (80, 3, 1), -- Club Executive King (1×King)
    (80, 5, 1), --                       (1×Single sofa)
    (81, 2, 1), -- Deluxe Double (1×Double)
    (82, 1, 1), -- Standard Single (1×Single)

    -- Hotel 25 (room_type IDs 83–86)
    (83, 3, 2), -- Garden Suite (2×King)
    (84, 3, 1), -- King Room (1×King)
    (85, 2, 1), -- Double Room (1×Double)
    (86, 1, 1), -- Single Room (1×Single)

    -- Hotel 26 (room_type IDs 87–89)
    (87, 1, 2), -- Premium Twin (2×Single)
    (88, 1, 1), -- Premium Single (1×Single)
    (89, 2, 1), -- Economy Double (1×Double)

    -- Hotel 27 (room_type IDs 90–93)
    (90, 3, 1), -- Executive Suite (1×King)
    (90, 5, 1), --                 (1×Single sofa)
    (91, 3, 1), -- Superior King (1×King)
    (92, 1, 2), -- Standard Twin (2×Single)
    (93, 1, 1), -- Standard Single (1×Single)

    -- Hotel 28 (room_type IDs 94–96)
    (94, 4, 1), -- Family Room (1×Double sofa)
    (94, 2, 1), --             (1×Double)
    (95, 3, 1), -- Business King (1×King)
    (96, 1, 1);
-- Comfort Single (1×Single)

-- Нижний Новгород (4 отеля)


INSERT INTO room_type_beds (room_type_id, bed_type_id, quantity)
VALUES
    -- Hotel 29 (ID=29) room_type IDs 97–99
    (97, 2, 2),  -- Executive Suite      (2×Double bed)
    (98, 2, 1),  -- Superior Double      (1×Double bed)
    (99, 1, 1),  -- Standard Single      (1×Single bed)

    -- Hotel 30 (ID=30) room_type IDs 100–102
    (100, 3, 1), -- Business King        (1×King)
    (101, 2, 1), -- Standard Double      (1×Double bed)
    (102, 1, 1), -- Economy Single       (1×Single bed)

    -- Hotel 31 (ID=31) room_type IDs 103–105
    (103, 4, 1), -- Comfort Suite        (1×Double sofa)
    (103, 1, 1), --                      (1×Single bed)
    (104, 1, 2), -- Comfort Double       (2×Single bed)
    (105, 1, 1), -- Comfort Single       (1×Single bed)

    -- Hotel 32 (ID=32) room_type IDs 106–109
    (106, 2, 2), -- Garden Suite         (2×Double bed)
    (107, 3, 1), -- Deluxe King          (1×King)
    (108, 1, 2), -- Standard Twin        (2×Single bed)
    (109, 1, 1);
-- Standard Single      (1×Single bed)

-- Казань (4 отеля)

INSERT INTO room_type_beds (room_type_id, bed_type_id, quantity)
VALUES
    -- Hotel 33 (room_type IDs 106–109)
    (110, 2, 3), -- Presidential Suite      (3×Double bed → capacity 6)
    (111, 3, 2), -- Executive King          (2×King → capacity 2)
    (112, 2, 1), -- Deluxe Double           (1×Double bed → capacity 2)
    (113, 1, 1), -- Standard Single         (1×Single bed → capacity 1)

    -- Hotel 34 (room_type IDs 110–111)
    (114, 1, 2), -- Comfort Twin            (2×Single bed → capacity 2)
    (115, 1, 1), -- Comfort Single          (1×Single bed → capacity 1)

    -- Hotel 35 (room_type IDs 112–115)
    (116, 2, 2), -- Business Suite          (2×Double bed → capacity 4)
    (117, 3, 2), -- Business King           (2×King → capacity 2)
    (118, 2, 1), -- Standard Double         (1×Double bed → capacity 2)
    (119, 1, 1), -- Standard Single         (1×Single bed → capacity 1)

    -- Hotel 36 (room_type IDs 116–118)
    (120, 4, 2), -- Family Room             (2×Double sofa → capacity 4)
    (121, 2, 1), -- Superior Double         (1×Double bed → capacity 2)
    (122, 1, 1);
-- Standard Single         (1×Single bed → capacity 1)

-- Челябинск (3 отеля)

INSERT INTO room_type_beds (room_type_id, bed_type_id, quantity)
VALUES
    -- Hotel 37 (room_type IDs 119–121)
    (123, 4, 1), -- Executive Suite      (1×Double sofa)
    (123, 2, 1), --                      (1×Double bed)   → capacity 4
    (124, 3, 2), -- Deluxe King          (2×King)          → capacity 2
    (125, 1, 1), -- Standard Single      (1×Single bed)    → capacity 1

    -- Hotel 38 (room_type IDs 122–123)
    (126, 2, 1), -- Stylish Double       (1×Double bed)    → capacity 2
    (127, 1, 1), -- Stylish Single       (1×Single bed)    → capacity 1

    -- Hotel 39 (room_type IDs 124–126)
    (128, 4, 1), -- Business Suite       (1×Double sofa)   → capacity 4
    (128, 2, 1), --                      (1×Double bed)
    (129, 3, 1), -- Business King        (1×King)          → capacity 2
    (130, 1, 2); -- Standard Twin        (2×Single bed)    → capacity 2
