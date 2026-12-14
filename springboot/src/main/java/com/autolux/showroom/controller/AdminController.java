package com.autolux.showroom.controller;

import com.autolux.showroom.entity.*;
import com.autolux.showroom.service.EmailService;
import com.autolux.showroom.service.ShowroomService;
import com.autolux.showroom.service.WebSecurityUtils;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminController {

    private final ShowroomService showroomService;
    private final EmailService emailService;

    @Value("${autolux.admin-page-size:10}")
    private int adminPageSize;

    public AdminController(ShowroomService showroomService, EmailService emailService) {
        this.showroomService = showroomService;
        this.emailService = emailService;
    }

    @GetMapping({"/admin", "/admin/bookings", "/admin/cars"})
    public String adminDashboard(
            @RequestParam(defaultValue = "") String carKeyword,
            @RequestParam(defaultValue = "all") String carCategory,
            @RequestParam(defaultValue = "1") int carPage,
            HttpSession session,
            Model model) {

        if (session.getAttribute("adminUser") == null) {
            return "redirect:/home";
        }

        if (session.getAttribute("csrfToken") == null) {
            session.setAttribute("csrfToken", WebSecurityUtils.generateCsrfToken());
        }

        String cleanCat = (carCategory == null || carCategory.isBlank()) ? "all" : carCategory.trim();
        Page<Car> pagedCars = showroomService.filterCarsPaged(cleanCat, carKeyword, Math.max(1, carPage), adminPageSize);
        int totalCarPages = Math.max(1, pagedCars.getTotalPages());
        int currentCarPage = Math.min(Math.max(1, carPage), totalCarPages);

        List<Category> categories = showroomService.findAllCategories();
        List<String> brands = showroomService.findDistinctBrands();
        List<BookingRequest> bookings = showroomService.findAllBookings();
        List<ContactMessage> contacts = showroomService.findAllContacts();

        long pendingBookings = bookings.stream().filter(b -> "Chờ xác nhận".equalsIgnoreCase(b.getStatus())).count();
        long confirmedBookings = bookings.stream().filter(b -> "Đã xác nhận".equalsIgnoreCase(b.getStatus())).count();
        long pendingContacts = contacts.stream().filter(c -> "Chưa phản hồi".equalsIgnoreCase(c.getStatus())).count();

        model.addAttribute("cars", pagedCars.getContent());
        model.addAttribute("categories", categories);
        model.addAttribute("brands", brands);
        model.addAttribute("totalCars", pagedCars.getTotalElements());
        model.addAttribute("currentCarPage", currentCarPage);
        model.addAttribute("totalCarPages", totalCarPages);
        model.addAttribute("carPageSize", adminPageSize);
        model.addAttribute("carKeyword", carKeyword);
        model.addAttribute("carCategory", cleanCat);
        model.addAttribute("bookings", bookings);
        model.addAttribute("contacts", contacts);
        model.addAttribute("totalBookings", bookings.size());
        model.addAttribute("pendingBookings", pendingBookings);
        model.addAttribute("confirmedBookings", confirmedBookings);
        model.addAttribute("totalContacts", contacts.size());
        model.addAttribute("pendingContacts", pendingContacts);

        return "admin";
    }

    @PostMapping({"/admin", "/admin/bookings", "/admin/cars"})
    public String adminAction(
            @RequestParam(required = false) String action,
            @RequestParam(required = false) String csrfToken,
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String price,
            @RequestParam(required = false) String originalPrice,
            @RequestParam(required = false) String engine,
            @RequestParam(required = false) String power,
            @RequestParam(required = false) String acceleration,
            @RequestParam(required = false) String transmission,
            @RequestParam(required = false) String topSpeed,
            @RequestParam(required = false) String rangeOrFuel,
            @RequestParam(required = false) String imageUrl,
            @RequestParam(required = false) String badge,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String isFeatured,
            @RequestParam(required = false) String galleryImage1,
            @RequestParam(required = false) String galleryImage2,
            @RequestParam(required = false) String galleryImage3,
            @RequestParam(required = false) Integer bookingId,
            @RequestParam(required = false) String newStatus,
            @RequestParam(required = false) Integer contactId,
            @RequestParam(required = false) String replyMessage,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (session.getAttribute("adminUser") == null) {
            return "redirect:/login";
        }

        String sessionCsrf = (String) session.getAttribute("csrfToken");
        if (sessionCsrf == null || csrfToken == null || !WebSecurityUtils.constantTimeEquals(sessionCsrf, csrfToken)) {
            redirectAttributes.addFlashAttribute("toastMessage",
                    "Phiên làm việc không hợp lệ hoặc hết hạn (CSRF). Vui lòng tải lại trang và thử lại!");
            redirectAttributes.addFlashAttribute("toastType", "danger");
            return "redirect:/admin";
        }

        List<String> gallery = collectGallery(galleryImage1, galleryImage2, galleryImage3);

        if ("addCar".equalsIgnoreCase(action)) {
            try {
                Car car = buildCarFromParams(null, name, brand, category, price, originalPrice,
                        engine, power, acceleration, transmission, topSpeed, rangeOrFuel,
                        imageUrl, badge, description, isFeatured);
                showroomService.saveCar(car, gallery);
                redirectAttributes.addFlashAttribute("toastMessage", "Đã thêm thành công xe mới: " + name);
                redirectAttributes.addFlashAttribute("toastType", "success");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("toastMessage", "Lỗi nhập liệu xe: " + e.getMessage());
                redirectAttributes.addFlashAttribute("toastType", "danger");
            }
            return "redirect:/admin#carsSection";
        }

        if ("editCar".equalsIgnoreCase(action)) {
            try {
                if (id == null || id <= 0) {
                    throw new IllegalArgumentException("Mã xe không hợp lệ");
                }
                Car existing = showroomService.findCarWithGallery(id);
                if (existing == null) {
                    throw new IllegalArgumentException("Không tìm thấy xe #" + id);
                }
                Car updated = buildCarFromParams(id, name, brand, category, price, originalPrice,
                        engine, power, acceleration, transmission, topSpeed, rangeOrFuel,
                        imageUrl, badge, description, isFeatured);
                updated.setCreatedAt(existing.getCreatedAt());
                showroomService.saveCar(updated, gallery);
                redirectAttributes.addFlashAttribute("toastMessage", "Đã cập nhật thông tin xe #" + id + " (" + name + ") thành công!");
                redirectAttributes.addFlashAttribute("toastType", "success");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("toastMessage", "Lỗi cập nhật xe: " + e.getMessage());
                redirectAttributes.addFlashAttribute("toastType", "danger");
            }
            return "redirect:/admin#carsSection";
        }

        if ("deleteCar".equalsIgnoreCase(action)) {
            if (id != null && showroomService.deleteCar(id)) {
                redirectAttributes.addFlashAttribute("toastMessage", "Đã xóa xe #" + id + " thành công!");
                redirectAttributes.addFlashAttribute("toastType", "success");
            } else {
                redirectAttributes.addFlashAttribute("toastMessage", "Lỗi: Không thể xóa xe #" + id);
                redirectAttributes.addFlashAttribute("toastType", "danger");
            }
            return "redirect:/admin#carsSection";
        }

        if ("updateStatus".equalsIgnoreCase(action)) {
            String cleanStatus = (newStatus == null) ? "" : newStatus.trim();
            BookingRequest booking = (bookingId != null) ? showroomService.findBooking(bookingId) : null;
            if (booking == null) {
                redirectAttributes.addFlashAttribute("toastMessage", "Không tìm thấy đơn lái thử #" + bookingId + "!");
                redirectAttributes.addFlashAttribute("toastType", "danger");
            } else if (cleanStatus.isEmpty()) {
                redirectAttributes.addFlashAttribute("toastMessage", "Trạng thái lịch hẹn không hợp lệ!");
                redirectAttributes.addFlashAttribute("toastType", "warning");
            } else {
                showroomService.updateBookingStatus(bookingId, cleanStatus);
                EmailService.SendResult mailResult = emailService.sendBookingStatusEmail(booking, cleanStatus);
                addMailToast(redirectAttributes,
                        "Đã cập nhật đơn lái thử #" + bookingId + " sang trạng thái: " + cleanStatus + ".",
                        booking.getEmail(), mailResult);
            }
            return "redirect:/admin#bookingsSection";
        }

        if ("replyContact".equalsIgnoreCase(action)) {
            String trimmedMsg = (replyMessage == null) ? "" : replyMessage.trim();
            if (trimmedMsg.isEmpty()) {
                redirectAttributes.addFlashAttribute("toastMessage", "Vui lòng nhập nội dung tư vấn trước khi gửi!");
                redirectAttributes.addFlashAttribute("toastType", "warning");
                return "redirect:/admin#contactsTable";
            }
            ContactMessage contact = (contactId != null) ? showroomService.findContact(contactId) : null;
            if (contact == null) {
                redirectAttributes.addFlashAttribute("toastMessage", "Không tìm thấy yêu cầu tư vấn #" + contactId + "!");
                redirectAttributes.addFlashAttribute("toastType", "danger");
            } else {
                String staffName = (String) session.getAttribute("adminUser");
                if (staffName == null || staffName.isBlank()) {
                    staffName = "Chuyên viên tư vấn Starline Motors";
                }
                showroomService.replyContact(contactId, trimmedMsg, staffName);
                EmailService.SendResult mailResult = emailService.sendContactReplyEmail(contact, trimmedMsg, staffName);
                addMailToast(redirectAttributes,
                        "Đã lưu phản hồi tư vấn cho yêu cầu #" + contactId + ".",
                        contact.getEmail(), mailResult);
            }
            return "redirect:/admin#contactsTable";
        }

        return "redirect:/admin";
    }

    private Car buildCarFromParams(Integer id, String name, String brand, String category,
                                   String priceStr, String originalPriceStr, String engine,
                                   String power, String acceleration, String transmission,
                                   String topSpeed, String rangeOrFuel, String imageUrl,
                                   String badge, String description, String isFeatured) {
        if (name == null || name.isBlank() || brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Vui lòng nhập đầy đủ tên xe và hãng xe");
        }
        String priceDigits = (priceStr != null ? priceStr : "").replaceAll("[^0-9]", "");
        if (priceDigits.isEmpty()) {
            throw new IllegalArgumentException("Giá bán không hợp lệ");
        }
        long parsedPrice = Long.parseLong(priceDigits);
        long parsedOrigPrice = 0L;
        if (originalPriceStr != null && !originalPriceStr.isBlank()) {
            String digits = originalPriceStr.replaceAll("[^0-9]", "");
            if (!digits.isEmpty()) {
                parsedOrigPrice = Long.parseLong(digits);
            }
        }
        String finalImg = (imageUrl == null || imageUrl.isBlank()) ? "assets/images/car-1.jpg" : imageUrl.trim();
        boolean featured = "true".equalsIgnoreCase(isFeatured) || "on".equalsIgnoreCase(isFeatured);

        Car car = new Car(
                name.trim(),
                brand.trim(),
                (category != null && !category.isBlank()) ? category.trim() : "sedan",
                parsedPrice,
                parsedOrigPrice,
                engine, power, acceleration, transmission, topSpeed, rangeOrFuel,
                finalImg, badge, description, featured
        );
        car.setId(id);
        return car;
    }

    private List<String> collectGallery(String g1, String g2, String g3) {
        List<String> list = new ArrayList<>();
        for (String g : new String[]{g1, g2, g3}) {
            if (g != null && !g.isBlank()) {
                list.add(g.trim());
            }
        }
        return list;
    }

    private void addMailToast(RedirectAttributes redirectAttributes, String baseMessage,
                              String recipientEmail, EmailService.SendResult mailResult) {
        if (mailResult != null && mailResult.sent) {
            redirectAttributes.addFlashAttribute("toastMessage",
                    baseMessage + " Đã gửi email thông báo tới " + recipientEmail + ".");
            redirectAttributes.addFlashAttribute("toastType", "success");
        } else {
            String reason = (mailResult != null && mailResult.errorMessage != null)
                    ? mailResult.errorMessage
                    : "Không thể gửi email";
            redirectAttributes.addFlashAttribute("toastMessage",
                    baseMessage + " (Chưa gửi email: " + reason + ")");
            redirectAttributes.addFlashAttribute("toastType", "warning");
        }
    }
}
