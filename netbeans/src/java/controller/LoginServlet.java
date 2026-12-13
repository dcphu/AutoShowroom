package controller;

import data.driver.MySQLDriver;
import data.utils.WebUtils;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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

        boolean isValidAdmin = false;
        boolean dbUnavailable = false;
        String displayName = "Quản Trị Viên Showroom";
        String role = "ADMIN";

        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                dbUnavailable = true;
            } else {
                String sql = "SELECT full_name, role, password FROM users WHERE LOWER(username) = LOWER(?) AND status = 'ACTIVE' LIMIT 1";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, cleanUser);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            String dbPass = rs.getString("password");
                            if (WebUtils.verifyPassword(cleanPass, dbPass)) {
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
            }
        } catch (Exception ex) {
            System.err.println("[LoginServlet] Lỗi xác thực MySQL: " + ex.getMessage());
            dbUnavailable = true;
        }

        if (dbUnavailable) {
            request.setAttribute("errorMessage", "Không thể kết nối cơ sở dữ liệu MySQL! Vui lòng kiểm tra dịch vụ MySQL và thử lại.");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
            return;
        }

        if (isValidAdmin) {
            HttpSession oldSession = request.getSession(false);
            if (oldSession != null) {
                oldSession.invalidate();
            }
            HttpSession session = request.getSession(true);
            session.setAttribute("adminUser", displayName);
            session.setAttribute("adminRole", role);
            session.setAttribute("csrfToken", WebUtils.generateCsrfToken());
            session.setAttribute("toastMessage", "Đăng nhập thành công! Chào mừng " + displayName + ".");
            session.setAttribute("toastType", "success");
            response.sendRedirect(request.getContextPath() + "/admin");
        } else {
            request.setAttribute("errorMessage", "Tài khoản hoặc mật khẩu không chính xác! Vui lòng thử lại.");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
        }
    }
}
