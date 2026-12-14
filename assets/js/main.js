document.addEventListener('DOMContentLoaded', function () {
    initNavbarScroll();
    initLoanCalculator();
    initQuickBookingAction();
    initBookingFormAjax();
    initContactFormAjax();
    initCategoryPills();
    initStaffSecretShortcut();
});

function initNavbarScroll() {
    const navbar = document.querySelector('.navbar-luxury');
    if (!navbar) return;

    window.addEventListener('scroll', () => {
        if (window.scrollY > 50) {
            navbar.classList.add('scrolled');
        } else {
            navbar.classList.remove('scrolled');
        }
    });
}

function initLoanCalculator() {
    const carSelect = document.getElementById('calcCarSelect');
    const downPaymentRange = document.getElementById('calcDownPaymentRange');
    const downPaymentText = document.getElementById('calcDownPaymentText');
    const loanTermSelect = document.getElementById('calcLoanTerm');
    const interestRateInput = document.getElementById('calcInterestRate');

    const outDownPayment = document.getElementById('outDownPayment');
    const outLoanAmount = document.getElementById('outLoanAmount');
    const outMonthlyPay = document.getElementById('outMonthlyPay');
    const outTotalInterest = document.getElementById('outTotalInterest');

    if (!carSelect || !downPaymentRange) return;

    function calculate() {
        const carPrice = parseFloat(carSelect.value) || 0;
        const downPercent = parseFloat(downPaymentRange.value) || 20;
        const loanMonths = parseInt(loanTermSelect.value) || 60;
        const annualRate = parseFloat(interestRateInput.value) || 7.5;

        downPaymentText.innerText = downPercent + '%';

        const downPaymentAmount = carPrice * (downPercent / 100);
        const loanAmount = carPrice - downPaymentAmount;

        const monthlyRate = (annualRate / 100) / 12;

        let monthlyPayment = 0;
        let totalInterest = 0;

        if (loanAmount > 0 && monthlyRate > 0) {
            monthlyPayment = loanAmount * (monthlyRate * Math.pow(1 + monthlyRate, loanMonths)) / (Math.pow(1 + monthlyRate, loanMonths) - 1);
            totalInterest = (monthlyPayment * loanMonths) - loanAmount;
        } else if (loanAmount > 0 && monthlyRate === 0) {
            monthlyPayment = loanAmount / loanMonths;
        }

        if (outDownPayment) outDownPayment.innerText = formatVND(downPaymentAmount);
        if (outLoanAmount) outLoanAmount.innerText = formatVND(loanAmount);
        if (outMonthlyPay) outMonthlyPay.innerText = formatVND(monthlyPayment);
        if (outTotalInterest) outTotalInterest.innerText = formatVND(totalInterest);
    }

    carSelect.addEventListener('change', calculate);
    downPaymentRange.addEventListener('input', calculate);
    loanTermSelect.addEventListener('change', calculate);
    interestRateInput.addEventListener('input', calculate);

    calculate();
}

function formatVND(amount) {
    return new Intl.NumberFormat('vi-VN', {
        style: 'currency',
        currency: 'VND',
        maximumFractionDigits: 0
    }).format(Math.round(amount));
}

function initQuickBookingAction() {
    const carSelect = document.getElementById('bookingCarSelect');
    const urlParams = new URLSearchParams(window.location.search);
    const bookCarId = urlParams.get('bookCarId');
    if (carSelect && bookCarId) {
        carSelect.value = bookCarId;
    }

    const quickBookBtns = document.querySelectorAll('.btn-quick-book');
    quickBookBtns.forEach(btn => {
        btn.addEventListener('click', function (e) {
            e.preventDefault();
            const carId = this.getAttribute('data-car-id');
            if (carSelect && carId) {
                carSelect.value = carId;
            }
            const bookingSec = document.getElementById('booking');
            if (bookingSec) {
                bookingSec.scrollIntoView({ behavior: 'smooth' });
            }
        });
    });
}

function initBookingFormAjax() {
    const form = document.getElementById('bookingForm');
    if (!form) return;

    form.addEventListener('submit', function (e) {
        e.preventDefault();

        const phoneInput = form.querySelector('input[name="phone"]');
        const emailInput = form.querySelector('input[name="email"]');
        const phone = phoneInput ? phoneInput.value.trim().replace(/\s+/g, '') : '';
        const email = emailInput ? emailInput.value.trim() : '';

        if (!/^0\d{9}$/.test(phone)) {
            showToast('Số điện thoại không hợp lệ! Vui lòng nhập đúng 10 số bắt đầu bằng số 0 (Ví dụ: 0905123456).', 'danger');
            if (phoneInput) phoneInput.focus();
            return;
        }

        if (!email || !/^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/.test(email)) {
            showToast('Vui lòng nhập Email hợp lệ (Ví dụ: example@gmail.com) để nhận thông báo từ showroom!', 'danger');
            if (emailInput) emailInput.focus();
            return;
        }

        const submitBtn = form.querySelector('button[type="submit"]');
        const originalBtnText = submitBtn.innerHTML;
        submitBtn.disabled = true;
        submitBtn.innerHTML = '<span class="spinner-border spinner-border-sm me-2"></span>Đang xử lý...';

        const formData = new FormData(form);
        const params = new URLSearchParams(formData);
        params.append('ajax', 'true');

        fetch(form.action, {
            method: 'POST',
            body: params,
            headers: {
                'X-Requested-With': 'XMLHttpRequest',
                'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8'
            }
        })
        .then(res => res.json())
        .then(data => {
            submitBtn.disabled = false;
            submitBtn.innerHTML = originalBtnText;

            if (data.status === 'success') {
                showToast(data.message, 'success');
                form.reset();
            } else {
                showToast(data.message || 'Có lỗi xảy ra, vui lòng thử lại!', 'danger');
            }
        })
        .catch(err => {
            form.submit();
        });
    });
}

