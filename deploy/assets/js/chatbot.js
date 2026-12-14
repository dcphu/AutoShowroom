(function () {
    "use strict";

    let AUTOLUX_CARS = [
  {
    "id": 1,
    "name": "Mercedes-AMG GT 63 S E-Performance",
    "brand": "Mercedes-Benz",
    "category": "sport",
    "price": 12500000000,
    "originalPrice": 13200000000,
    "engine": "4.0L V8 Biturbo + Motor điện Hybrid",
    "power": "843 mã lực / 1.470 Nm",
    "acceleration": "2.9 giây (0-100 km/h)",
    "transmission": "AMG SPEEDSHIFT MCT 9G",
    "topSpeed": "316 km/h",
    "rangeOrFuel": "Xăng lai Điện (PHEV)",
    "imageUrl": "assets/images/car-1.jpg",
    "badge": "Siêu phẩm AMG",
    "description": "Chiếc 4 cửa mạnh mẽ nhất lịch sử AMG, kết hợp khối động cơ V8 Biturbo danh tiếng cùng công nghệ truyền động điện tử F1 độc quyền.",
    "isFeatured": true
  },
  {
    "id": 2,
    "name": "BMW M8 Competition Gran Coupe",
    "brand": "BMW",
    "category": "sport",
    "price": 10990000000,
    "originalPrice": 11500000000,
    "engine": "4.4L V8 M TwinPower Turbo",
    "power": "625 mã lực / 750 Nm",
    "acceleration": "3.2 giây (0-100 km/h)",
    "transmission": "8 Cấp M Steptronic với Drivelogic",
    "topSpeed": "305 km/h",
    "rangeOrFuel": "Dung tích bình xăng 68L",
    "imageUrl": "assets/images/car-2.jpg",
    "badge": "Bán chạy",
    "description": "Tuyệt tác Gran Coupe hòa quyện giữa vẻ đẹp khí động học đỉnh cao và sức mạnh trường đua của phân nhánh M Motorsport danh tiếng.",
    "isFeatured": true
  },
  {
    "id": 3,
    "name": "Porsche 911 GT3 RS (Thế hệ 992)",
    "brand": "Porsche",
    "category": "sport",
    "price": 19800000000,
    "originalPrice": 20500000000,
    "engine": "4.0L Hút khí tự nhiên 6 xi-lanh đối đỉnh",
    "power": "525 mã lực / 465 Nm",
    "acceleration": "3.2 giây (0-100 km/h)",
    "transmission": "PDK 7 Cấp siêu tốc",
    "topSpeed": "296 km/h",
    "rangeOrFuel": "Xăng tiêu chuẩn đường đua",
    "imageUrl": "assets/images/car-3.jpg",
    "badge": "Vua đường đua",
    "description": "Quái thú đường đua hợp pháp lăn bánh trên phố. Hệ thống cánh gió khí động học chủ động DRS lấy cảm hứng trực tiếp từ xe đua công thức 1.",
    "isFeatured": false
  },
  {
    "id": 4,
    "name": "Ferrari Roma Spider",
    "brand": "Ferrari",
    "category": "sport",
    "price": 18500000000,
    "originalPrice": 19200000000,
    "engine": "3.9L V8 Twin-Turbo F154",
    "power": "620 mã lực / 760 Nm",
    "acceleration": "3.4 giây (0-100 km/h)",
    "transmission": "Hộp số ly hợp kép DCT 8 cấp",
    "topSpeed": "318 km/h",
    "rangeOrFuel": "Xăng cao cấp RON 98",
    "imageUrl": "assets/images/car-4.jpg",
    "badge": "Siêu Phẩm Ý",
    "description": "Mui trần sang trọng mang phong cách La Mã cổ điển pha lẫn hiện đại. Hệ thống mái vải điện tử đóng mở trong 13.5 giây, trải nghiệm cabin đẳng cấp Ferrari.",
    "isFeatured": true
  },
  {
    "id": 5,
    "name": "Aston Martin DBS Superleggera",
    "brand": "Aston Martin",
    "category": "sport",
    "price": 25000000000,
    "originalPrice": 26500000000,
    "engine": "5.2L V12 Twin-Turbo BiTurbo",
    "power": "715 mã lực / 900 Nm",
    "acceleration": "3.4 giây (0-100 km/h)",
    "transmission": "ZF 8 Cấp tự động thể thao",
    "topSpeed": "340 km/h",
    "rangeOrFuel": "Xăng cao cấp RON 98",
    "imageUrl": "assets/images/car-5.jpg",
    "badge": "Chiến Mã Điệp Viên 007",
    "description": "Chiến binh Super GT uy lực nhất gia đình Aston Martin. Khung vỏ hợp kim nhôm siêu nhẹ Superleggera kết hợp bộ khuếch tán kép lấy cảm hứng từ xe đua F1.",
    "isFeatured": true
  },
  {
    "id": 6,
    "name": "Chevrolet Corvette Z06 3LZ",
    "brand": "Chevrolet",
    "category": "sport",
    "price": 7500000000,
    "originalPrice": 7900000000,
    "engine": "5.5L V8 LT6 Flat-Plane Crank Hút khí tự nhiên",
    "power": "670 mã lực / 624 Nm",
    "acceleration": "2.6 giây (0-100 km/h)",
    "transmission": "Tremec 8 Cấp ly hợp kép DCT",
    "topSpeed": "314 km/h",
    "rangeOrFuel": "Xăng RON 95/98",
    "imageUrl": "assets/images/car-6.jpg",
    "badge": "Siêu Xe Động Cơ Giữa",
    "description": "Siêu phẩm động cơ đặt giữa cơ bắp Mỹ với khối động cơ V8 Flat-Plane Crank mạnh mẽ nhất thế giới, vòng tua máy chạm ngưỡng 8.600 vòng/phút xé gió gầm rú.",
    "isFeatured": false
  },
  {
    "id": 7,
    "name": "Rolls-Royce Ghost Extended",
    "brand": "Rolls-Royce",
    "category": "sedan",
    "price": 35000000000,
    "originalPrice": 36500000000,
    "engine": "6.75L V12 Twin-Turbo Black Badge",
    "power": "571 mã lực / 850 Nm",
    "acceleration": "4.5 giây (0-100 km/h)",
    "transmission": "ZF 8-Speed tự động cực êm",
    "topSpeed": "250 km/h",
    "rangeOrFuel": "Xăng không chì chuẩn Anh",
    "imageUrl": "assets/images/car-7.jpg",
    "badge": "Đỉnh Hào Môn",
    "description": "Trải nghiệm đẳng cấp vô song dành cho những ai vượt lên trên mọi thứ xa xỉ. Trần xe chứa 1.344 ngôi sao lấy cảm hứng từ bầu trời đêm Spire Mountain.",
    "isFeatured": false
  },
  {
    "id": 8,
    "name": "Mercedes-Benz EQS 580 4MATIC",
    "brand": "Mercedes-Benz",
    "category": "sedan",
    "price": 6200000000,
    "originalPrice": 6500000000,
    "engine": "Động cơ Điện Kép 4MATIC",
    "power": "516 mã lực / 855 Nm",
    "acceleration": "4.3 giây (0-100 km/h)",
    "transmission": "Tự động 1 cấp trực tiếp",
    "topSpeed": "210 km/h",
    "rangeOrFuel": "Pin 108.4 kWh (670 km/lần sạc)",
    "imageUrl": "assets/images/car-8.jpg",
    "badge": "Xe Điện Hạng Sang",
    "description": "Mẫu sedan điện flagship mở ra kỷ nguyên tương lai. Màn hình MBUX Hyperscreen liền khối 56 inch uốn cong trải dài cả khoang lái.",
    "isFeatured": false
  },
  {
    "id": 9,
    "name": "Maserati Quattroporte Trofeo",
    "brand": "Maserati",
    "category": "sedan",
    "price": 12800000000,
    "originalPrice": 13500000000,
    "engine": "3.8L V8 Twin-Turbo Ferrari",
    "power": "580 mã lực / 730 Nm",
    "acceleration": "4.5 giây (0-100 km/h)",
    "transmission": "ZF 8 cấp tự động",
    "topSpeed": "326 km/h",
    "rangeOrFuel": "Dung tích bình 80L",
    "imageUrl": "assets/images/car-9.jpg",
    "badge": "Siêu Sedan Ý",
    "description": "Sedan thể thao đỉnh cao của cây đinh ba nước Ý trang bị trái tim V8 do Ferrari chế tác thủ công. Âm thanh ống xả thể thao đầy cảm xúc mê hoặc.",
    "isFeatured": false
  },
  {
    "id": 10,
    "name": "Volvo S90 Recharge Ultimate Plug-in",
    "brand": "Volvo",
    "category": "sedan",
    "price": 2750000000,
    "originalPrice": 2900000000,
    "engine": "2.0L Turbo + Supercharger + Motor điện T8",
    "power": "455 mã lực / 709 Nm",
    "acceleration": "4.8 giây (0-100 km/h)",
    "transmission": "Geartronic 8 Cấp tự động",
    "topSpeed": "180 km/h (Giới hạn an toàn)",
    "rangeOrFuel": "Xăng lai Điện PHEV (90 km điện)",
    "imageUrl": "assets/images/car-10.jpg",
    "badge": "An Toàn Nhất Thế Giới",
    "description": "Sedan Bắc Âu lịch lãm với cần số pha lê Orrefors chế tác thủ công từ Thụy Điển, dàn âm thanh Bowers & Wilkins 19 loa tái hiện âm hưởng nhà hát Göteborg.",
    "isFeatured": false
  },
  {
    "id": 11,
    "name": "Lexus LX 600 VIP (Bản 4 Chỗ Độc Bản)",
    "brand": "Lexus",
    "category": "suv",
    "price": 9990000000,
    "originalPrice": 10500000000,
    "engine": "3.5L V6 Twin-Turbo Dual VVT-i",
    "power": "409 mã lực / 650 Nm",
    "acceleration": "6.9 giây (0-100 km/h)",
    "transmission": "10 Cấp Direct Shift",
    "topSpeed": "210 km/h",
    "rangeOrFuel": "Dung tích bình 110L",
    "imageUrl": "assets/images/car-11.jpg",
    "badge": "VIP Chuyên Cơ",
    "description": "Chuyên cơ mặt đất đến từ đất nước mặt trời mọc. Độ tin cậy bền bỉ vượt thời gian, cách âm đỉnh cao và khả năng off-road đa địa hình huyền thoại.",
    "isFeatured": false
  },
  {
    "id": 12,
    "name": "Lamborghini Urus Performante",
    "brand": "Lamborghini",
    "category": "suv",
    "price": 16800000000,
    "originalPrice": 17400000000,
    "engine": "4.0L V8 Twin-Turbocharged",
    "power": "666 mã lực / 850 Nm",
    "acceleration": "3.3 giây (0-100 km/h)",
    "transmission": "ZF 8 cấp tự động thể thao",
    "topSpeed": "306 km/h",
    "rangeOrFuel": "Xăng tiêu chuẩn đường đua",
    "imageUrl": "assets/images/car-12.jpg",
    "badge": "SUV Siêu Xe",
    "description": "SUV nhanh nhất thế giới tại thời điểm ra mắt. Khung gầm carbon-fibre siêu nhẹ, hệ thống Lamborghini Dynamic Steering và chế độ lái RALLY trượt bánh phấn khích.",
    "isFeatured": true
  },
  {
    "id": 13,
    "name": "Porsche Cayenne Turbo GT",
    "brand": "Porsche",
    "category": "suv",
    "price": 12200000000,
    "originalPrice": 12900000000,
    "engine": "4.0L V8 Biturbo",
    "power": "659 mã lực / 850 Nm",
    "acceleration": "3.3 giây (0-100 km/h)",
    "transmission": "Tiptronic S 8 cấp",
    "topSpeed": "305 km/h",
    "rangeOrFuel": "Dung tích bình 90L",
    "imageUrl": "assets/images/car-13.jpg",
    "badge": "SUV Đường Đua",
    "description": "Chiếc SUV giữ kỷ lục tốc độ hoàn thành vòng đua Nürburgring danh tiếng. Ống xả kép Titanium đặt giữa thân xe và trần xe bằng sợi carbon siêu nhẹ.",
    "isFeatured": false
  },
  {
    "id": 14,
    "name": "BMW X7 M60i xDrive",
    "brand": "BMW",
    "category": "suv",
    "price": 7800000000,
    "originalPrice": 8200000000,
    "engine": "4.4L V8 M TwinPower Turbo",
    "power": "530 mã lực / 750 Nm",
    "acceleration": "4.7 giây (0-100 km/h)",
    "transmission": "Sport Steptronic 8 cấp",
    "topSpeed": "250 km/h",
    "rangeOrFuel": "Dung tích bình 83L",
    "imageUrl": "assets/images/car-14.jpg",
    "badge": "SUV Flagship",
    "description": "SUV 7 chỗ cỡ lớn đầu bảng gia đình BMW X-Series. Cụm đèn pha pha lê Iconic Glow phát sáng rực rỡ và hệ thống treo khí nén 2 cầu thích ứng đỉnh cao.",
    "isFeatured": false
  },
  {
    "id": 15,
    "name": "Mercedes-AMG G 63 V8 Biturbo",
    "brand": "Mercedes-Benz",
    "category": "suv",
    "price": 11750000000,
    "originalPrice": 12400000000,
    "engine": "4.0L V8 Biturbo Handcrafted",
    "power": "585 mã lực / 850 Nm",
    "acceleration": "4.5 giây (0-100 km/h)",
    "transmission": "AMG SPEEDSHIFT TCT 9G",
    "topSpeed": "240 km/h",
    "rangeOrFuel": "Xăng cao cấp RON 98 (Bình 100L)",
    "imageUrl": "assets/images/car-15.jpg",
    "badge": "Ông Vua Địa Hình",
    "description": "Biểu tượng SUV địa hình bất tử của nước Đức. Ba khóa vi sai độc lập cơ học, ống xả kép hai bên hông xe tạo âm thanh gầm rú đặc trưng không thể nhầm lẫn.",
    "isFeatured": true
  },
  {
    "id": 16,
    "name": "Aston Martin DBX707 V8",
    "brand": "Aston Martin",
    "category": "suv",
    "price": 21800000000,
    "originalPrice": 22900000000,
    "engine": "4.0L V8 Twin-Turbo AMG tinh chỉnh",
    "power": "707 mã lực / 900 Nm",
    "acceleration": "3.3 giây (0-100 km/h)",
    "transmission": "9 Cấp ly hợp ướt Wet-Clutch",
    "topSpeed": "310 km/h",
    "rangeOrFuel": "Xăng cao cấp (Bình 85L)",
    "imageUrl": "assets/images/car-16.jpg",
    "badge": "SUV Mạnh Mẽ 707HP",
    "description": "Mãnh thú SUV xa xỉ đến từ xứ sở sương mù. Sức mạnh 707 mã lực biến chiếc SUV đồ sộ bứt tốc ngang ngửa những siêu xe đường đua thực thụ.",
    "isFeatured": false
  },
  {
    "id": 17,
    "name": "Bentley Bentayga EWB Azure V8",
    "brand": "Bentley",
    "category": "suv",
    "price": 21000000000,
    "originalPrice": 22200000000,
    "engine": "4.0L V8 Twin-Turbocharged",
    "power": "550 mã lực / 770 Nm",
    "acceleration": "4.6 giây (0-100 km/h)",
    "transmission": "ZF 8 Cấp tự động",
    "topSpeed": "290 km/h",
    "rangeOrFuel": "Xăng không chì cao cấp",
    "imageUrl": "assets/images/car-17.jpg",
    "badge": "Ghế Hàng Không Airline Seat",
    "description": "Phiên bản trục cơ sở kéo dài EWB mang đến khoang sau rộng rãi như chuyên cơ riêng. Ghế Bentley Airline Seat có 22 hướng chỉnh và cảm biến tự động sưởi thông minh.",
    "isFeatured": false
  },
  {
    "id": 18,
    "name": "Land Rover Defender 110 V8 Carpathian",
    "brand": "Land Rover",
    "category": "suv",
    "price": 10500000000,
    "originalPrice": 11200000000,
    "engine": "5.0L V8 Supercharged siêu nạp",
    "power": "525 mã lực / 625 Nm",
    "acceleration": "5.2 giây (0-100 km/h)",
    "transmission": "Tự động 8 cấp điện tử",
    "topSpeed": "240 km/h",
    "rangeOrFuel": "Dung tích bình 90L",
    "imageUrl": "assets/images/car-18.jpg",
    "badge": "Chiến Binh Off-Road V8",
    "description": "Chiến binh thám hiểm bất khuất mang khối động cơ Supercharged V8 5.0L siêu nạp gầm vang. Lớp sơn mờ satin Carpathian Grey phủ màng bảo vệ chống trầy xước.",
    "isFeatured": false
  },
  {
    "id": 19,
    "name": "Audi RS Q8 Performance Quattro",
    "brand": "Audi",
    "category": "suv",
    "price": 9800000000,
    "originalPrice": 10400000000,
    "engine": "4.0L V8 Twin-Turbo MHEV 48V",
    "power": "600 mã lực / 800 Nm",
    "acceleration": "3.8 giây (0-100 km/h)",
    "transmission": "8 Cấp Tiptronic thể thao",
    "topSpeed": "305 km/h",
    "rangeOrFuel": "Xăng lai Điện Mild-Hybrid",
    "imageUrl": "assets/images/car-19.jpg",
    "badge": "SUV Coupe Hiệu Năng Cao",
    "description": "SUV Coupe mang gen thể thao đường đua Audi Sport. Vi sai thể thao Quattro Sport Differential cùng hệ thống thanh cân bằng chủ động triệt tiêu hoàn toàn góc nghiêng thân xe.",
    "isFeatured": false
  },
  {
    "id": 20,
    "name": "Cadillac Escalade-V Series 6.2L Supercharged",
    "brand": "Cadillac",
    "category": "suv",
    "price": 12000000000,
    "originalPrice": 12800000000,
    "engine": "6.2L V8 Siêu nạp Handcrafted",
    "power": "682 mã lực / 885 Nm",
    "acceleration": "4.4 giây (0-100 km/h)",
    "transmission": "10 Cấp tự động điều khiển điện tử",
    "topSpeed": "200 km/h",
    "rangeOrFuel": "Xăng cao cấp (Bình 107L)",
    "imageUrl": "assets/images/car-20.jpg",
    "badge": "Khủng Long Mỹ 682HP",
    "description": "Chiếc SUV full-size uy quyền bậc nhất nước Mỹ mang logo V-Series danh giá. Màn hình cong OLED 38 inch siêu sắc nét và dàn âm thanh AKG Studio Reference 36 loa.",
    "isFeatured": true
  },
  {
    "id": 21,
    "name": "Porsche Taycan Turbo S Cross Turismo",
    "brand": "Porsche",
    "category": "electric",
    "price": 8500000000,
    "originalPrice": 8900000000,
    "engine": "Động cơ Điện kép Permanent Magnet",
    "power": "761 mã lực (Launch Control)",
    "acceleration": "2.8 giây (0-100 km/h)",
    "transmission": "Hộp số 2 cấp độc quyền Porsche",
    "topSpeed": "260 km/h",
    "rangeOrFuel": "Pin 93.4 kWh (512 km/lần sạc)",
    "imageUrl": "assets/images/car-21.jpg",
    "badge": "Xe Điện Flagship",
    "description": "Đỉnh cao thuần điện phong cách thể thao Đức. Trải nghiệm cảm giác dính ghế tức thì cùng hệ thống treo khí nén chủ động 3 buồng PASM.",
    "isFeatured": true
  },
  {
    "id": 22,
    "name": "Audi RS e-tron GT Quattro",
    "brand": "Audi",
    "category": "electric",
    "price": 7200000000,
    "originalPrice": 7500000000,
    "engine": "Hệ dẫn động 4 bánh toàn thời gian Quattro Điện",
    "power": "637 mã lực / 830 Nm",
    "acceleration": "3.3 giây (0-100 km/h)",
    "transmission": "Tự động 2 cấp",
    "topSpeed": "250 km/h",
    "rangeOrFuel": "Phạm vi di chuyển 472 km",
    "imageUrl": "assets/images/car-22.jpg",
    "badge": "Ưu đãi 100% trước bạ",
    "description": "Ngôn ngữ thiết kế vị lai cuốn hút từng ánh nhìn. Công nghệ sạc nhanh 800V giúp nạp từ 5% lên 80% chỉ trong vòng 22.5 phút.",
    "isFeatured": true
  },
  {
    "id": 23,
    "name": "Lucid Air Sapphire Edition",
    "brand": "Lucid",
    "category": "electric",
    "price": 6200000000,
    "originalPrice": 6600000000,
    "engine": "3 Motor điện siêu công suất Sapphire",
    "power": "1234 mã lực / 1940 Nm",
    "acceleration": "1.89 giây (0-100 km/h)",
    "transmission": "1 Cấp đơn mô-men xoắn xoay chiều",
    "topSpeed": "330 km/h",
    "rangeOrFuel": "Kiến trúc 900V+ (687 km/lần sạc)",
    "imageUrl": "assets/images/car-23.jpg",
    "badge": "1.234 Mã Lực",
    "description": "Siêu sedan điện sang trọng của Mỹ sở hữu sức mạnh 1.234 mã lực. Tốc độ sạc nhanh nhất thế giới nạp 400km chỉ trong 15 phút sạc siêu tốc.",
    "isFeatured": false
  },
  {
    "id": 24,
    "name": "Mercedes-AMG EQE 53 4MATIC+ Dynamic",
    "brand": "Mercedes-Benz",
    "category": "electric",
    "price": 4800000000,
    "originalPrice": 5100000000,
    "engine": "Dual Motor AMG Performance điện 400V",
    "power": "687 mã lực / 1000 Nm",
    "acceleration": "3.5 giây (0-100 km/h)",
    "transmission": "Tự động 1 cấp AMG",
    "topSpeed": "240 km/h",
    "rangeOrFuel": "Pin 90.6 kWh (518 km/lần sạc)",
    "imageUrl": "assets/images/car-24.jpg",
    "badge": "AMG Performance EV",
    "description": "Sedan thể thao điện hiệu năng cao AMG với gói RACE START tăng lực tức thời, hệ thống âm thanh AMG SOUND EXPERIENCE truyền cảm xúc phấn khích.",
    "isFeatured": false
  },
  {
    "id": 25,
    "name": "Range Rover SV LWB P530",
    "brand": "Land Rover",
    "category": "luxury",
    "price": 14800000000,
    "originalPrice": 15200000000,
    "engine": "4.4L V8 Twin-Turbocharged",
    "power": "530 mã lực / 750 Nm",
    "acceleration": "4.6 giây (0-100 km/h)",
    "transmission": "Tự động 8 cấp ZF",
    "topSpeed": "261 km/h",
    "rangeOrFuel": "Dung tích bình 90L",
    "imageUrl": "assets/images/car-25.jpg",
    "badge": "Đỉnh cao SUV",
    "description": "Vua của thế giới SUV quý tộc Anh Quốc. Chiều dài cơ sở siêu lớn, nội thất ốp gốm men thủ công và tủ lạnh mini đựng rượu sâm panh.",
    "isFeatured": false
  },
  {
    "id": 26,
    "name": "Mercedes-AMG GLE 63 S 4MATIC+",
    "brand": "Mercedes-Benz",
    "category": "luxury",
    "price": 8900000000,
    "originalPrice": 9300000000,
    "engine": "4.0L V8 Biturbo Mild-Hybrid",
    "power": "612 mã lực / 850 Nm",
    "acceleration": "3.8 giây (0-100 km/h)",
    "transmission": "AMG SPEEDSHIFT TCT 9G",
    "topSpeed": "280 km/h",
    "rangeOrFuel": "Dung tích bình 85L",
    "imageUrl": "assets/images/car-26.jpg",
    "badge": "SUV AMG",
    "description": "Sự kết hợp hoàn hảo giữa không gian xa hoa và sức mạnh của khối động cơ V8 Biturbo danh tiếng.",
    "isFeatured": false
  },
  {
    "id": 27,
    "name": "Rolls-Royce Phantom VIII Series II",
    "brand": "Rolls-Royce",
    "category": "luxury",
    "price": 48000000000,
    "originalPrice": 51000000000,
    "engine": "6.75L V12 Twin-Turbocharged",
    "power": "563 mã lực / 900 Nm",
    "acceleration": "5.3 giây (0-100 km/h)",
    "transmission": "ZF 8 cấp hỗ trợ vệ tinh SAT",
    "topSpeed": "250 km/h",
    "rangeOrFuel": "Xăng không chì thượng hạng",
    "imageUrl": "assets/images/car-27.jpg",
    "badge": "Đỉnh Cao Nhân Loại",
    "description": "Chiếc xe xa xỉ bậc nhất hành tinh. Không gian tĩnh lặng như phòng thu với 130kg vật liệu cách âm, thảm len cừu dày và phòng triển lãm The Gallery trên táp-lô.",
    "isFeatured": true
  },
  {
    "id": 28,
    "name": "Rolls-Royce Cullinan Black Badge",
    "brand": "Rolls-Royce",
    "category": "luxury",
    "price": 38000000000,
    "originalPrice": 40500000000,
    "engine": "6.75L V12 Twin-Turbo nâng cấp",
    "power": "600 mã lực / 900 Nm",
    "acceleration": "4.9 giây (0-100 km/h)",
    "transmission": "ZF 8 cấp tự động",
    "topSpeed": "250 km/h",
    "rangeOrFuel": "Dung tích bình 100L",
    "imageUrl": "assets/images/car-28.jpg",
    "badge": "Kim Cương Đen",
    "description": "SUV siêu sang quyền lực nhất thế giới mang phong cách bóng đêm Black Badge. Ghế ngắm cảnh Viewing Suite mở điện phía đuôi xe thưởng thức hoàng hôn.",
    "isFeatured": true
  },
  {
    "id": 29,
    "name": "Mercedes-Maybach GLS 600 4MATIC",
    "brand": "Mercedes-Benz",
    "category": "luxury",
    "price": 12500000000,
    "originalPrice": 13200000000,
    "engine": "4.0L V8 Biturbo Mild-Hybrid EQ Boost",
    "power": "558 mã lực / 730 Nm",
    "acceleration": "4.9 giây (0-100 km/h)",
    "transmission": "9G-TRONIC 9 Cấp tự động",
    "topSpeed": "250 km/h",
    "rangeOrFuel": "Xăng RON 98",
    "imageUrl": "assets/images/car-29.jpg",
    "badge": "Chuyên Cơ Gầm Cao",
    "description": "SUV siêu sang mang phong cách du thuyền thượng lưu. Bệ bước chân tự động thò thụt mạ chrome phát sáng và chế độ nhún nhảy thoát lầy Free Driving Mode.",
    "isFeatured": false
  },
  {
    "id": 30,
    "name": "Bentley Mulsanne Speed Final Series",
    "brand": "Bentley",
    "category": "luxury",
    "price": 30000000000,
    "originalPrice": 32000000000,
    "engine": "6.75L V8 Twin-Turbo huyền thoại L-Series",
    "power": "537 mã lực / 1100 Nm",
    "acceleration": "4.9 giây (0-100 km/h)",
    "transmission": "ZF 8 cấp thể thao",
    "topSpeed": "305 km/h",
    "rangeOrFuel": "Dung tích bình 96L",
    "imageUrl": "assets/images/car-30.jpg",
    "badge": "Tuyệt Tác Thủ Công Crewe",
    "description": "Mẫu sedan siêu sang thủ công thuần chất Anh Quốc cuối cùng trang bị động cơ V8 6.75L huyền thoại. Mất hơn 400 giờ chế tác bằng tay tại Crewe.",
    "isFeatured": false
  },
  {
    "id": 31,
    "name": "Hongqi L5 V12 Limousine Chủ Tịch",
    "brand": "Hongqi",
    "category": "luxury",
    "price": 15000000000,
    "originalPrice": 16500000000,
    "engine": "6.0L V12 Hút khí tự nhiên nhôm nguyên khối",
    "power": "408 mã lực / 550 Nm",
    "acceleration": "6.2 giây (0-100 km/h)",
    "transmission": "Tự động 6 cấp thủy lực",
    "topSpeed": "220 km/h",
    "rangeOrFuel": "Dung tích bình 105L",
    "imageUrl": "assets/images/car-31.jpg",
    "badge": "Quốc Bảo Hoàng Gia",
    "description": "Mẫu xe đại diện nguyên thủ quốc gia. Tay nắm cửa mạ vàng khảm ngọc bích Điêu Thuyền quý hiếm, nội thất ốp gỗ gõ truyền thống và huy hiệu cờ đỏ biểu tượng.",
    "isFeatured": true
  },
  {
    "id": 32,
    "name": "Bentley Flying Spur W12 Mulliner",
    "brand": "Bentley",
    "category": "luxury",
    "price": 24500000000,
    "originalPrice": 26000000000,
    "engine": "6.0L W12 TSI Twin-Turbocharged",
    "power": "635 mã lực / 900 Nm",
    "acceleration": "3.8 giây (0-100 km/h)",
    "transmission": "DCT 8 Cấp ly hợp kép",
    "topSpeed": "333 km/h",
    "rangeOrFuel": "Xăng cao cấp RON 98",
    "imageUrl": "assets/images/car-32.jpg",
    "badge": "Kiệt Tác Mulliner",
    "description": "Đỉnh cao sedan siêu sang nước Anh kết hợp hiệu năng siêu xe. Gỗ ốp 3D Diamond Knurling chạm khắc đa chiều và biểu tượng Flying B phát sáng thụt thò điện tử.",
    "isFeatured": true
  }
];

    window.AUTOLUX_SEED_CARS = AUTOLUX_CARS.map(c => ({ ...c }));

    if (!window.location.hostname.includes("github.io") && window.location.protocol !== "file:" && !window.location.pathname.endsWith(".html")) {
        fetch('./api/cars')
            .then(r => r.ok ? r.json() : null)
            .then(data => {
                if (Array.isArray(data) && data.length > 0) {
                    AUTOLUX_CARS = data;
                    document.querySelectorAll('.autolux-car-count').forEach(el => {
                        el.textContent = AUTOLUX_CARS.length;
                    });
                }
            })
            .catch(() => { });
    } else {
        try {
            const localCars = JSON.parse(localStorage.getItem('autolux_cars_v2') || 'null');
            if (Array.isArray(localCars) && localCars.length > 0) {
                AUTOLUX_CARS = localCars;
            }
        } catch (e) {}
    }

    const SHOWROOM_INFO = {
        brand: "STARLINE MOTORS",
        tagline: "Showroom Xe Sang & Siêu Xe Tiêu Chuẩn 5 Sao Hàng Đầu Việt Nam",
        hotline: "1900 888 999",
        email: "contact@starlinemotors.vn",
        workingHours: "08:00 - 21:00 (Hàng ngày, kể cả Thứ 7 & Chủ Nhật)",
        branches: [
            { city: "Hà Nội", address: "Tòa tháp Keangnam Landmark 72, Phạm Hùng, Nam Từ Liêm, Hà Nội" },
            { city: "Đà Nẵng", address: "186 Nguyễn Văn Linh, Quận Hải Châu, TP. Đà Nẵng" },
            { city: "TP. Hồ Chí Minh", address: "Khu Đô Thị Sala, Đường Nguyễn Cơ Thạch, TP. Thủ Đức, TP. HCM" }
        ],
        policies: {
            warranty: "Bảo hành chính hãng 5 năm không giới hạn số km trên toàn quốc.",
            inspection: "Kiểm định nghiêm ngặt 160 hạng mục tiêu chuẩn quốc tế trước khi bàn giao.",
            loan: "Hỗ trợ gói vay trả góp tới 85% giá trị xe, thời hạn lên đến 8 năm (96 tháng), duyệt hồ sơ giải ngân nhanh trong 2 giờ với đối tác ngân hàng VIP.",
            delivery: "Giao xe tận nhà bảo mật toàn quốc bằng xe lồng chuyên dụng 24/7.",
            testDrive: "Đăng ký lái thử miễn phí tại 3 chi nhánh Showroom hoặc yêu cầu chuyên viên đưa xe trải nghiệm trực tiếp tại nhà/cơ quan."
        },
        categories: [
            { slug: "sedan", name: "Sedan Hạng Sang", desc: "Các mẫu sedan sang trọng bậc nhất dành cho doanh nhân và yếu nhân." },
            { slug: "suv", name: "SUV / Crossover", desc: "Các mẫu gầm cao quyền lực, off-road đỉnh cao và đa dụng." },
            { slug: "sport", name: "Siêu Xe Thể Thao", desc: "Những cỗ máy tốc độ với mã lực khủng và gia tốc xé gió." },
            { slug: "electric", name: "Xe Điện Flagship EV", desc: "Các mẫu xe thuần điện siêu êm, công nghệ tương lai và nạp pin siêu tốc." },
            { slug: "luxury", name: "Siêu Sang Quý Tộc", desc: "Những tuyệt tác độc bản đỉnh cao của thế giới thượng lưu." }
        ]
    };

    function formatVND(amount) {
        if (!amount || isNaN(amount)) return "0 đ";
        return new Intl.NumberFormat('vi-VN').format(amount) + " đ";
    }

    function resolveImgPath(url) {
        if (!url) return "./assets/images/car-1.jpg";
        if (url.startsWith("http://") || url.startsWith("https://")) return url;

        let clean = url.replace(/^[./]+/, "");
        if (clean.startsWith("images/")) clean = "assets/" + clean;

        if (window.location.pathname.includes("/client/")) {
            return "../" + clean;
        }
        return "./" + clean;
    }

    function getBotResponse(userMsg) {
        const raw = userMsg.trim();
        const lower = raw.toLowerCase();

        const outOfScopePatterns = [
            "thời tiết", "mưa không", "nắng không", "nấu ăn", "món gì", "hôm nay ăn gì",
            "chơi game", "bài hát", "ca sĩ", "toán học", "giải toán", "lập trình", "code",
            "tình yêu", "người yêu", "tâm sự", "lô đề", "xổ số", "bitcoin", "crypto"
        ];
        for (let p of outOfScopePatterns) {
            if (lower.includes(p)) {
                return {
                    text: `Dạ em là <strong>Starline AI Concierge</strong> - Trợ lý tư vấn chuyên trách của Showroom <strong>Starline Motors</strong>.<br><br>Em chỉ có thẩm quyền giải đáp các thông tin chính thức về <strong>${AUTOLUX_CARS.length} mẫu xe sang, bảng giá niêm yết, chính sách trả góp 85%, đặt lịch lái thử</strong> và hệ thống 3 Showroom của Starline Motors.<br><br>Quý khách vui lòng cho em biết quý khách đang quan tâm đến dòng xe hoặc chính sách nào của Showroom để em được phục vụ chu đáo nhất ạ!`
                };
            }
        }

        const excludedBrands = ["kia morning", "morning", "vios", "toyota vios", "i10", "hyundai i10", "accent", "fadil", "wigo", "innova"];
        for (let eb of excludedBrands) {
            if (lower.includes(eb)) {
                return {
                    text: `Dạ báo cáo quý khách, <strong>Starline Motors</strong> là hệ thống Showroom chuyên biệt phân phối độc quyền các phân khúc <strong>Xe Sang, Siêu Xe Thể Thao, Xe Siêu Sang Quý Tộc và Xe Điện Flagship</strong> (như Mercedes-Maybach, Porsche, Ferrari, Rolls-Royce, Bentley, Lamborghini, Aston Martin, BMW, Audi, Lexus...).<br><br>Dòng xe <em>"${raw}"</em> hiện <strong>không thuộc danh mục phân phối</strong> của Showroom ạ.<br><br>Quý khách có muốn tham khảo các mẫu xe sang có sẵn tại Showroom không ạ? (Ví dụ: Sedan sang, SUV gầm cao, hoặc Siêu xe)?`
                };
            }
        }

        if (lower.includes("địa chỉ") || lower.includes("chi nhánh") || lower.includes("showroom ở đâu") || lower.includes("ở đâu") || lower.includes("vị trí") || lower.includes("showroom")) {
            let branchList = SHOWROOM_INFO.branches.map((b, i) => `<strong>${i+1}. Chi nhánh ${b.city}:</strong> ${b.address}`).join("<br>");
            return {
                text: `Hệ thống <strong>${SHOWROOM_INFO.brand}</strong> hiện có 3 Showroom tiêu chuẩn 5 sao trên toàn quốc:<br><br>${branchList}<br><br>⏰ <strong>Giờ mở cửa:</strong> ${SHOWROOM_INFO.workingHours}<br>📞 <strong>Hotline 24/7:</strong> <a href="tel:1900888999" class="text-warning fw-bold">1900 888 999</a><br><br>Kính mời quý khách ghé thăm hoặc đặt lịch để chuyên viên đón tiếp chu đáo nhất!`
            };
        }

        if (lower.includes("hotline") || lower.includes("số điện thoại") || lower.includes("sđt") || lower.includes("liên hệ") || lower.includes("tổng đài")) {
            return {
                text: `Dạ, Tổng đài chăm sóc khách hàng VIP của <strong>Starline Motors</strong> luôn sẵn sàng hỗ trợ 24/7:<br><br>📞 <strong>Hotline:</strong> <a href="tel:1900888999" class="text-warning fw-bold fs-6">1900 888 999</a><br>✉️ <strong>Email:</strong> contact@starlinemotors.vn<br><br>Hoặc quý khách có thể để lại số điện thoại tại mục <strong><a href="#contact" class="text-warning">Liên Hệ</a></strong> cuối trang để chuyên viên gọi lại ngay trong 5 phút ạ.`
            };
        }

        if (lower.includes("trả góp") || lower.includes("vay") || lower.includes("ngân hàng") || lower.includes("lãi suất") || lower.includes("hạn mức")) {
            return {
                text: `Dạ về chính sách tài chính & trả góp, <strong>Starline Motors</strong> liên kết trực tiếp với các khối Ngân hàng Quốc tế & Quân Đội với các đặc quyền vượt trội:<br><br>
                💰 <strong>Hạn mức vay:</strong> Hỗ trợ đến <strong>85% giá trị xe</strong>.<br>
                ⏳ <strong>Thời hạn vay:</strong> Linh hoạt từ 12 tháng đến <strong>8 năm (96 tháng)</strong>.<br>
                ⚡ <strong>Tốc độ thẩm định:</strong> Duyệt hồ sơ nhanh chóng chỉ trong <strong>2 giờ</strong>.<br>
                📄 <strong>Thủ tục:</strong> Không cần chứng minh thu nhập phức tạp, hỗ trợ đứng tên Doanh nghiệp hoặc Cá nhân.<br><br>
                Quý khách có thể trải nghiệm công cụ <strong><a href="#calculator" class="text-warning fw-bold">Dự Toán Trả Góp</a></strong> trực tiếp trên web để xem chính xác số tiền cần trả trước và tiền góp hàng tháng ạ!`
            };
        }

        if (lower.includes("lái thử") || lower.includes("test drive") || lower.includes("thử xe") || lower.includes("trải nghiệm")) {
            return {
                text: `Dạ Starline Motors có chương trình <strong>Đặc quyền Lái thử 5 sao</strong> hoàn toàn miễn phí:<br><br>
                🏎️ <strong>Lựa chọn địa điểm:</strong><br>
                - Trải nghiệm bứt tốc và cung đường thử chuyên biệt tại 3 Showroom (Hà Nội, Đà Nẵng, TP.HCM).<br>
                - Hoặc dịch vụ <strong>Mang xe tận nhà/công ty</strong> của quý khách bằng xe lồng chuyên dụng.<br><br>
                Quý khách chỉ cần chọn mẫu xe và để lại thông tin tại mục <strong><a href="#booking" class="text-warning fw-bold">Đăng Ký Lái Thử</a></strong> ở ngay bên dưới, chuyên viên tư vấn sẽ liên hệ chốt lịch hẹn trong vòng 15 phút ạ!`
            };
        }

        if (lower.includes("bảo hành") || lower.includes("kiểm định") || lower.includes("giao xe") || lower.includes("cam kết")) {
            return {
                text: `Dạ, mọi mẫu xe xuất xưởng từ Showroom <strong>Starline Motors</strong> đều đi kèm 4 cam kết vàng vững chắc:<br><br>
                🛡️ <strong>Kiểm định 160 điểm:</strong> Kiểm tra toàn diện động cơ, khung gầm, điện tử chuẩn quốc tế.<br>
                🏆 <strong>Bảo hành 5 năm:</strong> Chính hãng không giới hạn km trên toàn quốc.<br>
                🚛 <strong>Giao xe toàn quốc:</strong> Bàn giao tận nơi bằng xe chuyên dụng kín đáo, bảo mật danh tính.<br>
                💳 <strong>Hỗ trợ vay 85%:</strong> Giải ngân nhanh trong ngày.<br><br>
                Quý khách hoàn toàn an tâm khi sở hữu xe tại Starline Motors ạ!`
            };
        }

        if (lower.includes("đắt nhất") || lower.includes("cao nhất") || lower.includes("vip nhất")) {
            let mostExpensive = [...AUTOLUX_CARS].sort((a,b) => b.price - a.price)[0];
            return {
                text: `Tuyệt phẩm có giá trị cao nhất tại Showroom Starline Motors hiện nay là <strong>${mostExpensive.name}</strong> với mức giá niêm yết chính hãng là <strong>${formatVND(mostExpensive.price)}</strong>.<br><br>Mẫu xe mang huy hiệu <em>"${mostExpensive.badge}"</em> - được mệnh danh là đỉnh cao xa xỉ bậc nhất nhân loại với không gian tĩnh lặng như phòng hòa nhạc.`,
                car: mostExpensive
            };
        }

        if (lower.includes("rẻ nhất") || lower.includes("thấp nhất") || lower.includes("tiết kiệm nhất")) {
            let cheapest = [...AUTOLUX_CARS].sort((a,b) => a.price - b.price)[0];
            return {
                text: `Mẫu xe có mức giá khởi điểm dễ tiếp cận nhất tại Showroom là <strong>${cheapest.name}</strong> với giá niêm yết <strong>${formatVND(cheapest.price)}</strong>.<br><br>Xe thuộc phân khúc ${cheapest.category.toUpperCase()}, động cơ ${cheapest.engine}, rất phù hợp cho doanh nhân trẻ thành đạt.`,
                car: cheapest
            };
        }

        if (lower.includes("dưới 3 giây") || lower.includes("nhanh nhất") || lower.includes("tăng tốc") || lower.includes("0-100") || lower.includes("bứt tốc")) {
            let fastCars = AUTOLUX_CARS.filter(c => {
                let match = c.acceleration.match(/([0-9.]+)\s*giây/i) || c.acceleration.match(/([0-9.]+)s/i);
                return match && parseFloat(match[1]) <= 3.0;
            }).slice(0, 3);

            let carText = fastCars.map(c => `• <strong>${c.name}</strong>: 0-100 km/h chỉ <strong>${c.acceleration}</strong> (${formatVND(c.price)})`).join("<br>");
            return {
                text: `Showroom Starline Motors tự hào sở hữu những quái thú tốc độ hàng đầu thế giới có khả năng bứt tốc từ 0 lên 100 km/h trong chưa đầy 3 giây:<br><br>${carText}<br><br>Dưới đây là một trong những chiến mã thể thao tiêu biểu nhất:`,
                car: fastCars[0]
            };
        }

        if (lower.includes("xe điện") || lower.includes("ev") || lower.includes("pin") || lower.includes("điện")) {
            let evCars = AUTOLUX_CARS.filter(c => c.category === "electric");
            let randomEv = evCars[Math.floor(Math.random() * evCars.length)];
            return {
                text: `Showroom Starline Motors hiện có <strong>${evCars.length} mẫu Xe Điện Flagship EV</strong> thuần điện cao cấp (Porsche Taycan Turbo S, Audi RS e-tron GT, Lucid Air Sapphire, Mercedes-AMG EQE 53).<br><br>Tất cả xe điện đều được trang bị công nghệ sạc nhanh DC và bảo hành pin độc quyền. Xin giới thiệu đến quý khách mẫu xe điện tiêu biểu:`,
                car: randomEv
            };
        }

        if (lower.includes("suv") || lower.includes("gầm cao") || lower.includes("địa hình") || lower.includes("offroad")) {
            let suvCars = AUTOLUX_CARS.filter(c => c.category === "suv");
            let g63 = suvCars.find(c => c.name.toLowerCase().includes("g 63")) || suvCars[0];
            return {
                text: `Dạ, phân khúc <strong>SUV Siêu Sang & Địa Hình</strong> tại Starline Motors quy tụ ${suvCars.length} dòng xe gầm cao quyền lực nhất (như G63 AMG, Lexus LX600, DBX707, Urus Performante, Escalade-V...).<br><br>Nổi bật nhất là <strong>Mercedes-AMG G 63 V8 Biturbo ("Ông Vua Địa Hình")</strong>:`,
                car: g63
            };
        }

        if (lower.includes("siêu xe") || lower.includes("thể thao") || lower.includes("sport")) {
            let sportCars = AUTOLUX_CARS.filter(c => c.category === "sport");
            let sportCar = sportCars.find(c => c.name.toLowerCase().includes("gt3")) || sportCars[0];
            return {
                text: `Showroom hiện có <strong>${sportCars.length} mẫu Siêu Xe Thể Thao</strong> hợp pháp lăn bánh trên phố (Mercedes-AMG GT 63 S, BMW M8, Porsche 911 GT3 RS, Ferrari Roma Spider, Aston Martin DBS, Corvette Z06).<br><br>Xin trân trọng giới thiệu đến quý khách siêu phẩm đường đua:`,
                car: sportCar
            };
        }

        if (lower.includes("sedan")) {
            let sedanCars = AUTOLUX_CARS.filter(c => c.category === "sedan");
            let sedanCar = sedanCars.find(c => c.name.toLowerCase().includes("ghost")) || sedanCars[0];
            return {
                text: `Dạ, phân khúc <strong>Sedan Hạng Sang</strong> tại Starline Motors hiện có <strong>${sedanCars.length} mẫu xe</strong> đẳng cấp dành cho doanh nhân (Rolls-Royce Ghost Extended, Mercedes-Benz EQS 580, Maserati Quattroporte Trofeo, Volvo S90 Recharge).<br><br>Xin giới thiệu mẫu sedan tiêu biểu:`,
                car: sedanCar
            };
        }

        if (lower.includes("siêu sang") || lower.includes("chủ tịch") || lower.includes("quý tộc") || lower.includes("maybach") || lower.includes("rolls-royce") || lower.includes("phantom")) {
            let luxCars = AUTOLUX_CARS.filter(c => c.category === "luxury");
            let luxCar = luxCars.find(c => c.name.toLowerCase().includes("phantom")) || luxCars[0];
            return {
                text: `Dành riêng cho giới tinh hoa và các chủ tịch tập đoàn, phân khúc <strong>Siêu Sang Quý Tộc</strong> tại Starline Motors quy tụ <strong>${luxCars.length} tuyệt tác</strong> như Rolls-Royce Phantom VIII, Cullinan Black Badge, Mercedes-Maybach GLS 600, Bentley Flying Spur, Bentley Mulsanne, Range Rover SV...<br><br>Xin giới thiệu mẫu xe doanh nhân đỉnh cao:`,
                car: luxCar
            };
        }

        let matchedCar = null;
        const normalizedQuery = lower.replace(/[^a-z0-9àáạảãâầấậẩẫăằắặẳẵèéẹẻẽêềếệểễìíịỉĩòóọỏõôồốộổỗơờớợởỡùúụủũưừứựửữỳýỵỷỹđ\s-]/g, " ").trim();
        const aliasMap = [
            { keys: ["g63", "g 63"], match: "g 63" },
            { keys: ["gt 63", "gt63"], match: "gt 63" },
            { keys: ["gle 63", "gle63"], match: "gle 63" },
            { keys: ["gls 600", "gls600"], match: "gls 600" },
            { keys: ["eqs", "eqs 580"], match: "eqs 580" },
            { keys: ["eqe", "eqe 53"], match: "eqe 53" },
            { keys: ["gt3", "911"], match: "gt3 rs" },
            { keys: ["cayenne"], match: "cayenne" },
            { keys: ["taycan"], match: "taycan" },
            { keys: ["roma"], match: "roma" },
            { keys: ["dbs"], match: "dbs" },
            { keys: ["dbx", "dbx707"], match: "dbx707" },
            { keys: ["corvette", "z06"], match: "z06" },
            { keys: ["ghost"], match: "ghost" },
            { keys: ["phantom"], match: "phantom" },
            { keys: ["cullinan"], match: "cullinan" },
            { keys: ["quattroporte", "maserati"], match: "quattroporte" },
            { keys: ["volvo", "s90"], match: "s90" },
            { keys: ["lx600", "lx 600", "lexus"], match: "lx 600" },
            { keys: ["urus", "lamborghini"], match: "urus" },
            { keys: ["m8"], match: "m8" },
            { keys: ["x7"], match: "x7" },
            { keys: ["bentayga"], match: "bentayga" },
            { keys: ["mulsanne"], match: "mulsanne" },
            { keys: ["flying spur"], match: "flying spur" },
            { keys: ["defender"], match: "defender" },
            { keys: ["range rover", "p530"], match: "range rover" },
            { keys: ["rs q8", "rsq8"], match: "rs q8" },
            { keys: ["e-tron", "etron"], match: "e-tron" },
            { keys: ["escalade", "cadillac"], match: "escalade" },
            { keys: ["lucid", "sapphire"], match: "lucid" },
            { keys: ["hongqi", "l5"], match: "hongqi" }
        ];

        for (let item of aliasMap) {
            if (item.keys.some(k => lower.includes(k))) {
                matchedCar = AUTOLUX_CARS.find(c => c.name.toLowerCase().includes(item.match));
                if (matchedCar) break;
            }
        }

        if (!matchedCar) {
            const stopWords = new Set(["xe", "mẫu", "dòng", "chiếc", "giá", "bao", "nhiêu", "tiền", "tư", "vấn", "cho", "tôi", "hỏi", "về", "có", "không", "của", "hãng"]);
            const tokens = normalizedQuery.split(/\s+/).filter(t => t.length >= 2 && !stopWords.has(t));
            let bestScore = 0;
            for (let car of AUTOLUX_CARS) {
                const cName = car.name.toLowerCase();
                const cBrand = car.brand.toLowerCase();
                if (normalizedQuery.length >= 3 && cName.includes(normalizedQuery)) {
                    matchedCar = car;
                    break;
                }
                let score = 0;
                for (let tk of tokens) {
                    if (cName.includes(tk)) score += 2;
                    else if (cBrand.includes(tk)) score += 1;
                }
                if (score > bestScore && score >= 2) {
                    bestScore = score;
                    matchedCar = car;
                }
            }
        }

        if (matchedCar) {
            return {
                text: `Dạ, Showroom Starline Motors hiện đang có sẵn mẫu <strong>${matchedCar.name}</strong> chính hãng, sẵn sàng bàn giao ngay trong ngày.<br><br>
                💵 <strong>Giá niêm yết:</strong> <span class="text-warning fw-bold">${formatVND(matchedCar.price)}</span><br>
                ⚙️ <strong>Động cơ:</strong> ${matchedCar.engine}<br>
                🐎 <strong>Công suất:</strong> ${matchedCar.power}<br>
                ⏱️ <strong>Tăng tốc 0-100 km/h:</strong> ${matchedCar.acceleration}<br>
                ✨ <strong>Đặc quyền:</strong> ${matchedCar.badge ? matchedCar.badge + ' - ' : ''}${matchedCar.description}`,
                car: matchedCar
            };
        }

        if (lower.includes("xin chào") || lower.includes("hello") || lower.includes("hi") || lower.includes("chào") || lower.includes("tư vấn") || lower.includes("có những xe gì") || lower.includes("tổng quan")) {
            return {
                text: `Kính chào quý khách! Em là <strong>Starline AI Concierge</strong> - Trợ lý ảo tư vấn xe cao cấp tại Showroom <strong>Starline Motors</strong>.<br><br>
                Hiện Showroom chúng em đang trưng bày đúng <strong>${AUTOLUX_CARS.length} mẫu xe sang, siêu xe và xe điện cao cấp</strong> thuộc 5 phân khúc:<br>
                1. <strong>Sedan Hạng Sang</strong> (Rolls-Royce Ghost, Mercedes EQS 580, Maserati Quattroporte, Volvo S90)<br>
                2. <strong>SUV / Crossover</strong> (G63 AMG, LX600, Urus...)<br>
                3. <strong>Siêu Xe Thể Thao</strong> (Porsche 911 GT3 RS, Ferrari Roma...)<br>
                4. <strong>Xe Điện Flagship EV</strong> (Porsche Taycan Turbo S, Audi RS e-tron GT, Lucid Air Sapphire, AMG EQE 53)<br>
                5. <strong>Siêu Sang Quý Tộc</strong> (Rolls-Royce Phantom VIII, Cullinan Black Badge...)<br><br>
                Quý khách đang tìm kiếm mẫu xe trong tầm giá hoặc phong cách nào ạ? Em xin phép gợi ý ngay!`
            };
        }

        return {
            text: `Dạ em đã nhận được câu hỏi của quý khách: <em>"${raw}"</em>.<br><br>Để đảm bảo độ chính xác tuyệt đối từ dữ liệu Showroom, quý khách có thể chọn nhanh các nội dung tư vấn chính hãng bên dưới, hoặc hỏi em về <strong>tên xe (G63, Taycan, GT3 RS, Maybach...), tầm giá, chính sách vay trả góp 85% hoặc đăng ký lái thử</strong> nhé ạ!`
        };
    }

    function initChatbotUI() {
        if (document.getElementById("autoluxChatWidget")) return;

        const widgetContainer = document.createElement("div");
        widgetContainer.id = "autoluxChatWidget";
        widgetContainer.innerHTML = `
            <button id="autoluxChatTrigger" class="autolux-chat-trigger" title="Trò chuyện cùng Trợ lý Showroom">
                <i class="fa-solid fa-headset fa-xl" id="chatTriggerIcon"></i>
                <span class="chat-badge-pulse"></span>
            </button>

            <div id="autoluxChatTooltip" class="autolux-chat-tooltip">
                <i class="fa-solid fa-sparkles text-warning"></i>
                <span>Trợ lý Starline đang trực tuyến. Hỏi đáp ngay!</span>
            </div>

            <div id="autoluxChatWindow" class="autolux-chat-window hidden">
                <div class="autolux-chat-header">
                    <div class="chat-header-profile">
                        <div class="chat-avatar-wrapper">
                            <i class="fa-solid fa-robot"></i>
                            <span class="chat-online-dot"></span>
                        </div>
                        <div class="chat-header-info">
                            <h5>Starline AI Concierge</h5>
                            <p><i class="fa-solid fa-circle fa-2xs text-success"></i> Trực tuyến 24/7 • Dữ liệu thật 100%</p>
                        </div>
                    </div>
                    <div class="chat-header-actions">
                        <button class="chat-header-btn" id="chatClearBtn" title="Xóa hội thoại">
                            <i class="fa-solid fa-rotate-right"></i>
                        </button>
                        <button class="chat-header-btn" id="chatCloseBtn" title="Thu nhỏ">
                            <i class="fa-solid fa-chevron-down"></i>
                        </button>
                    </div>
                </div>

                <div class="autolux-chat-messages" id="chatMessages">
                    <div class="chat-msg bot">
                        <div class="chat-msg-avatar"><i class="fa-solid fa-shield-halved"></i></div>
                        <div class="chat-bubble">
                            Kính chào quý khách! Em là <strong>Starline AI Concierge</strong>.
                            <br><br>
                            Em có thể hỗ trợ quý khách tra cứu <strong>thông số, giá bán <span class="autolux-car-count">${AUTOLUX_CARS.length}</span> mẫu xe sang chính hãng</strong>, hướng dẫn <strong>vay trả góp 85%</strong> hoặc <strong>đặt lịch lái thử tại nhà</strong>.
                            <br><br>
                            Quý khách quan tâm mẫu xe nào hôm nay ạ?
                            <span class="chat-time">Vừa xong</span>
                        </div>
                    </div>
                </div>

                <div class="autolux-chat-chips" id="chatChips">
                    <button class="chat-chip" data-query="Tư vấn siêu xe tăng tốc dưới 3 giây">🏎️ Siêu xe bứt tốc &lt; 3s</button>
                    <button class="chat-chip" data-query="Mercedes-AMG G 63 giá bao nhiêu?">👑 G63 V8 Biturbo</button>
                    <button class="chat-chip" data-query="Có những mẫu xe điện hạng sang nào?">⚡ Xe điện Flagship EV</button>
                    <button class="chat-chip" data-query="Chính sách vay trả góp như thế nào?">💰 Vay trả góp 85%</button>
                    <button class="chat-chip" data-query="Địa chỉ 3 Showroom ở đâu?">📍 Địa chỉ Showroom</button>
                    <button class="chat-chip" data-query="Tôi muốn đặt lịch lái thử xe">🔑 Đặt lịch lái thử</button>
                </div>

                <div class="autolux-chat-input-bar">
                    <input type="text" id="chatInput" class="autolux-chat-input" placeholder="Hỏi về mẫu xe, giá bán, trả góp..." autocomplete="off">
                    <button id="chatSendBtn" class="autolux-chat-send" title="Gửi tin nhắn">
                        <i class="fa-solid fa-paper-plane"></i>
                    </button>
                </div>
            </div>
        `;

        document.body.appendChild(widgetContainer);

        const trigger = document.getElementById("autoluxChatTrigger");
        const tooltip = document.getElementById("autoluxChatTooltip");
        const windowEl = document.getElementById("autoluxChatWindow");
        const closeBtn = document.getElementById("chatCloseBtn");
        const clearBtn = document.getElementById("chatClearBtn");
        const input = document.getElementById("chatInput");
        const sendBtn = document.getElementById("chatSendBtn");
        const messagesContainer = document.getElementById("chatMessages");
        const chipsContainer = document.getElementById("chatChips");

        function toggleChat() {
            const isHidden = windowEl.classList.contains("hidden");
            if (isHidden) {
                windowEl.classList.remove("hidden");
                if (tooltip) tooltip.style.display = "none";
                document.getElementById("chatTriggerIcon").className = "fa-solid fa-xmark fa-xl";
                setTimeout(() => input.focus(), 250);
            } else {
                windowEl.classList.add("hidden");
                document.getElementById("chatTriggerIcon").className = "fa-solid fa-headset fa-xl";
            }
        }

        trigger.addEventListener("click", toggleChat);
        closeBtn.addEventListener("click", toggleChat);

        setTimeout(() => {
            if (tooltip) tooltip.style.display = "none";
        }, 8000);

        function handleUserSend(textToSend) {
            const text = (textToSend || input.value).trim();
            if (!text) return;

            renderUserMessage(text);
            input.value = "";

            showTypingIndicator();

            setTimeout(() => {
                removeTypingIndicator();
                const response = getBotResponse(text);
                renderBotMessage(response.text, response.car);
            }, 650);
        }

        sendBtn.addEventListener("click", () => handleUserSend());
        input.addEventListener("keydown", (e) => {
            if (e.key === "Enter") {
                e.preventDefault();
                handleUserSend();
            }
        });

        chipsContainer.addEventListener("click", (e) => {
            const chip = e.target.closest(".chat-chip");
            if (chip && chip.dataset.query) {
                handleUserSend(chip.dataset.query);
            }
        });

        clearBtn.addEventListener("click", () => {
            messagesContainer.innerHTML = `
                <div class="chat-msg bot">
                    <div class="chat-msg-avatar"><i class="fa-solid fa-shield-halved"></i></div>
                    <div class="chat-bubble">
                        Cuộc hội thoại đã được đặt lại. Quý khách cần Starline Motors hỗ trợ thông tin gì về <span class="autolux-car-count">${AUTOLUX_CARS.length}</span> mẫu xe chính hãng ạ?
                        <span class="chat-time">Vừa xong</span>
                    </div>
                </div>
            `;
        });

        function renderUserMessage(text) {
            const timeStr = new Date().toLocaleTimeString('vi-VN', { hour: '2-digit', minute: '2-digit' });
            const div = document.createElement("div");
            div.className = "chat-msg user";
            div.innerHTML = `
                <div class="chat-msg-avatar"><i class="fa-solid fa-user"></i></div>
                <div class="chat-bubble">
                    ${escapeHTML(text)}
                    <span class="chat-time">${timeStr}</span>
                </div>
            `;
            messagesContainer.appendChild(div);
            scrollToBottom();
        }

        function renderBotMessage(htmlText, carObj) {
            const timeStr = new Date().toLocaleTimeString('vi-VN', { hour: '2-digit', minute: '2-digit' });
            const div = document.createElement("div");
            div.className = "chat-msg bot";

            let carCardHTML = "";
            if (carObj) {
                const carImg = resolveImgPath(carObj.imageUrl);
                const isStaticHtml = window.location.hostname.includes("github.io")
                    || window.location.pathname.includes("/client/")
                    || window.location.pathname.endsWith(".html")
                    || window.location.protocol === "file:";
                let detailHref = isStaticHtml ? `detail.html?id=${carObj.id}` : `./car-detail?id=${carObj.id}`;
                carCardHTML = `
                    <div class="chat-car-card">
                        <img src="${carImg}" alt="${carObj.name}" class="chat-car-img" onerror="this.src='./assets/images/car-1.jpg'">
                        <div class="chat-car-body">
                            <div class="chat-car-name">${carObj.name}</div>
                            <div class="chat-car-price">${formatVND(carObj.price)}</div>
                            <div class="chat-car-specs">
                                <span><i class="fa-solid fa-horse-head text-warning"></i> ${carObj.power}</span>
                                <span><i class="fa-solid fa-stopwatch text-primary"></i> ${carObj.acceleration}</span>
                            </div>
                            <div class="chat-car-actions">
                                <a href="${detailHref}" class="chat-btn-action outline" target="_self">
                                    <i class="fa-solid fa-circle-info"></i> Chi Tiết
                                </a>
                                <a href="#booking" class="chat-btn-action gold" onclick="window.AutoLuxSelectBookingCar && window.AutoLuxSelectBookingCar(${carObj.id})">
                                    <i class="fa-solid fa-key"></i> Lái Thử
                                </a>
                            </div>
                        </div>
                    </div>
                `;
            }

            div.innerHTML = `
                <div class="chat-msg-avatar"><i class="fa-solid fa-shield-halved"></i></div>
                <div class="chat-bubble">
                    ${htmlText}
                    ${carCardHTML}
                    <span class="chat-time">${timeStr}</span>
                </div>
            `;
            messagesContainer.appendChild(div);
            scrollToBottom();
        }

        function showTypingIndicator() {
            const div = document.createElement("div");
            div.id = "chatTypingIndicator";
            div.className = "chat-msg bot";
            div.innerHTML = `
                <div class="chat-msg-avatar"><i class="fa-solid fa-shield-halved"></i></div>
                <div class="chat-bubble chat-typing">
                    <span></span><span></span><span></span>
                </div>
            `;
            messagesContainer.appendChild(div);
            scrollToBottom();
        }

        function removeTypingIndicator() {
            const el = document.getElementById("chatTypingIndicator");
            if (el) el.remove();
        }

        function scrollToBottom() {
            messagesContainer.scrollTop = messagesContainer.scrollHeight;
        }

        function escapeHTML(str) {
            const p = document.createElement("p");
            p.appendChild(document.createTextNode(str));
            return p.innerHTML;
        }
    }

    window.AutoLuxSelectBookingCar = function (carId) {
        const select = document.getElementById("bookingCarSelect");
        if (select) {
            select.value = carId;
        }
        const win = document.getElementById("autoluxChatWindow");
        if (win) win.classList.add("hidden");
        const triggerIcon = document.getElementById("chatTriggerIcon");
        if (triggerIcon) triggerIcon.className = "fa-solid fa-headset fa-xl";
    };

    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", initChatbotUI);
    } else {
        initChatbotUI();
    }
})();
