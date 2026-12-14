package com.autolux.showroom.controller;

import com.autolux.showroom.entity.BookingRequest;
import com.autolux.showroom.entity.ContactMessage;
import com.autolux.showroom.service.ShowroomService;
import jakarta.servlet.http.HttpServletRequest;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CustomerFormController {

    private static final String PHONE_REGEX = "^0[0-9]{9}$";
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    private final ShowroomService showroomService;

    public CustomerFormController(ShowroomService showroomService) {
        this.showroomService = showroomService;
    }

    @GetMapping("/booking")
    public String bookingPageRedirect() {
        return "redirect:/home#booking";
    }

    @PostMapping("/booking")
    public Object submitBooking(
            @RequestParam(required = false) String fullName,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String email,
            @RequestParam(defaultValue = "0") int carId,
            @RequestParam(required = false) String bookingDate,
            @RequestParam(required = false) String bookingTime,
            @RequestParam(required = false) String locationType,
            @RequestParam(required = false) String notes,
            @RequestParam(required = false) String ajax,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes) {

        boolean isAjax = isAjaxRequest(request, ajax);

        if (fullName == null || fullName.isBlank() || phone == null || phone.isBlank()) {
            return errorResponse(isAjax, "Vui lòng nhập họ tên và số điện thoại!", "/home#booking", redirectAttributes);
        }

        String cleanPhone = phone.trim().replaceAll("\\s+", "");
        if (!cleanPhone.matches(PHONE_REGEX)) {
            return errorResponse(isAjax,
                    "Số điện thoại không hợp lệ! Vui lòng nhập đúng 10 số bắt đầu bằng số 0 (Ví dụ: 0905123456).",
                    "/home#booking", redirectAttributes);
        }

        String cleanEmail = (email == null) ? "" : email.trim();
        if (cleanEmail.isEmpty() || !cleanEmail.matches(EMAIL_REGEX)) {
            return errorResponse(isAjax,
                    "Vui lòng nhập Email hợp lệ (Ví dụ: example@gmail.com) để nhận thông báo từ showroom!",
                    "/home#booking", redirectAttributes);
        }

        BookingRequest saved = showroomService.addBooking(
                fullName.trim(), cleanPhone, cleanEmail, carId,
                bookingDate, bookingTime, locationType, notes);

        String successMsg = "Đăng ký lái thử thành công! Chuyên viên Starline Motors sẽ liên hệ anh/chị "
                + saved.getFullName() + " trong vòng 15 phút.";

        if (isAjax) {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("status", "success");
            body.put("message", successMsg);
            body.put("bookingId", saved.getId());
            return ResponseEntity.ok(body);
        }

        redirectAttributes.addFlashAttribute("toastMessage", successMsg);
        redirectAttributes.addFlashAttribute("toastType", "success");
        return "redirect:/home#booking";
    }

    @GetMapping("/contact")
    public String contactPageRedirect() {
        return "redirect:/home#contact";
    }

    @PostMapping("/contact")
    public Object submitContact(
            @RequestParam(required = false) String fullName,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String subject,
            @RequestParam(required = false) String message,
            @RequestParam(required = false) String ajax,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes) {

        boolean isAjax = isAjaxRequest(request, ajax);

        if (fullName == null || fullName.isBlank() || phone == null || phone.isBlank()) {
            return errorResponse(isAjax, "Vui lòng điền họ tên và số điện thoại liên hệ!", "/home#contact", redirectAttributes);
        }

        String cleanPhone = phone.trim().replaceAll("\\s+", "");
        if (!cleanPhone.matches(PHONE_REGEX)) {
            return errorResponse(isAjax,
                    "Số điện thoại không hợp lệ! Vui lòng nhập đúng 10 số bắt đầu bằng số 0 (Ví dụ: 0905123456).",
                    "/home#contact", redirectAttributes);
        }

        String cleanEmail = (email == null) ? "" : email.trim();
        if (cleanEmail.isEmpty() || !cleanEmail.matches(EMAIL_REGEX)) {
            return errorResponse(isAjax,
                    "Vui lòng nhập Email hợp lệ (Ví dụ: example@gmail.com) để nhận phản hồi từ chuyên viên!",
                    "/home#contact", redirectAttributes);
        }

        ContactMessage saved = showroomService.addContact(fullName.trim(), cleanPhone, cleanEmail, subject, message);
        String ajaxMsg = "Cảm ơn " + saved.getFullName() + "! Chúng tôi đã nhận được thông điệp và sẽ phản hồi sớm nhất.";

        if (isAjax) {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("status", "success");
            body.put("message", ajaxMsg);
            body.put("contactId", saved.getId());
            return ResponseEntity.ok(body);
        }

        redirectAttributes.addFlashAttribute("toastMessage",
                "Cảm ơn " + saved.getFullName() + "! Thông điệp của bạn đã được gửi thành công.");
        redirectAttributes.addFlashAttribute("toastType", "success");
        return "redirect:/home#contact";
    }

    private boolean isAjaxRequest(HttpServletRequest request, String ajaxParam) {
        return "XMLHttpRequest".equalsIgnoreCase(request.getHeader("X-Requested-With"))
                || "true".equalsIgnoreCase(ajaxParam);
    }

    private Object errorResponse(boolean isAjax, String message, String redirectUrl, RedirectAttributes redirectAttributes) {
        if (isAjax) {
            return ResponseEntity.ok(Map.of("status", "error", "message", message));
        }
        redirectAttributes.addFlashAttribute("toastMessage", message);
        redirectAttributes.addFlashAttribute("toastType", "danger");
        return "redirect:" + redirectUrl;
    }
}