function initContactFormAjax() {
    const form = document.getElementById('contactForm');
    if (!form) return;

    form.addEventListener('submit', function (e) {
        e.preventDefault();

        const phoneInput = form.querySelector('input[name="phone"]');
        const emailInput = form.querySelector('input[name="email"]');
        const phone = phoneInput ? phoneInput.value.trim().replace(/\s+/g, '') : '';
        const email = emailInput ? emailInput.value.trim() : '';

        if (!/^0\d{9}$/.test(phone)) {
            showToast('Số điện thoại không hợp lệ! Vui lòng nhập đúng 10 số bắt đầu bằng số 0 (Ví dụ: 0905123456).', 'danger');
            if (phoneInput) phoneInput.focus();
            return;
        }

        if (!email || !/^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/.test(email)) {
            showToast('Vui lòng nhập Email hợp lệ (Ví dụ: example@gmail.com) để nhận thông báo từ showroom!', 'danger');
            if (emailInput) emailInput.focus();
            return;
        }

        const submitBtn = form.querySelector('button[type="submit"]');
        const originalBtnText = submitBtn.innerHTML;
        submitBtn.disabled = true;
        submitBtn.innerHTML = '<span class="spinner-border spinner-border-sm me-2"></span>Đang gửi tin...';

        const formData = new FormData(form);
        const params = new URLSearchParams(formData);
        params.append('ajax', 'true');

        fetch(form.action, {
            method: 'POST',
            body: params,
            headers: {
                'X-Requested-With': 'XMLHttpRequest',
                'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8'
            }
        })
        .then(res => res.json())
        .then(data => {
            submitBtn.disabled = false;
            submitBtn.innerHTML = originalBtnText;

            if (data.status === 'success') {
                showToast(data.message, 'success');
                form.reset();
            } else {
                showToast(data.message || 'Có lỗi xảy ra, vui lòng thử lại!', 'danger');
            }
        })
        .catch(err => {
            form.submit();
        });
    });
}

function initCategoryPills() {
    const pills = document.querySelectorAll('.category-pill');
    pills.forEach(pill => {
        pill.addEventListener('click', function () {
            pills.forEach(p => p.classList.remove('active'));
            this.classList.add('active');
        });
    });
}

function initStaffSecretShortcut() {
    function getLoginUrl() {
        const path = window.location.pathname;
        if (window.location.hostname.includes('github.io') || path.endsWith('.html')) {
            if (path.includes('/client/')) return '../admin/login.html';
            return './admin/login.html';
        }
        const slashIdx = path.indexOf('/', 1);
        const ctx = (slashIdx > 0) ? path.substring(0, slashIdx) : path;
        return (ctx === '/' || !ctx) ? '/login' : ctx + '/login';
    }

    document.addEventListener('keydown', function (e) {
        if (e.ctrlKey && e.shiftKey && (e.key === 'A' || e.key === 'a')) {
            e.preventDefault();
            window.location.href = getLoginUrl();
        }
    });

    const logo = document.getElementById('brandLogo');
    if (logo) {
        logo.addEventListener('dblclick', function (e) {
            e.preventDefault();
            window.location.href = getLoginUrl();
        });
    }
}

function showToast(message, type = 'success') {
    const container = document.getElementById('toastContainer');
    if (!container) return;

    const toast = document.createElement('div');
    toast.className = `toast-custom d-flex align-items-center justify-content-between border-${type === 'success' ? 'warning' : 'danger'}`;
    toast.innerHTML = `
        <div class="d-flex align-items-center gap-3">
            <i class="fa-solid ${type === 'success' ? 'fa-circle-check text-warning' : 'fa-circle-exclamation text-danger'} fa-lg"></i>
            <div>
                <strong class="d-block text-dark">${type === 'success' ? 'Thành công' : 'Thông báo'}</strong>
                <span class="text-secondary js-toast-msg" style="font-size:0.88rem;"></span>
            </div>
        </div>
        <button type="button" class="btn-close ms-3" aria-label="Close" onclick="this.parentElement.remove()"></button>
    `;
    const msgEl = toast.querySelector('.js-toast-msg');
    if (msgEl) msgEl.textContent = message;

    container.appendChild(toast);

    setTimeout(() => {
        toast.style.opacity = '0';
        toast.style.transition = 'opacity 0.5s ease';
        setTimeout(() => toast.remove(), 500);
    }, 6000);
}
