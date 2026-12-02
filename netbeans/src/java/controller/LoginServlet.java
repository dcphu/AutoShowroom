package controller;

import data.driver.MySQLDriver;
import data.utils.Constants;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet xử lý đăng nhập khu vực quản trị nội bộ dành riêng cho nhân viên showroom.
 * Xác thực tài khoản trực tiếp từ bảng `users` trong MySQL (hỗ trợ cả SHA-256 hash).
 * @author Phu
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("adminUser") != null) {
            response.sendRedirect(request.getContextPath() + "/admin");
            return;
        }

        request.getRequestDispatcher("/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Vui lòng nhập đầy đủ tài khoản và mật khẩu.");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
            return;
        }

        String cleanUser = username.trim();
        String cleanPass = password.trim();
        String hashedPass = sha256(cleanPass);

        boolean isValidAdmin = false;
        String displayName = "Quản Trị Viên Showroom";
        String role = "ADMIN";

        try (Connection con = MySQLDriver.getConnection()) {
            if (con != null) {
                String sql = "SELECT full_name, role, password FROM users WHERE LOWER(username) = LOWER(?) AND status = 'ACTIVE' LIMIT 1";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, cleanUser);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            String dbPass = rs.getString("password");
                            if (dbPass != null && dbPass.equalsIgnoreCase(hashedPass)) {
                                isValidAdmin = true;
                                String fn = rs.getString("full_name");
                                if (fn != null && !fn.trim().isEmpty()) {
                                    displayName = fn.trim();
                                }
                                String r = rs.getString("role");
                                if (r != null && !r.trim().isEmpty()) {
                                    role = r.trim();
                                }
                            }
                        }
                    }
                }
            } else {
                // Chỉ fallback sang Constants khi MySQL offline
                isValidAdmin = Constants.ADMIN_USER.equalsIgnoreCase(cleanUser)
                        && Constants.ADMIN_PASS.equals(cleanPass);
            }
        } catch (Exception ex) {
            System.err.println("[LoginServlet] Lỗi xác thực MySQL: " + ex.getMessage());
            isValidAdmin = Constants.ADMIN_USER.equalsIgnoreCase(cleanUser)
                    && Constants.ADMIN_PASS.equals(cleanPass);
        }

        if (isValidAdmin) {
            HttpSession oldSession = request.getSession(false);
            if (oldSession != null) {
                oldSession.invalidate();
            }
            HttpSession session = request.getSession(true);
            session.setAttribute("adminUser", displayName);
            session.setAttribute("adminRole", role);
            session.setAttribute("toastMessage", "Đăng nhập thành công! Chào mừng " + displayName + ".");
            session.setAttribute("toastType", "success");
            response.sendRedirect(request.getContextPath() + "/admin");
        } else {
            request.setAttribute("errorMessage", "Tài khoản hoặc mật khẩu không chính xác! Vui lòng thử lại.");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
        }
    }

    private String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }
}
