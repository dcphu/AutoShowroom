package controller;

import data.dao.BookingDao;
import data.dao.CarDao;
import data.dao.CategoryDao;
import data.dao.Database;
import data.utils.Constants;
import model.BookingRequest;
import model.Car;
import model.Category;
import model.ContactMessage;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet quản trị showroom - Quản lý kho xe (CRUD), lịch hẹn lái thử và phản hồi tư vấn
 * @author Phu
 */
@WebServlet(name = "AdminServlet", urlPatterns = {"/admin", "/admin/bookings", "/admin/cars"})
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // Kiểm tra quyền nội bộ: Ngăn chặn gõ trực tiếp link admin, đẩy về trang chủ showroom nếu chưa đăng nhập
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("adminUser") == null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        CarDao carDao = Database.getCarDao();
        BookingDao bookingDao = Database.getBookingDao();
        CategoryDao categoryDao = Database.getCategoryDao();

        // Xử lý tìm kiếm và phân trang kho xe (đồng bộ 4 tiêu chí với trang Home: từ khóa, phân khúc, thương hiệu, khoảng giá)
        String carKeyword = request.getParameter("carKeyword");
        String carCategory = request.getParameter("carCategory");
        String carBrand = request.getParameter("carBrand");
        String carPriceRange = request.getParameter("carPriceRange");

        if (carKeyword == null) carKeyword = "";
        if (carCategory == null || carCategory.trim().isEmpty()) carCategory = "all";
        if (carBrand == null || carBrand.trim().isEmpty()) carBrand = "all";
        if (carPriceRange == null || carPriceRange.trim().isEmpty()) carPriceRange = "all";

        int carPage = 1;
        int carPageSize = Constants.ADMIN_PAGE_SIZE;
        String carPageParam = request.getParameter("carPage");
        if (carPageParam != null && !carPageParam.trim().isEmpty()) {
            try {
                carPage = Integer.parseInt(carPageParam.trim());
                if (carPage < 1) carPage = 1;
            } catch (Exception ignored) {}
        }

        int totalCars = carDao.countFilter(carCategory, carBrand, carKeyword, carPriceRange);
        int totalCarPages = (int) Math.ceil((double) totalCars / carPageSize);
        if (totalCarPages < 1) totalCarPages = 1;
        if (carPage > totalCarPages) carPage = totalCarPages;

        List<Car> cars = carDao.filterPaged(carCategory, carBrand, carKeyword, carPriceRange, carPage, carPageSize);
        List<Category> categories = categoryDao.findAll();
        List<String> brands = carDao.getBrands();
        List<BookingRequest> bookings = bookingDao.findAllBookings();
        List<ContactMessage> contacts = bookingDao.findAllContacts();

        // Thống kê trạng thái
        long pendingBookings = bookings.stream().filter(b -> "Chờ xác nhận".equalsIgnoreCase(b.getStatus())).count();
        long confirmedBookings = bookings.stream().filter(b -> "Đã xác nhận".equalsIgnoreCase(b.getStatus())).count();
        long pendingContacts = contacts.stream().filter(c -> "Chưa phản hồi".equalsIgnoreCase(c.getStatus())).count();

        request.setAttribute("cars", cars);
        request.setAttribute("categories", categories);
        request.setAttribute("brands", brands);
        request.setAttribute("totalCars", totalCars);
        request.setAttribute("currentCarPage", carPage);
        request.setAttribute("totalCarPages", totalCarPages);
        request.setAttribute("carPageSize", carPageSize);
        request.setAttribute("carKeyword", carKeyword);
        request.setAttribute("carCategory", carCategory);
        request.setAttribute("carBrand", carBrand);
        request.setAttribute("carPriceRange", carPriceRange);
        request.setAttribute("bookings", bookings);
        request.setAttribute("contacts", contacts);
        request.setAttribute("totalBookings", bookings.size());
        request.setAttribute("pendingBookings", pendingBookings);
        request.setAttribute("confirmedBookings", confirmedBookings);
        request.setAttribute("totalContacts", contacts.size());
        request.setAttribute("pendingContacts", pendingContacts);

        // Flash Toast message
        if (session.getAttribute("toastMessage") != null) {
            request.setAttribute("toastMessage", session.getAttribute("toastMessage"));
            request.setAttribute("toastType", session.getAttribute("toastType"));
            session.removeAttribute("toastMessage");
            session.removeAttribute("toastType");
        }

        request.getRequestDispatcher("/views/admin.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("adminUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");
        CarDao carDao = Database.getCarDao();
        BookingDao bookingDao = Database.getBookingDao();

        if ("addCar".equalsIgnoreCase(action)) {
            // Thêm xe mới vào Database
            try {
                String name = request.getParameter("name");
                String brand = request.getParameter("brand");
                String category = request.getParameter("category");
                long price = Long.parseLong(request.getParameter("price").replaceAll("[^0-9]", ""));
                long originalPrice = 0;
                try {
                    String opStr = request.getParameter("originalPrice");
                    if (opStr != null && !opStr.trim().isEmpty()) {
                        originalPrice = Long.parseLong(opStr.replaceAll("[^0-9]", ""));
                    }
                } catch (Exception ignored) {}
                String engine = request.getParameter("engine");
                String power = request.getParameter("power");
                String acceleration = request.getParameter("acceleration");
                String transmission = request.getParameter("transmission");
                String topSpeed = request.getParameter("topSpeed");
                String rangeOrFuel = request.getParameter("rangeOrFuel");
                String imageUrl = request.getParameter("imageUrl");
                if (imageUrl == null || imageUrl.trim().isEmpty()) {
                    imageUrl = "assets/images/car-1.jpg";
                }
                String badge = request.getParameter("badge");
                String description = request.getParameter("description");
                boolean isFeatured = "true".equalsIgnoreCase(request.getParameter("isFeatured"))
                        || "on".equalsIgnoreCase(request.getParameter("isFeatured"));

                Car newCar = new Car(0, name, brand, category, price, originalPrice,
                        engine, power, acceleration, transmission, topSpeed, rangeOrFuel,
                        imageUrl, badge, description, isFeatured);

                boolean ok = carDao.insert(newCar);
                if (ok) {
                    session.setAttribute("toastMessage", "Đã thêm thành công xe mới: " + name);
                    session.setAttribute("toastType", "success");
                } else {
                    session.setAttribute("toastMessage", "Lỗi: Không thể lưu xe vào cơ sở dữ liệu!");
                    session.setAttribute("toastType", "danger");
                }
            } catch (Exception e) {
                session.setAttribute("toastMessage", "Lỗi nhập liệu xe: " + e.getMessage());
                session.setAttribute("toastType", "danger");
            }
            response.sendRedirect(request.getContextPath() + "/admin#carsSection");
            return;

        } else if ("editCar".equalsIgnoreCase(action)) {
            // Cập nhật thông tin xe
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                String brand = request.getParameter("brand");
                String category = request.getParameter("category");
                long price = Long.parseLong(request.getParameter("price").replaceAll("[^0-9]", ""));
                long originalPrice = 0;
                try {
                    String opStr = request.getParameter("originalPrice");
                    if (opStr != null && !opStr.trim().isEmpty()) {
                        originalPrice = Long.parseLong(opStr.replaceAll("[^0-9]", ""));
                    }
                } catch (Exception ignored) {}
                String engine = request.getParameter("engine");
                String power = request.getParameter("power");
                String acceleration = request.getParameter("acceleration");
                String transmission = request.getParameter("transmission");
                String topSpeed = request.getParameter("topSpeed");
                String rangeOrFuel = request.getParameter("rangeOrFuel");
                String imageUrl = request.getParameter("imageUrl");
                if (imageUrl == null || imageUrl.trim().isEmpty()) {
                    imageUrl = "assets/images/car-1.jpg";
                }
                String badge = request.getParameter("badge");
                String description = request.getParameter("description");
                boolean isFeatured = "true".equalsIgnoreCase(request.getParameter("isFeatured"))
                        || "on".equalsIgnoreCase(request.getParameter("isFeatured"));

                Car updatedCar = new Car(id, name, brand, category, price, originalPrice,
                        engine, power, acceleration, transmission, topSpeed, rangeOrFuel,
                        imageUrl, badge, description, isFeatured);

                boolean ok = carDao.update(updatedCar);
                if (ok) {
                    session.setAttribute("toastMessage", "Đã cập nhật thông tin xe #" + id + " (" + name + ") thành công!");
                    session.setAttribute("toastType", "success");
                } else {
                    session.setAttribute("toastMessage", "Lỗi cập nhật thông tin xe!");
                    session.setAttribute("toastType", "danger");
                }
            } catch (Exception e) {
                session.setAttribute("toastMessage", "Lỗi cập nhật xe: " + e.getMessage());
                session.setAttribute("toastType", "danger");
            }
            response.sendRedirect(request.getContextPath() + "/admin#carsSection");
            return;

        } else if ("deleteCar".equalsIgnoreCase(action)) {
            // Xóa xe khỏi database
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                boolean ok = carDao.delete(id);
                if (ok) {
                    session.setAttribute("toastMessage", "Đã xóa xe #" + id + " thành công!");
                    session.setAttribute("toastType", "success");
                } else {
                    session.setAttribute("toastMessage", "Lỗi: Không thể xóa xe #" + id);
                    session.setAttribute("toastType", "danger");
                }
            } catch (Exception e) {
                session.setAttribute("toastMessage", "Lỗi xóa xe: " + e.getMessage());
                session.setAttribute("toastType", "danger");
            }
            response.sendRedirect(request.getContextPath() + "/admin#carsSection");
            return;

        } else if ("updateStatus".equalsIgnoreCase(action)) {
            // Xử lý đổi trạng thái lái thử: Chờ xác nhận -> Đã xác nhận -> Hoàn tất -> Đã hủy
            String bookingIdStr = request.getParameter("bookingId");
            String newStatus = request.getParameter("newStatus");
            try {
                int bookingId = Integer.parseInt(bookingIdStr);
                bookingDao.updateBookingStatus(bookingId, newStatus);
                session.setAttribute("toastMessage", "Đã cập nhật đơn lái thử #" + bookingId + " sang trạng thái: " + newStatus);
                session.setAttribute("toastType", "success");
            } catch (Exception e) {
                session.setAttribute("toastMessage", "Lỗi cập nhật trạng thái!");
                session.setAttribute("toastType", "danger");
            }
            response.sendRedirect(request.getContextPath() + "/admin#bookingsSection");
            return;

        } else if ("replyContact".equalsIgnoreCase(action)) {
            // Xử lý gửi câu trả lời tư vấn cho khách hàng
            String contactIdStr = request.getParameter("contactId");
            String replyMessage = request.getParameter("replyMessage");
            String staffName = (String) session.getAttribute("adminUser");
            if (staffName == null || staffName.trim().isEmpty()) {
                staffName = "Chuyên viên tư vấn AutoLux";
            }

            try {
                if (contactIdStr != null && !contactIdStr.trim().isEmpty()) {
                    int contactId = Integer.parseInt(contactIdStr.trim());
                    String trimmedMsg = (replyMessage != null) ? replyMessage.trim() : "";
                    if (!trimmedMsg.isEmpty()) {
                        bookingDao.replyContact(contactId, trimmedMsg, staffName);
                        session.setAttribute("toastMessage", "Đã lưu và gửi phản hồi tư vấn cho yêu cầu #" + contactId + "!");
                        session.setAttribute("toastType", "success");
                    } else {
                        session.setAttribute("toastMessage", "Vui lòng nhập nội dung tư vấn trước khi gửi!");
                        session.setAttribute("toastType", "warning");
                    }
                }
            } catch (Exception e) {
                session.setAttribute("toastMessage", "Lỗi gửi phản hồi tư vấn: " + e.getMessage());
                session.setAttribute("toastType", "danger");
            }
            response.sendRedirect(request.getContextPath() + "/admin#contactsTable");
            return;
        }

        doGet(request, response);
    }
}
