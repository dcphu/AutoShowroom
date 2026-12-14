# Starline Motors — Luxury Car Showroom (Spring Boot 3)

Ứng dụng web quản lý và trưng bày showroom ô tô hạng sang **STARLINE MOTORS**, được xây dựng trên nền tảng **Java 17** và **Spring Boot 3.3.5** (di trú và tái cấu trúc từ kiến trúc Java Servlet/JSP + JDBC DAO sang Spring MVC, Spring Data JPA và Thymeleaf).

---

## Công nghệ sử dụng

- **Backend:** Java 17, Spring Boot 3.3.5 (Spring Web / Embedded Tomcat 10.1, Spring Data JPA, Hibernate ORM 6.5, Spring Boot Mail)
- **Database:** MySQL (`mysql-connector-j`, HikariCP), H2 Database (in-memory `MODE=MySQL` dùng cho Integration Test)
- **Frontend:** Thymeleaf, HTML5, CSS3, JavaScript (Vanilla JS + AJAX), Bootstrap 5, Font Awesome 6.5.1
- **Bảo mật:** `HttpSession`, băm mật khẩu SHA-256 (hỗ trợ salt và so sánh constant-time), CSRF token cho các thao tác quản trị
- **Build & Test:** Apache Maven, JUnit 5, `@SpringBootTest`, `MockMvc`

---

## Tính năng chính

- **Trang chủ & Tìm kiếm (`/`, `/home`, `/search`):** Hiển thị bộ sưu tập xe, tìm kiếm theo từ khóa / hãng / mã `#ID`, lọc theo 5 phân khúc danh mục (`sedan`, `suv`, `sport`, `electric`, `luxury`) và phân trang phía server (`Page`/`Pageable`, 6 xe/trang).
- **Chi tiết xe (`/car-detail`, `/detail`):** Hiển thị thông số kỹ thuật, thư viện ảnh gallery (`car_images`) và gợi ý 3 mẫu xe liên quan.
- **Đặt lịch lái thử & Tư vấn (`/booking`, `/contact`):** Hỗ trợ gửi form truyền thống hoặc AJAX JSON, kiểm tra định dạng số điện thoại (`0[0-9]{9}`) và email.
- **REST API (`/api/cars`):** Cung cấp danh sách xe kèm ảnh gallery dạng JSON cho chatbot tư vấn (`chatbot.js`).
- **Trang quản trị (`/login`, `/admin`):**
  - Xác thực quản trị viên, bảo vệ biểu mẫu POST bằng CSRF token.
  - Quản lý CRUD kho xe & gallery ảnh (phân trang 10 xe/trang).
  - Cập nhật trạng thái lịch lái thử và phản hồi tin nhắn khách hàng kèm gửi HTML email thông báo qua SMTP (`JavaMailSenderImpl`).
- **Tự động khởi tạo dữ liệu (`DataInitializer`):** Khi database còn trống, tự tạo tài khoản quản trị, 5 danh mục, 32 mẫu xe cùng ảnh gallery, lịch hẹn và liên hệ mẫu.

---

## Cấu trúc thư mục

```text
springboot/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/autolux/showroom/
    │   │   ├── AutoShowroomApplication.java
    │   │   ├── config/          # DataInitializer (seed dữ liệu mẫu)
    │   │   ├── controller/      # HomeController, AuthController, AdminController, CustomerFormController, CarApiController
    │   │   ├── entity/          # Car, CarImage, Category, BookingRequest, ContactMessage, UserAccount
    │   │   ├── repository/      # Spring Data JPA repositories
    │   │   └── service/         # ShowroomService, EmailService, WebSecurityUtils
    │   └── resources/
    │       ├── application.properties
    │       ├── static/assets/   # CSS, JS, Bootstrap 5, hình ảnh xe
    │       └── templates/       # Giao diện Thymeleaf (home, detail, login, admin, error, fragments)
    └── test/
        ├── java/com/autolux/showroom/AutoShowroomIntegrationTest.java
        └── resources/application.properties
```

---

## Hướng dẫn chạy dự án

### 1. Yêu cầu môi trường
- **JDK 17** trở lên
- **Apache Maven** (hoặc dùng Maven đi kèm IDE như NetBeans / IntelliJ)
- **MySQL** (mặc định kết nối `localhost:3306`, user `root`, mật khẩu rỗng; có thể chỉnh trong `src/main/resources/application.properties`)

> Chuỗi JDBC đã bật `createDatabaseIfNotExist=true` và `spring.jpa.hibernate.ddl-auto=update`, nên khi chạy lần đầu trên MySQL trống, hệ thống sẽ tự tạo database `autoshowroom`, các bảng và nạp dữ liệu mẫu.

### 2. Chạy ứng dụng
```bash
mvn spring-boot:run
```
Hoặc đóng gói và chạy file JAR:
```bash
mvn clean package
java -jar target/autoshowroom-springboot-1.0.0.jar
```

Sau khi khởi động xong, trình duyệt mặc định sẽ tự mở (có thể tắt bằng `autolux.open-browser=false` trong `application.properties`):
- **Trang khách hàng:** `http://localhost:8080/`
- **Trang quản trị:** `http://localhost:8080/login`
  - Tài khoản demo mặc định: `admin` / `admin123`

### 3. Cấu hình gửi Email SMTP (tùy chọn)
Có thể cấu hình qua `src/main/resources/application.properties` (`spring.mail.username`, `spring.mail.password`), tạo file `~/.autolux-mail.properties` (`smtp.email`, `smtp.password`, `smtp.host`, `smtp.port`), hoặc đặt biến môi trường `AUTOLUX_SMTP_EMAIL`, `AUTOLUX_SMTP_PASSWORD`, `AUTOLUX_SMTP_HOST`, `AUTOLUX_SMTP_PORT`.

### 4. Chạy kiểm thử tự động
```bash
mvn test
```
Bộ test `AutoShowroomIntegrationTest` chạy độc lập trên H2 in-memory (`MODE=MySQL`), kiểm tra luồng trang chủ/tìm kiếm/chi tiết/`/api/cars`, validation đặt lịch & liên hệ, cũng như đăng nhập admin và bảo vệ CSRF.
