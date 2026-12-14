package com.autolux.showroom.controller;

import com.autolux.showroom.entity.UserAccount;
import com.autolux.showroom.repository.UserRepository;
import com.autolux.showroom.service.WebSecurityUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/login")
    public String loginForm(HttpSession session) {
        if (session.getAttribute("adminUser") != null) {
            return "redirect:/admin";
        }
        return "login";
    }

    @PostMapping("/login")
    public String loginSubmit(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String password,
            HttpServletRequest request,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (username == null || password == null || username.isBlank() || password.isBlank()) {
            model.addAttribute("errorMessage", "Vui lòng nhập đầy đủ tài khoản và mật khẩu.");
            return "login";
        }

        Optional<UserAccount> userOpt = userRepository.findFirstByUsernameIgnoreCaseAndStatus(username.trim(), "ACTIVE");
        if (userOpt.isPresent() && WebSecurityUtils.verifyPassword(password.trim(), userOpt.get().getPassword())) {
            UserAccount account = userOpt.get();
            String displayName = (account.getFullName() != null && !account.getFullName().isBlank())
                    ? account.getFullName().trim()
                    : "Quản Trị Viên Showroom";
            String role = (account.getRole() != null && !account.getRole().isBlank())
                    ? account.getRole().trim()
                    : "ADMIN";

            HttpSession oldSession = request.getSession(false);
            if (oldSession != null) {
                oldSession.invalidate();
            }
            HttpSession newSession = request.getSession(true);
            newSession.setAttribute("adminUser", displayName);
            newSession.setAttribute("adminRole", role);
            newSession.setAttribute("csrfToken", WebSecurityUtils.generateCsrfToken());

            redirectAttributes.addFlashAttribute("toastMessage", "Đăng nhập thành công! Chào mừng " + displayName + ".");
            redirectAttributes.addFlashAttribute("toastType", "success");
            return "redirect:/admin";
        }

        model.addAttribute("errorMessage", "Tài khoản hoặc mật khẩu không chính xác! Vui lòng thử lại.");
        return "login";
    }

    @RequestMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/home";
    }
}
