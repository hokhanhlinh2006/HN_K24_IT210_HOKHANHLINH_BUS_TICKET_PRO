-- =============================================
-- Bus Ticket Pro - Initial Data
-- Locations (63 provinces) & Routes (20 popular)
-- =============================================

-- Locations (Tỉnh/Thành phố)
INSERT IGNORE INTO locations (id, name) VALUES
(1, 'Hà Nội'), (2, 'TP Hồ Chí Minh'), (3, 'Đà Nẵng'), (4, 'Hải Phòng'), (5, 'Cần Thơ'),
(6, 'An Giang'), (7, 'Bà Rịa - Vũng Tàu'), (8, 'Bắc Giang'), (9, 'Bắc Kạn'), (10, 'Bạc Liêu'),
(11, 'Bắc Ninh'), (12, 'Bến Tre'), (13, 'Bình Định'), (14, 'Bình Dương'), (15, 'Bình Phước'),
(16, 'Bình Thuận'), (17, 'Cà Mau'), (18, 'Cao Bằng'), (19, 'Đắk Lắk'), (20, 'Đắk Nông'),
(21, 'Điện Biên'), (22, 'Đồng Nai'), (23, 'Đồng Tháp'), (24, 'Gia Lai'), (25, 'Hà Giang'),
(26, 'Hà Nam'), (27, 'Hà Tĩnh'), (28, 'Hải Dương'), (29, 'Hậu Giang'), (30, 'Hòa Bình'),
(31, 'Hưng Yên'), (32, 'Khánh Hòa'), (33, 'Kiên Giang'), (34, 'Kon Tum'), (35, 'Lai Châu'),
(36, 'Lâm Đồng'), (37, 'Lạng Sơn'), (38, 'Lào Cai'), (39, 'Long An'), (40, 'Nam Định'),
(41, 'Nghệ An'), (42, 'Ninh Bình'), (43, 'Ninh Thuận'), (44, 'Phú Thọ'), (45, 'Phú Yên'),
(46, 'Quảng Bình'), (47, 'Quảng Nam'), (48, 'Quảng Ngãi'), (49, 'Quảng Ninh'), (50, 'Quảng Trị'),
(51, 'Sóc Trăng'), (52, 'Sơn La'), (53, 'Tây Ninh'), (54, 'Thái Bình'), (55, 'Thái Nguyên'),
(56, 'Thanh Hóa'), (57, 'Thừa Thiên Huế'), (58, 'Tiền Giang'), (59, 'Trà Vinh'), (60, 'Tuyên Quang'),
(61, 'Vĩnh Long'), (62, 'Vĩnh Phúc'), (63, 'Yên Bái');

-- Routes (Tuyến đường phổ biến)
INSERT IGNORE INTO routes (id, departure_id, destination_id, distance_km) VALUES
(1, 1, 2, 1700),    -- Hà Nội - TP HCM
(2, 2, 1, 1700),    -- TP HCM - Hà Nội
(3, 1, 3, 764),     -- Hà Nội - Đà Nẵng
(4, 3, 1, 764),     -- Đà Nẵng - Hà Nội
(5, 1, 4, 120),     -- Hà Nội - Hải Phòng
(6, 4, 1, 120),     -- Hải Phòng - Hà Nội
(7, 2, 3, 964),     -- TP HCM - Đà Nẵng
(8, 3, 2, 964),     -- Đà Nẵng - TP HCM
(9, 2, 5, 169),     -- TP HCM - Cần Thơ
(10, 5, 2, 169),    -- Cần Thơ - TP HCM
(11, 2, 32, 432),   -- TP HCM - Khánh Hòa (Nha Trang)
(12, 32, 2, 432),   -- Khánh Hòa - TP HCM
(13, 2, 36, 308),   -- TP HCM - Lâm Đồng (Đà Lạt)
(14, 36, 2, 308),   -- Lâm Đồng - TP HCM
(15, 1, 38, 320),   -- Hà Nội - Lào Cai (Sapa)
(16, 38, 1, 320),   -- Lào Cai - Hà Nội
(17, 1, 56, 153),   -- Hà Nội - Thanh Hóa
(18, 56, 1, 153),   -- Thanh Hóa - Hà Nội
(19, 2, 7, 125),    -- TP HCM - Bà Rịa Vũng Tàu
(20, 7, 2, 125);    -- Bà Rịa Vũng Tàu - TP HCM
