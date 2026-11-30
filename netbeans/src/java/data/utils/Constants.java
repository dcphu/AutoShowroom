package data.utils;

/**
 * Lớp cấu hình hằng số kết nối Cơ sở dữ liệu và thông tin Showroom
 * 
 * @author Phu
 */
public class Constants {

    // Cấu hình phân trang: Số xe hiển thị trên 1 trang (đổi thành 6, 8, 9, 12 tùy ý)
    public static final int PAGE_SIZE = 6;
    public static final int ADMIN_PAGE_SIZE = 10; // Số xe mỗi trang trong bảng quản trị Admin

    // Cấu hình kết nối MySQL (Mặc định XAMPP: localhost, cổng 3306, user root, pass rỗng)
        public static final String DB_URL = "jdbc:mysql://localhost:3306/autoshowroom?useUnicode=true&characterEncoding=UTF-8";
        public static final String USER = "root";
        public static final String PASS = "";

        // Tài khoản quản trị nội bộ
        public static final String ADMIN_USER = "admin";
        public static final String ADMIN_PASS = "admin123";

        // Thông tin thương hiệu Showroom
        public static final String BRAND_NAME = "AUTOLUX MOTORS";
        public static final String HOTLINE = "1900 888 999";
        public static final String EMAIL = "contact@autolux.vn";
        public static final String ADDRESS_HN = "Tòa tháp Keangnam Landmark 72, Phạm Hùng, Hà Nội";
        public static final String ADDRESS_DN = "186 Nguyễn Văn Linh, Hải Châu, Đà Nẵng";
        public static final String ADDRESS_HCM = "KĐT Sala, Nguyễn Cơ Thạch, TP. Thủ Đức, TP. Hồ Chí Minh";
}