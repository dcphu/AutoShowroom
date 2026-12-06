# 🚗 AutoLux Motors - Hệ Thống Showroom Xe Sang & Siêu Xe (Java Servlet MVC)

Dự án Website Showroom phân phối ô tô hạng sang, siêu xe thể thao và xe điện Flagship được xây dựng theo kiến trúc **DAO + MVC (Model - View - Controller)** chuẩn mực trên nền tảng **Java Servlet (Jakarta EE 10 / Apache Tomcat 10.1)** kết hợp **MySQL, JSP, JSTL, Bootstrap 5** và trợ lý ảo **AutoLux AI Concierge**.

---

## ✨ 1. Tính Năng Nổi Bật Đã Đồng Bộ Hoàn Chỉnh

- **Kho 32 Mẫu Xe Sang & Siêu Xe Tuyển Chọn**: Đồng bộ 100% giữa MySQL (`autoshowroom.sql`), hình ảnh thật (`car-1.jpg` → `car-32.jpg`), giao diện JSP, Chatbot AI và bản tĩnh GitHub Pages (`deploy/`).
- **Tìm Kiếm & Phân Trang Chuẩn MVC (`LIMIT / OFFSET`)**:
  - **Trang Khách Hàng (`/home`, `/search`)**: Tìm kiếm kết hợp từ khóa & danh mục phân khúc, hiển thị **6 xe/trang** (`Constants.PAGE_SIZE = 6`), ưu tiên xe mới nhập kho lên đầu (`ORDER BY id DESC`).
  - **Trang Quản Trị (`/admin`)**: Tìm kiếm theo tên xe, hãng, mã `#ID` và phân khúc; phân trang **10 xe/trang** (`Constants.ADMIN_PAGE_SIZE = 10`).
- **Quản Trị Toàn Diện (Full CRUD + Xử Lý Khách Hàng)**:
  - **Kho xe**: Thêm xe mới, chỉnh sửa thông số/giá bán, xóa xe trực tiếp vào MySQL.
  - **Lịch lái thử**: Theo dõi và chuyển trạng thái (`Chờ xác nhận` → `Đã xác nhận` → `Hoàn tất` / `Đã hủy`).
  - **Tư vấn khách hàng**: Phản hồi câu hỏi trực tiếp và lưu lịch sử người trả lời.
- **Bảo Mật Đăng Nhập SHA-256**:
  - Xác thực nhân viên nội bộ qua bảng `users` với mật khẩu băm **SHA-256** (`LoginServlet.java`).
  - Lối vào kín đáo: liên kết `🔒 Cổng nội bộ` dưới chân trang, nhấp đúp Logo hoặc phím tắt **`Ctrl + Shift + A`**.
  - Tài khoản quản trị mặc định: **`admin`** / **`admin123`**.
- **Trợ Lý Ảo AutoLux AI Concierge (`/api/cars`)**:
  - Tự động đồng bộ dữ liệu xe trực tiếp từ MySQL qua JSON API `CarApiServlet` (`/api/cars`), cam kết tư vấn đúng 100% dữ liệu thật trong kho.

---

## 🏛️ 2. Cấu Trúc Dự Án (Project Structure)

```text
AutoShowroom/
├── netbeans/                                   # Dự án Java Web chính thức (Apache NetBeans / Ant)
│   ├── src/java/
│   │   ├── controller/
│   │   │   ├── HomeServlet.java                # Điều phối trang chủ & phân trang 6 xe/trang
│   │   │   ├── SearchServlet.java              # Tìm kiếm & lọc xe theo từ khóa + danh mục
│   │   │   ├── CarDetailServlet.java           # Chi tiết thông số xe & gợi ý 3 xe cùng phân khúc
│   │   │   ├── CarApiServlet.java              # REST JSON API (/api/cars) cấp dữ liệu live cho Chatbot
│   │   │   ├── BookingServlet.java             # Xử lý đặt lịch lái thử (POST / AJAX JSON)
│   │   │   ├── ContactServlet.java             # Xử lý gửi câu hỏi tư vấn (POST / AJAX JSON)
│   │   │   ├── LoginServlet.java               # Đăng nhập quản trị xác thực SHA-256 từ bảng users
│   │   │   ├── LogoutServlet.java              # Đăng xuất & hủy Session an toàn
│   │   │   └── AdminServlet.java               # Quản trị CRUD kho xe, phân trang 10 xe, lịch hẹn & tư vấn
│   │   ├── data/
│   │   │   ├── utils/Constants.java            # Hằng số PAGE_SIZE, ADMIN_PAGE_SIZE, cấu hình JDBC MySQL
│   │   │   ├── utils/autoshowroom.sql          # Script khởi tạo 5 bảng chuẩn UTF8MB4 (32 xe + users SHA-256)
│   │   │   ├── driver/MySQLDriver.java         # Quản lý kết nối JDBC MySQL
│   │   │   ├── dao/                            # Interfaces: CarDao, CategoryDao, BookingDao, Database
│   │   │   └── impl/                           # Thực thi JDBC: CarImpl, CategoryImpl, BookingImpl
│   │   ├── filter/EncodingFilter.java          # Bộ lọc chuẩn hóa UTF-8 cho toàn bộ Request/Response
│   │   └── model/                              # POJOs: Car, Category, BookingRequest, ContactMessage
│   ├── web/
│   │   ├── assets/                             # CSS (style.css, chatbot.css), JS (main.js, chatbot.js), 32 ảnh xe
│   │   ├── views/                              # JSP: home, detail, login, admin, header, footer, error
│   │   └── WEB-INF/web.xml                     # Cấu hình Filter UTF-8, Session, Error Page
│   └── dist/AutoShowroom.war                   # Gói WAR đã biên dịch sẵn sàng chạy trên Tomcat 10.1
│
├── deploy/                                     # Bản tĩnh đồng bộ 100% phục vụ demo trên GitHub Pages
└── Dockerfile                                  # Cấu hình đóng gói Docker với Tomcat 10.1 + JDK 17
```

---

## 🚀 3. Hướng Dẫn Chạy Trên NetBeans & XAMPP

1. Khởi động **MySQL** trong XAMPP (cổng `3306`, user `root`, mật khẩu rỗng).
2. Nạp file `netbeans/src/java/data/utils/autoshowroom.sql` vào MySQL với bảng mã `utf8mb4`:
   ```bash
   mysql --default-character-set=utf8mb4 -u root < netbeans/src/java/data/utils/autoshowroom.sql
   ```
3. Mở project `netbeans` trong **Apache NetBeans** ➔ Nhấn **Clean and Build** rồi **Run (F6)**.
4. Truy cập:
   - Trang khách hàng: `http://localhost:8080/AutoShowroom/home`
   - Trang quản trị: `http://localhost:8080/AutoShowroom/login` (`admin` / `admin123`)
