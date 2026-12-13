<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

<footer class="footer-luxury">
    <div class="container">
        <div class="row g-4 mb-5">
            <div class="col-lg-4">
                <div class="brand-logo mb-3">
                    <div class="brand-icon"><i class="fa-solid fa-shield-halved"></i></div>
                    <div class="text-white">AUTOLUX <span class="highlight">MOTORS</span></div>
                </div>
                <p class="text-white-50 small mb-4">
                    AutoLux Motors - Đơn vị tiên phong phân phối và cá nhân hóa xe thể thao, xe siêu sang và xe điện thông minh tại thị trường Việt Nam.
                </p>
                <div class="d-flex gap-2">
                    <a href="#" class="btn btn-outline-secondary btn-sm rounded-circle"><i class="fa-brands fa-facebook-f"></i></a>
                    <a href="#" class="btn btn-outline-secondary btn-sm rounded-circle"><i class="fa-brands fa-youtube"></i></a>
                    <a href="#" class="btn btn-outline-secondary btn-sm rounded-circle"><i class="fa-brands fa-tiktok"></i></a>
                    <a href="#" class="btn btn-outline-secondary btn-sm rounded-circle"><i class="fa-brands fa-instagram"></i></a>
                </div>
            </div>

            <div class="col-lg-2 col-6">
                <h6 class="text-white fw-bold mb-3">Thương Hiệu</h6>
                <a href="./search?keyword=Mercedes-Benz#collection" class="footer-link">Mercedes-Benz</a>
                <a href="./search?keyword=Porsche#collection" class="footer-link">Porsche Đức</a>
                <a href="./search?keyword=BMW#collection" class="footer-link">BMW M-Power</a>
                <a href="./search?keyword=Audi#collection" class="footer-link">Audi Quattro</a>
                <a href="./search?keyword=Rolls-Royce#collection" class="footer-link">Rolls-Royce</a>
            </div>

            <div class="col-lg-2 col-6">
                <h6 class="text-white fw-bold mb-3">Dịch Vụ</h6>
                <a href="./home#calculator" class="footer-link">Dự toán trả góp</a>
                <a href="./home#booking" class="footer-link">Đăng ký lái thử</a>
                <a href="./home#features" class="footer-link">Bảo dưỡng 5 sao</a>
                <a href="./home#features" class="footer-link">Cứu hộ giao thông</a>
            </div>

            <div class="col-lg-4">
                <h6 class="text-white fw-bold mb-3">Bản Tin Độc Quyền</h6>
                <p class="text-white-50 small mb-3">Đăng ký để nhận danh sách xe về sớm nhất và các chính sách ưu đãi hạn chế.</p>
                <form id="newsletterForm" class="input-group" onsubmit="return submitNewsletter(event)">
                    <input type="email" id="newsletterEmail" class="form-control filter-input" placeholder="Nhập địa chỉ email..." required>
                    <button class="btn btn-gold" type="submit">Đăng Ký</button>
                </form>
                <div id="newsletterFeedback" class="small mt-2 d-none"></div>
                <script>
                    function submitNewsletter(e) {
                        e.preventDefault();
                        var input = document.getElementById('newsletterEmail');
                        var feedback = document.getElementById('newsletterFeedback');
                        var email = input ? input.value.trim() : '';
                        if (!email || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
                            if (feedback) {
                                feedback.className = 'small mt-2 text-danger';
                                feedback.textContent = 'Vui lòng nhập địa chỉ email hợp lệ.';
                            }
                            return false;
                        }
                        if (typeof showToast === 'function') {
                            showToast('Đã đăng ký nhận bản tin độc quyền cho ' + email + '!', 'success');
                        }
                        if (feedback) {
                            feedback.className = 'small mt-2 text-success';
                            feedback.textContent = 'Đăng ký thành công cho ' + email + '.';
                        }
                        input.value = '';
                        return false;
                    }
                </script>
            </div>
        </div>

        <div class="pt-4 border-top border-white border-opacity-10 d-flex flex-wrap justify-content-between align-items-center text-white-50 small">
            <div>
                © 2026 AUTOLUX MOTORS VIETNAM. Tất cả các quyền được bảo lưu.
            </div>
            <div class="d-flex gap-4 mt-2 mt-md-0 align-items-center">
                <a href="#" class="text-white-50 text-decoration-none">Chính sách bảo mật</a>
                <a href="#" class="text-white-50 text-decoration-none">Điều khoản dịch vụ</a>
                <a href="./login" class="text-white-50 text-decoration-none small" style="opacity: 0.65;" title="Khu vực dành riêng cho nhân viên Showroom">
                    <i class="fa-solid fa-lock me-1"></i> Cổng nội bộ
                </a>
            </div>
        </div>
    </div>

    <link rel="stylesheet" href="./assets/css/chatbot.css">
    <script src="./assets/js/chatbot.js"></script>
</footer>
