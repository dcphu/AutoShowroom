package data.driver;

import data.utils.Constants;
import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLDriver {

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(Constants.DB_URL, Constants.USER, Constants.PASS);
        } catch (Exception ex) {
            System.err.println("[MySQLDriver] Thông báo: Chưa kết nối MySQL Server (" + ex.getMessage() + "). Hệ thống sẽ dùng dữ liệu bộ nhớ dự phòng.");
            return null;
        }
    }
}
