<%@page contentType="text/html" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thông Báo Hệ Thống | STARLINE MOTORS</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
    <link rel="stylesheet" href="./assets/vendor/bootstrap/css/bootstrap.min.css">
    <link rel="stylesheet" href="./assets/css/style.css?v=3">
</head>

<body class="bg-light d-flex align-items-center justify-content-center min-vh-100 p-4">
    <div class="bg-white border rounded-4 p-5 text-center shadow-sm" style="max-width: 480px; width: 100%;">
        <div class="brand-icon mx-auto mb-3"><i class="fa-solid fa-shield-halved"></i></div>
        <h3 class="fw-bold text-dark mb-2">Đã xảy ra sự cố tạm thời</h3>
        <p class="text-secondary small mb-4">
            Hệ thống đang gặp lỗi trong quá trình xử lý yêu cầu. Vui lòng thử tải lại hoặc quay về trang chủ Showroom.
        </p>
        <a href="${pageContext.request.contextPath}/home" class="btn-gold">
            Quay về Trang Chủ
        </a>
    </div>
</body>

</html>
