SET FOREIGN_KEY_CHECKS = 0;
SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

CREATE DATABASE IF NOT EXISTS autoshowroom CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE autoshowroom;

DROP TABLE IF EXISTS categories;
CREATE TABLE categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(100) NOT NULL UNIQUE,
    icon VARCHAR(100) DEFAULT 'fa-solid fa-car'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO categories (id, name, slug, icon) VALUES
(1, 'Sedan Hạng Sang', 'sedan', 'fa-solid fa-car-side'),
(2, 'SUV / Crossover', 'suv', 'fa-solid fa-truck-monster'),
(3, 'Siêu Xe Thể Thao', 'sport', 'fa-solid fa-gauge-high'),
(4, 'Xe Điện Flagship EV', 'electric', 'fa-solid fa-bolt'),
(5, 'Siêu Sang Quý Tộc', 'luxury', 'fa-solid fa-crown');

DROP TABLE IF EXISTS cars;
CREATE TABLE cars (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    brand VARCHAR(100) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price BIGINT NOT NULL,
    original_price BIGINT DEFAULT 0,
    engine VARCHAR(255),
    power VARCHAR(255),
    acceleration VARCHAR(100),
    transmission VARCHAR(150),
    top_speed VARCHAR(100),
    range_or_fuel VARCHAR(150),
    image_url TEXT,
    badge VARCHAR(100),
    description TEXT,
    is_featured BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO cars (id, name, brand, category, price, original_price, engine, power, acceleration, transmission, top_speed, range_or_fuel, image_url, badge, description, is_featured) VALUES
(1, 'Mercedes-AMG GT 63 S E-Performance', 'Mercedes-Benz', 'sport', 12500000000, 13200000000, '4.0L V8 Biturbo + Motor điện Hybrid', '843 mã lực / 1.470 Nm', '2.9 giây (0-100 km/h)', 'AMG SPEEDSHIFT MCT 9G', '316 km/h', 'Xăng lai Điện (PHEV)', 'assets/images/car-1.jpg', 'Siêu phẩm AMG', 'Chiếc 4 cửa mạnh mẽ nhất lịch sử AMG, kết hợp khối động cơ V8 Biturbo danh tiếng cùng công nghệ truyền động điện tử F1 độc quyền.', TRUE),
(2, 'BMW M8 Competition Gran Coupe', 'BMW', 'sport', 10990000000, 11500000000, '4.4L V8 M TwinPower Turbo', '625 mã lực / 750 Nm', '3.2 giây (0-100 km/h)', '8 Cấp M Steptronic với Drivelogic', '305 km/h', 'Dung tích bình xăng 68L', 'assets/images/car-2.jpg', 'Bán chạy', 'Tuyệt tác Gran Coupe hòa quyện giữa vẻ đẹp khí động học đỉnh cao và sức mạnh trường đua của phân nhánh M Motorsport danh tiếng.', TRUE),
(3, 'Porsche 911 GT3 RS (Thế hệ 992)', 'Porsche', 'sport', 19800000000, 20500000000, '4.0L Hút khí tự nhiên 6 xi-lanh đối đỉnh', '525 mã lực / 465 Nm', '3.2 giây (0-100 km/h)', 'PDK 7 Cấp siêu tốc', '296 km/h', 'Xăng tiêu chuẩn đường đua', 'assets/images/car-3.jpg', 'Vua đường đua', 'Quái thú đường đua hợp pháp lăn bánh trên phố. Hệ thống cánh gió khí động học chủ động DRS lấy cảm hứng trực tiếp từ xe đua công thức 1.', FALSE),
(4, 'Ferrari Roma Spider', 'Ferrari', 'sport', 18500000000, 19200000000, '3.9L V8 Twin-Turbo F154', '620 mã lực / 760 Nm', '3.4 giây (0-100 km/h)', 'Hộp số ly hợp kép DCT 8 cấp', '318 km/h', 'Xăng cao cấp RON 98', 'assets/images/car-4.jpg', 'Siêu Phẩm Ý', 'Mui trần sang trọng mang phong cách La Mã cổ điển pha lẫn hiện đại. Hệ thống mái vải điện tử đóng mở trong 13.5 giây, trải nghiệm cabin đẳng cấp Ferrari.', TRUE),
(5, 'Aston Martin DBS Superleggera', 'Aston Martin', 'sport', 25000000000, 26500000000, '5.2L V12 Twin-Turbo BiTurbo', '715 mã lực / 900 Nm', '3.4 giây (0-100 km/h)', 'ZF 8 Cấp tự động thể thao', '340 km/h', 'Xăng cao cấp RON 98', 'assets/images/car-5.jpg', 'Chiến Mã Điệp Viên 007', 'Chiến binh Super GT uy lực nhất gia đình Aston Martin. Khung vỏ hợp kim nhôm siêu nhẹ Superleggera kết hợp bộ khuếch tán kép lấy cảm hứng từ xe đua F1.', TRUE),
(6, 'Chevrolet Corvette Z06 3LZ', 'Chevrolet', 'sport', 7500000000, 7900000000, '5.5L V8 LT6 Flat-Plane Crank Hút khí tự nhiên', '670 mã lực / 624 Nm', '2.6 giây (0-100 km/h)', 'Tremec 8 Cấp ly hợp kép DCT', '314 km/h', 'Xăng RON 95/98', 'assets/images/car-6.jpg', 'Siêu Xe Động Cơ Giữa', 'Siêu phẩm động cơ đặt giữa cơ bắp Mỹ với khối động cơ V8 Flat-Plane Crank mạnh mẽ nhất thế giới, vòng tua máy chạm ngưỡng 8.600 vòng/phút xé gió gầm rú.', FALSE),
(7, 'Rolls-Royce Ghost Extended', 'Rolls-Royce', 'sedan', 35000000000, 36500000000, '6.75L V12 Twin-Turbo Black Badge', '571 mã lực / 850 Nm', '4.5 giây (0-100 km/h)', 'ZF 8-Speed tự động cực êm', '250 km/h', 'Xăng không chì chuẩn Anh', 'assets/images/car-7.jpg', 'Đỉnh Hào Môn', 'Trải nghiệm đẳng cấp vô song dành cho những ai vượt lên trên mọi thứ xa xỉ. Trần xe chứa 1.344 ngôi sao lấy cảm hứng từ bầu trời đêm Spire Mountain.', FALSE),
(8, 'Mercedes-Benz EQS 580 4MATIC', 'Mercedes-Benz', 'sedan', 6200000000, 6500000000, 'Động cơ Điện Kép 4MATIC', '516 mã lực / 855 Nm', '4.3 giây (0-100 km/h)', 'Tự động 1 cấp trực tiếp', '210 km/h', 'Pin 108.4 kWh (670 km/lần sạc)', 'assets/images/car-8.jpg', 'Xe Điện Hạng Sang', 'Mẫu sedan điện flagship mở ra kỷ nguyên tương lai. Màn hình MBUX Hyperscreen liền khối 56 inch uốn cong trải dài cả khoang lái.', FALSE),
(9, 'Maserati Quattroporte Trofeo', 'Maserati', 'sedan', 12800000000, 13500000000, '3.8L V8 Twin-Turbo Ferrari', '580 mã lực / 730 Nm', '4.5 giây (0-100 km/h)', 'ZF 8 cấp tự động', '326 km/h', 'Dung tích bình 80L', 'assets/images/car-9.jpg', 'Siêu Sedan Ý', 'Sedan thể thao đỉnh cao của cây đinh ba nước Ý trang bị trái tim V8 do Ferrari chế tác thủ công. Âm thanh ống xả thể thao đầy cảm xúc mê hoặc.', FALSE),
(10, 'Volvo S90 Recharge Ultimate Plug-in', 'Volvo', 'sedan', 2750000000, 2900000000, '2.0L Turbo + Supercharger + Motor điện T8', '455 mã lực / 709 Nm', '4.8 giây (0-100 km/h)', 'Geartronic 8 Cấp tự động', '180 km/h (Giới hạn an toàn)', 'Xăng lai Điện PHEV (90 km điện)', 'assets/images/car-10.jpg', 'An Toàn Nhất Thế Giới', 'Sedan Bắc Âu lịch lãm với cần số pha lê Orrefors chế tác thủ công từ Thụy Điển, dàn âm thanh Bowers & Wilkins 19 loa tái hiện âm hưởng nhà hát Göteborg.', FALSE),
(11, 'Lexus LX 600 VIP (Bản 4 Chỗ Độc Bản)', 'Lexus', 'suv', 9990000000, 10500000000, '3.5L V6 Twin-Turbo Dual VVT-i', '409 mã lực / 650 Nm', '6.9 giây (0-100 km/h)', '10 Cấp Direct Shift', '210 km/h', 'Dung tích bình 110L', 'assets/images/car-11.jpg', 'VIP Chuyên Cơ', 'Chuyên cơ mặt đất đến từ đất nước mặt trời mọc. Độ tin cậy bền bỉ vượt thời gian, cách âm đỉnh cao và khả năng off-road đa địa hình huyền thoại.', FALSE),
(12, 'Lamborghini Urus Performante', 'Lamborghini', 'suv', 16800000000, 17400000000, '4.0L V8 Twin-Turbocharged', '666 mã lực / 850 Nm', '3.3 giây (0-100 km/h)', 'ZF 8 cấp tự động thể thao', '306 km/h', 'Xăng tiêu chuẩn đường đua', 'assets/images/car-12.jpg', 'SUV Siêu Xe', 'SUV nhanh nhất thế giới tại thời điểm ra mắt. Khung gầm carbon-fibre siêu nhẹ, hệ thống Lamborghini Dynamic Steering và chế độ lái RALLY trượt bánh phấn khích.', TRUE),
(13, 'Porsche Cayenne Turbo GT', 'Porsche', 'suv', 12200000000, 12900000000, '4.0L V8 Biturbo', '659 mã lực / 850 Nm', '3.3 giây (0-100 km/h)', 'Tiptronic S 8 cấp', '305 km/h', 'Dung tích bình 90L', 'assets/images/car-13.jpg', 'SUV Đường Đua', 'Chiếc SUV giữ kỷ lục tốc độ hoàn thành vòng đua Nürburgring danh tiếng. Ống xả kép Titanium đặt giữa thân xe và trần xe bằng sợi carbon siêu nhẹ.', FALSE),
(14, 'BMW X7 M60i xDrive', 'BMW', 'suv', 7800000000, 8200000000, '4.4L V8 M TwinPower Turbo', '530 mã lực / 750 Nm', '4.7 giây (0-100 km/h)', 'Sport Steptronic 8 cấp', '250 km/h', 'Dung tích bình 83L', 'assets/images/car-14.jpg', 'SUV Flagship', 'SUV 7 chỗ cỡ lớn đầu bảng gia đình BMW X-Series. Cụm đèn pha pha lê Iconic Glow phát sáng rực rỡ và hệ thống treo khí nén 2 cầu thích ứng đỉnh cao.', FALSE),
(15, 'Mercedes-AMG G 63 V8 Biturbo', 'Mercedes-Benz', 'suv', 11750000000, 12400000000, '4.0L V8 Biturbo Handcrafted', '585 mã lực / 850 Nm', '4.5 giây (0-100 km/h)', 'AMG SPEEDSHIFT TCT 9G', '240 km/h', 'Xăng cao cấp RON 98 (Bình 100L)', 'assets/images/car-15.jpg', 'Ông Vua Địa Hình', 'Biểu tượng SUV địa hình bất tử của nước Đức. Ba khóa vi sai độc lập cơ học, ống xả kép hai bên hông xe tạo âm thanh gầm rú đặc trưng không thể nhầm lẫn.', TRUE),
(16, 'Aston Martin DBX707 V8', 'Aston Martin', 'suv', 21800000000, 22900000000, '4.0L V8 Twin-Turbo AMG tinh chỉnh', '707 mã lực / 900 Nm', '3.3 giây (0-100 km/h)', '9 Cấp ly hợp ướt Wet-Clutch', '310 km/h', 'Xăng cao cấp (Bình 85L)', 'assets/images/car-16.jpg', 'SUV Mạnh Mẽ 707HP', 'Mãnh thú SUV xa xỉ đến từ xứ sở sương mù. Sức mạnh 707 mã lực biến chiếc SUV đồ sộ bứt tốc ngang ngửa những siêu xe đường đua thực thụ.', FALSE),
(17, 'Bentley Bentayga EWB Azure V8', 'Bentley', 'suv', 21000000000, 22200000000, '4.0L V8 Twin-Turbocharged', '550 mã lực / 770 Nm', '4.6 giây (0-100 km/h)', 'ZF 8 Cấp tự động', '290 km/h', 'Xăng không chì cao cấp', 'assets/images/car-17.jpg', 'Ghế Hàng Không Airline Seat', 'Phiên bản trục cơ sở kéo dài EWB mang đến khoang sau rộng rãi như chuyên cơ riêng. Ghế Bentley Airline Seat có 22 hướng chỉnh và cảm biến tự động sưởi thông minh.', FALSE),
(18, 'Land Rover Defender 110 V8 Carpathian', 'Land Rover', 'suv', 10500000000, 11200000000, '5.0L V8 Supercharged siêu nạp', '525 mã lực / 625 Nm', '5.2 giây (0-100 km/h)', 'Tự động 8 cấp điện tử', '240 km/h', 'Dung tích bình 90L', 'assets/images/car-18.jpg', 'Chiến Binh Off-Road V8', 'Chiến binh thám hiểm bất khuất mang khối động cơ Supercharged V8 5.0L siêu nạp gầm vang. Lớp sơn mờ satin Carpathian Grey phủ màng bảo vệ chống trầy xước.', FALSE),
(19, 'Audi RS Q8 Performance Quattro', 'Audi', 'suv', 9800000000, 10400000000, '4.0L V8 Twin-Turbo MHEV 48V', '600 mã lực / 800 Nm', '3.8 giây (0-100 km/h)', '8 Cấp Tiptronic thể thao', '305 km/h', 'Xăng lai Điện Mild-Hybrid', 'assets/images/car-19.jpg', 'SUV Coupe Hiệu Năng Cao', 'SUV Coupe mang gen thể thao đường đua Audi Sport. Vi sai thể thao Quattro Sport Differential cùng hệ thống thanh cân bằng chủ động triệt tiêu hoàn toàn góc nghiêng thân xe.', FALSE),
(20, 'Cadillac Escalade-V Series 6.2L Supercharged', 'Cadillac', 'suv', 12000000000, 12800000000, '6.2L V8 Siêu nạp Handcrafted', '682 mã lực / 885 Nm', '4.4 giây (0-100 km/h)', '10 Cấp tự động điều khiển điện tử', '200 km/h', 'Xăng cao cấp (Bình 107L)', 'assets/images/car-20.jpg', 'Khủng Long Mỹ 682HP', 'Chiếc SUV full-size uy quyền bậc nhất nước Mỹ mang logo V-Series danh giá. Màn hình cong OLED 38 inch siêu sắc nét và dàn âm thanh AKG Studio Reference 36 loa.', TRUE),
(21, 'Porsche Taycan Turbo S Cross Turismo', 'Porsche', 'electric', 8500000000, 8900000000, 'Động cơ Điện kép Permanent Magnet', '761 mã lực (Launch Control)', '2.8 giây (0-100 km/h)', 'Hộp số 2 cấp độc quyền Porsche', '260 km/h', 'Pin 93.4 kWh (512 km/lần sạc)', 'assets/images/car-21.jpg', 'Xe Điện Flagship', 'Đỉnh cao thuần điện phong cách thể thao Đức. Trải nghiệm cảm giác dính ghế tức thì cùng hệ thống treo khí nén chủ động 3 buồng PASM.', TRUE),
(22, 'Audi RS e-tron GT Quattro', 'Audi', 'electric', 7200000000, 7500000000, 'Hệ dẫn động 4 bánh toàn thời gian Quattro Điện', '637 mã lực / 830 Nm', '3.3 giây (0-100 km/h)', 'Tự động 2 cấp', '250 km/h', 'Phạm vi di chuyển 472 km', 'assets/images/car-22.jpg', 'Ưu đãi 100% trước bạ', 'Ngôn ngữ thiết kế vị lai cuốn hút từng ánh nhìn. Công nghệ sạc nhanh 800V giúp nạp từ 5% lên 80% chỉ trong vòng 22.5 phút.', TRUE),
(23, 'Lucid Air Sapphire Edition', 'Lucid', 'electric', 6200000000, 6600000000, '3 Motor điện siêu công suất Sapphire', '1234 mã lực / 1940 Nm', '1.89 giây (0-100 km/h)', '1 Cấp đơn mô-men xoắn xoay chiều', '330 km/h', 'Kiến trúc 900V+ (687 km/lần sạc)', 'assets/images/car-23.jpg', '1.234 Mã Lực', 'Siêu sedan điện sang trọng của Mỹ sở hữu sức mạnh 1.234 mã lực. Tốc độ sạc nhanh nhất thế giới nạp 400km chỉ trong 15 phút sạc siêu tốc.', FALSE),
(24, 'Mercedes-AMG EQE 53 4MATIC+ Dynamic', 'Mercedes-Benz', 'electric', 4800000000, 5100000000, 'Dual Motor AMG Performance điện 400V', '687 mã lực / 1000 Nm', '3.5 giây (0-100 km/h)', 'Tự động 1 cấp AMG', '240 km/h', 'Pin 90.6 kWh (518 km/lần sạc)', 'assets/images/car-24.jpg', 'AMG Performance EV', 'Sedan thể thao điện hiệu năng cao AMG với gói RACE START tăng lực tức thời, hệ thống âm thanh AMG SOUND EXPERIENCE truyền cảm xúc phấn khích.', FALSE),
(25, 'Range Rover SV LWB P530', 'Land Rover', 'luxury', 14800000000, 15200000000, '4.4L V8 Twin-Turbocharged', '530 mã lực / 750 Nm', '4.6 giây (0-100 km/h)', 'Tự động 8 cấp ZF', '261 km/h', 'Dung tích bình 90L', 'assets/images/car-25.jpg', 'Đỉnh cao SUV', 'Vua của thế giới SUV quý tộc Anh Quốc. Chiều dài cơ sở siêu lớn, nội thất ốp gốm men thủ công và tủ lạnh mini đựng rượu sâm panh.', FALSE),
(26, 'Mercedes-AMG GLE 63 S 4MATIC+', 'Mercedes-Benz', 'luxury', 8900000000, 9300000000, '4.0L V8 Biturbo Mild-Hybrid', '612 mã lực / 850 Nm', '3.8 giây (0-100 km/h)', 'AMG SPEEDSHIFT TCT 9G', '280 km/h', 'Dung tích bình 85L', 'assets/images/car-26.jpg', 'SUV AMG', 'Sự kết hợp hoàn hảo giữa không gian xa hoa và sức mạnh của khối động cơ V8 Biturbo danh tiếng.', FALSE),
(27, 'Rolls-Royce Phantom VIII Series II', 'Rolls-Royce', 'luxury', 48000000000, 51000000000, '6.75L V12 Twin-Turbocharged', '563 mã lực / 900 Nm', '5.3 giây (0-100 km/h)', 'ZF 8 cấp hỗ trợ vệ tinh SAT', '250 km/h', 'Xăng không chì thượng hạng', 'assets/images/car-27.jpg', 'Đỉnh Cao Nhân Loại', 'Chiếc xe xa xỉ bậc nhất hành tinh. Không gian tĩnh lặng như phòng thu với 130kg vật liệu cách âm, thảm len cừu dày và phòng triển lãm The Gallery trên táp-lô.', TRUE),
(28, 'Rolls-Royce Cullinan Black Badge', 'Rolls-Royce', 'luxury', 38000000000, 40500000000, '6.75L V12 Twin-Turbo nâng cấp', '600 mã lực / 900 Nm', '4.9 giây (0-100 km/h)', 'ZF 8 cấp tự động', '250 km/h', 'Dung tích bình 100L', 'assets/images/car-28.jpg', 'Kim Cương Đen', 'SUV siêu sang quyền lực nhất thế giới mang phong cách bóng đêm Black Badge. Ghế ngắm cảnh Viewing Suite mở điện phía đuôi xe thưởng thức hoàng hôn.', TRUE),
(29, 'Mercedes-Maybach GLS 600 4MATIC', 'Mercedes-Benz', 'luxury', 12500000000, 13200000000, '4.0L V8 Biturbo Mild-Hybrid EQ Boost', '558 mã lực / 730 Nm', '4.9 giây (0-100 km/h)', '9G-TRONIC 9 Cấp tự động', '250 km/h', 'Xăng RON 98', 'assets/images/car-29.jpg', 'Chuyên Cơ Gầm Cao', 'SUV siêu sang mang phong cách du thuyền thượng lưu. Bệ bước chân tự động thò thụt mạ chrome phát sáng và chế độ nhún nhảy thoát lầy Free Driving Mode.', FALSE),
(30, 'Bentley Mulsanne Speed Final Series', 'Bentley', 'luxury', 30000000000, 32000000000, '6.75L V8 Twin-Turbo huyền thoại L-Series', '537 mã lực / 1100 Nm', '4.9 giây (0-100 km/h)', 'ZF 8 cấp thể thao', '305 km/h', 'Dung tích bình 96L', 'assets/images/car-30.jpg', 'Tuyệt Tác Thủ Công Crewe', 'Mẫu sedan siêu sang thủ công thuần chất Anh Quốc cuối cùng trang bị động cơ V8 6.75L huyền thoại. Mất hơn 400 giờ chế tác bằng tay tại Crewe.', FALSE),
(31, 'Hongqi L5 V12 Limousine Chủ Tịch', 'Hongqi', 'luxury', 15000000000, 16500000000, '6.0L V12 Hút khí tự nhiên nhôm nguyên khối', '408 mã lực / 550 Nm', '6.2 giây (0-100 km/h)', 'Tự động 6 cấp thủy lực', '220 km/h', 'Dung tích bình 105L', 'assets/images/car-31.jpg', 'Quốc Bảo Hoàng Gia', 'Mẫu xe đại diện nguyên thủ quốc gia. Tay nắm cửa mạ vàng khảm ngọc bích Điêu Thuyền quý hiếm, nội thất ốp gỗ gõ truyền thống và huy hiệu cờ đỏ biểu tượng.', TRUE),
(32, 'Bentley Flying Spur W12 Mulliner', 'Bentley', 'luxury', 24500000000, 26000000000, '6.0L W12 TSI Twin-Turbocharged', '635 mã lực / 900 Nm', '3.8 giây (0-100 km/h)', 'DCT 8 Cấp ly hợp kép', '333 km/h', 'Xăng cao cấp RON 98', 'assets/images/car-32.jpg', 'Kiệt Tác Mulliner', 'Đỉnh cao sedan siêu sang nước Anh kết hợp hiệu năng siêu xe. Gỗ ốp 3D Diamond Knurling chạm khắc đa chiều và biểu tượng Flying B phát sáng thụt thò điện tử.', TRUE);

DROP TABLE IF EXISTS car_images;
CREATE TABLE car_images (
    id INT AUTO_INCREMENT PRIMARY KEY,
    car_id INT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    sort_order INT DEFAULT 1,
    CONSTRAINT fk_car_images_car FOREIGN KEY (car_id) REFERENCES cars(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO car_images (car_id, image_url, sort_order) VALUES
(1, 'assets/images/car-1-2.jpg', 1), (1, 'assets/images/car-1-3.jpg', 2), (1, 'assets/images/car-1-4.jpg', 3),
(2, 'assets/images/car-2-2.jpg', 1), (2, 'assets/images/car-2-3.jpg', 2), (2, 'assets/images/car-2-4.jpg', 3),
(3, 'assets/images/car-3-2.jpg', 1), (3, 'assets/images/car-3-3.jpg', 2), (3, 'assets/images/car-3-4.jpg', 3),
(4, 'assets/images/car-4-2.jpg', 1), (4, 'assets/images/car-4-3.jpg', 2), (4, 'assets/images/car-4-4.jpg', 3),
(5, 'assets/images/car-5-2.jpg', 1), (5, 'assets/images/car-5-3.jpg', 2), (5, 'assets/images/car-5-4.jpg', 3),
(6, 'assets/images/car-6-2.jpg', 1), (6, 'assets/images/car-6-3.jpg', 2), (6, 'assets/images/car-6-4.jpg', 3),
(7, 'assets/images/car-7-2.jpg', 1), (7, 'assets/images/car-7-3.jpg', 2), (7, 'assets/images/car-7-4.jpg', 3),
(8, 'assets/images/car-8-2.jpg', 1), (8, 'assets/images/car-8-3.jpg', 2), (8, 'assets/images/car-8-4.jpg', 3),
(9, 'assets/images/car-9-2.jpg', 1), (9, 'assets/images/car-9-3.jpg', 2), (9, 'assets/images/car-9-4.jpg', 3),
(10, 'assets/images/car-10-2.jpg', 1), (10, 'assets/images/car-10-3.jpg', 2), (10, 'assets/images/car-10-4.jpg', 3),
(11, 'assets/images/car-11-2.jpg', 1), (11, 'assets/images/car-11-3.jpg', 2), (11, 'assets/images/car-11-4.jpg', 3),
(12, 'assets/images/car-12-2.jpg', 1), (12, 'assets/images/car-12-3.jpg', 2), (12, 'assets/images/car-12-4.jpg', 3),
(13, 'assets/images/car-13-2.jpg', 1), (13, 'assets/images/car-13-3.jpg', 2), (13, 'assets/images/car-13-4.jpg', 3),
(14, 'assets/images/car-14-2.jpg', 1), (14, 'assets/images/car-14-3.jpg', 2), (14, 'assets/images/car-14-4.jpg', 3),
(15, 'assets/images/car-15-2.jpg', 1), (15, 'assets/images/car-15-3.jpg', 2), (15, 'assets/images/car-15-4.jpg', 3),
(16, 'assets/images/car-16-2.jpg', 1), (16, 'assets/images/car-16-3.jpg', 2), (16, 'assets/images/car-16-4.jpg', 3),
(17, 'assets/images/car-17-2.jpg', 1), (17, 'assets/images/car-17-3.jpg', 2), (17, 'assets/images/car-17-4.jpg', 3),
(18, 'assets/images/car-18-2.jpg', 1), (18, 'assets/images/car-18-3.jpg', 2), (18, 'assets/images/car-18-4.jpg', 3),
(19, 'assets/images/car-19-2.jpg', 1), (19, 'assets/images/car-19-3.jpg', 2), (19, 'assets/images/car-19-4.jpg', 3),
(20, 'assets/images/car-20-2.jpg', 1), (20, 'assets/images/car-20-3.jpg', 2), (20, 'assets/images/car-20-4.jpg', 3),
(21, 'assets/images/car-21-2.jpg', 1), (21, 'assets/images/car-21-3.jpg', 2), (21, 'assets/images/car-21-4.jpg', 3),
(22, 'assets/images/car-22-2.jpg', 1), (22, 'assets/images/car-22-3.jpg', 2), (22, 'assets/images/car-22-4.jpg', 3),
(23, 'assets/images/car-23-2.jpg', 1), (23, 'assets/images/car-23-3.jpg', 2), (23, 'assets/images/car-23-4.jpg', 3),
(24, 'assets/images/car-24-2.jpg', 1), (24, 'assets/images/car-24-3.jpg', 2), (24, 'assets/images/car-24-4.jpg', 3),
(25, 'assets/images/car-25-2.jpg', 1), (25, 'assets/images/car-25-3.jpg', 2), (25, 'assets/images/car-25-4.jpg', 3),
(26, 'assets/images/car-26-2.jpg', 1), (26, 'assets/images/car-26-3.jpg', 2), (26, 'assets/images/car-26-4.jpg', 3),
(27, 'assets/images/car-27-2.jpg', 1), (27, 'assets/images/car-27-3.jpg', 2), (27, 'assets/images/car-27-4.jpg', 3),
(28, 'assets/images/car-28-2.jpg', 1), (28, 'assets/images/car-28-3.jpg', 2), (28, 'assets/images/car-28-4.jpg', 3),
(29, 'assets/images/car-29-2.jpg', 1), (29, 'assets/images/car-29-3.jpg', 2), (29, 'assets/images/car-29-4.jpg', 3),
(30, 'assets/images/car-30-2.jpg', 1), (30, 'assets/images/car-30-3.jpg', 2), (30, 'assets/images/car-30-4.jpg', 3),
(31, 'assets/images/car-31-2.jpg', 1), (31, 'assets/images/car-31-3.jpg', 2), (31, 'assets/images/car-31-4.jpg', 3),
(32, 'assets/images/car-32-2.jpg', 1), (32, 'assets/images/car-32-3.jpg', 2), (32, 'assets/images/car-32-4.jpg', 3);

DROP TABLE IF EXISTS bookings;
CREATE TABLE bookings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    phone VARCHAR(50) NOT NULL,
    email VARCHAR(150),
    car_id INT,
    car_name VARCHAR(255) DEFAULT 'Tư vấn chọn xe',
    booking_date VARCHAR(50) NOT NULL,
    booking_time VARCHAR(100) NOT NULL,
    location_type VARCHAR(50) DEFAULT 'showroom',
    status VARCHAR(50) DEFAULT 'Chờ xác nhận',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (car_id) REFERENCES cars(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO bookings (full_name, phone, email, car_id, car_name, booking_date, booking_time, location_type, status, notes) VALUES
('Nguyễn Văn Tuấn', '0912345678', 'tuan.nguyen@vip.vn', 1, 'Mercedes-AMG GT 63 S E-Performance', '2026-12-08', 'Sáng (08:30 - 11:30)', 'showroom', 'Đã xác nhận', 'Khách hẹn trải nghiệm bứt tốc chế độ Race trên đại lộ Thăng Long.'),
('Lê Thị Minh Châu', '0988776655', 'chau.le@capital.com', 21, 'Porsche Taycan Turbo S Cross Turismo', '2026-12-10', 'Chiều (14:00 - 17:30)', 'home', 'Chờ xác nhận', 'Yêu cầu mang xe đến khu đô thị Sala để trải nghiệm thực tế cùng gia đình.');

DROP TABLE IF EXISTS contacts;
CREATE TABLE contacts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    phone VARCHAR(50) NOT NULL,
    email VARCHAR(150),
    subject VARCHAR(255),
    message TEXT NOT NULL,
    status VARCHAR(50) DEFAULT 'Chưa phản hồi',
    reply_message TEXT,
    replied_by VARCHAR(150),
    replied_at VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO contacts (full_name, phone, email, subject, message, status, reply_message, replied_by, replied_at) VALUES
('Lê Hoàng Long', '0912345678', 'long.le@hoanglongcorp.com', 'Tư vấn mua xe trả góp Mercedes-Maybach GLS 600', 'Tôi muốn biết hạn mức vay tối đa của ngân hàng đối với dòng xe Maybach GLS 600 và thời gian giải ngân bao lâu?', 'Đã phản hồi', 'Chào anh Long, dòng xe Mercedes-Maybach GLS 600 4MATIC hiện được ngân hàng đối tác hỗ trợ vay đến 85% trong 8 năm, thủ tục giải ngân nhanh trong 2 giờ.', 'Quản Trị Viên Showroom', '05/12/2026 10:45'),
('Vũ Đình Tuấn', '0933221100', 'tuan.vu@architect.vn', 'Hỏi thời gian bàn giao xe Porsche 911 GT3 RS', 'Mẫu xe GT3 RS thế hệ 992 hiện có sẵn giao ngay tại showroom Hà Nội không?', 'Chưa phản hồi', NULL, NULL, NULL);

DROP TABLE IF EXISTS users;
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(150) DEFAULT 'Quản Trị Viên Showroom',
    role VARCHAR(50) DEFAULT 'ADMIN',
    status VARCHAR(50) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO users (username, password, full_name, role, status) VALUES
('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Quản Trị Viên Showroom', 'ADMIN', 'ACTIVE');

SET FOREIGN_KEY_CHECKS = 1;
