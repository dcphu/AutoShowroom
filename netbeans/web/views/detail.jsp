<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${car != null ? fn:escapeXml(car.name) : 'Chi Tiết Xe'} | STARLINE MOTORS</title>

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
    <link rel="stylesheet" href="./assets/vendor/bootstrap/css/bootstrap.min.css">
    <link rel="stylesheet" href="./assets/css/style.css?v=3">
</head>
<body class="bg-light">

    <jsp:include page="header.jsp" />

    <div class="bg-white border-bottom py-3">
        <div class="container">
            <nav aria-label="breadcrumb">
                <ol class="breadcrumb mb-0 small">
                    <li class="breadcrumb-item">
                        <a href="./home" class="text-decoration-none text-muted">
                            <i class="fa-solid fa-house me-1"></i> Trang Chủ
                        </a>
                    </li>
                    <li class="breadcrumb-item">
                        <a href="./home#collection" class="text-decoration-none text-muted">Bộ Sưu Tập Xe</a>
                    </li>
                    <li class="breadcrumb-item active text-dark fw-bold" aria-current="page"><c:out value="${car.name}" /></li>
                </ol>
            </nav>
        </div>
    </div>

    <main class="py-5" style="background: radial-gradient(circle at 10% 20%, rgba(217, 119, 6, 0.05) 0%, transparent 40%), #f8fafc;">
        <div class="container">
            <div class="row g-5">
                <div class="col-lg-7">
                    <div class="position-sticky" style="top: 100px;">
                        <div class="bg-white p-3 rounded-4 border shadow-sm mb-3">
                            <div class="position-relative rounded-3 overflow-hidden" style="height: 440px;">
                                <img src="${fn:escapeXml(car.imageUrl.startsWith('http') ? car.imageUrl : pageContext.request.contextPath.concat('/').concat(car.imageUrl))}" alt="${fn:escapeXml(car.name)}" class="w-100 h-100 object-fit-cover" id="mainCarDetailImg">
                                <c:if test="${not empty car.badge}">
                                    <span class="position-absolute top-0 start-0 m-3 badge bg-warning text-dark fs-6 px-3 py-2 fw-bold shadow-sm">
                                        <i class="fa-solid fa-crown me-1"></i> <c:out value="${car.badge}" />
                                    </span>
                                </c:if>
                                <span class="position-absolute top-0 end-0 m-3 badge bg-dark bg-opacity-75 text-white fs-6 px-3 py-2 fw-semibold">
                                    <c:out value="${car.brand}" />
                                </span>
                            </div>
                        </div>

                        <div class="row g-2" id="carAngleGallery">
                            <div class="col-3">
                                <button type="button"
                                    class="btn p-0 w-100 bg-white border border-2 border-warning rounded-3 overflow-hidden shadow-sm angle-thumb-btn"
                                    onclick="switchCarAngle(this)"
                                    data-img="${car.imageUrl.startsWith('http') ? car.imageUrl : pageContext.request.contextPath.concat('/').concat(car.imageUrl)}">
                                    <img src="${car.imageUrl.startsWith('http') ? car.imageUrl : pageContext.request.contextPath.concat('/').concat(car.imageUrl)}"
                                        alt="${car.name} - Góc 1" class="w-100 object-fit-cover d-block" style="height: 82px;">
                                </button>
                            </div>
                            <c:forEach items="${car.galleryImages}" var="gImg" varStatus="st">
                                <c:if test="${st.index < 3}">
                                    <div class="col-3">
                                        <button type="button"
                                            class="btn p-0 w-100 bg-white border border-2 border-light rounded-3 overflow-hidden shadow-sm angle-thumb-btn"
                                            onclick="switchCarAngle(this)"
                                            data-img="${gImg.startsWith('http') ? gImg : pageContext.request.contextPath.concat('/').concat(gImg)}">
                                            <img src="${gImg.startsWith('http') ? gImg : pageContext.request.contextPath.concat('/').concat(gImg)}"
                                                alt="${car.name} - Góc ${st.count + 1}" class="w-100 object-fit-cover d-block" style="height: 82px;">
                                        </button>
                                    </div>
                                </c:if>
                            </c:forEach>
                        </div>
                    </div>
                </div>

                <div class="col-lg-5">
                    <div class="bg-white p-4 p-md-5 rounded-4 border shadow-sm">
                        <span class="badge bg-warning-subtle text-warning-emphasis border border-warning-subtle px-3 py-1 rounded-pill fw-bold mb-2 text-uppercase">
                            <c:out value="${car.category}" /> • <c:out value="${car.brand}" />
                        </span>
                        <h2 class="fw-bold text-dark mb-3 text-break" style="word-break: break-word; line-height: 1.25;"><c:out value="${car.name}" /></h2>

                        <div class="p-3 p-md-4 rounded-3 my-3" style="background: #eff6ff; border: 1.5px solid #bfdbfe;">
                            <span class="text-muted small d-block mb-1">Giá niêm yết chính hãng (đã gồm VAT):</span>
                            <div class="d-flex flex-wrap align-items-baseline gap-2 gap-md-3">
                                <span class="fw-bold text-warning-emphasis text-nowrap" style="font-size: clamp(1.6rem, 2.5vw, 2.2rem); letter-spacing: -0.5px;">
                                    ${car.formattedPrice}
                                </span>
                                <c:if test="${not empty car.formattedOriginalPrice}">
                                    <span class="text-muted text-decoration-line-through text-nowrap small">
                                        ${car.formattedOriginalPrice}
                                    </span>
                                </c:if>
                            </div>
                            <div class="text-success small fw-semibold mt-2 d-flex align-items-center gap-1">
                                <i class="fa-solid fa-circle-check"></i> Sẵn sàng bàn giao ngay trong ngày tại Showroom
                            </div>
                        </div>

                        <div class="mb-4">
                            <h6 class="fw-bold text-dark mb-2">Đặc Quyền Dòng Xe:</h6>
                            <p class="text-secondary small leading-relaxed"><c:out value="${car.description}" /></p>
                        </div>

                        <div class="mb-4">
                            <h6 class="fw-bold text-dark mb-3 border-bottom pb-2">
                                <i class="fa-solid fa-microchip text-primary me-2"></i> Bảng Thông Số Kỹ Thuật Chi Tiết
                            </h6>
                            <ul class="list-group list-group-flush small">
                                <li class="list-group-item d-flex justify-content-between align-items-start px-0 py-2">
                                    <span class="text-muted text-nowrap">Động cơ:</span>
                                    <strong class="text-dark text-end ms-3"><c:out value="${car.engine}" /></strong>
                                </li>
                                <li class="list-group-item d-flex justify-content-between align-items-start px-0 py-2">
                                    <span class="text-muted text-nowrap">Công suất tối đa:</span>
                                    <strong class="text-warning-emphasis text-end ms-3"><c:out value="${car.power}" /></strong>
                                </li>
                                <li class="list-group-item d-flex justify-content-between align-items-start px-0 py-2">
                                    <span class="text-muted text-nowrap">Tăng tốc 0-100 km/h:</span>
                                    <strong class="text-primary text-end ms-3"><c:out value="${car.acceleration}" /></strong>
                                </li>
                                <li class="list-group-item d-flex justify-content-between align-items-start px-0 py-2">
                                    <span class="text-muted text-nowrap">Hộp số:</span>
                                    <strong class="text-dark text-end ms-3"><c:out value="${car.transmission}" /></strong>
                                </li>
                                <li class="list-group-item d-flex justify-content-between align-items-start px-0 py-2">
                                    <span class="text-muted text-nowrap">Tốc độ tối đa:</span>
                                    <strong class="text-dark text-end ms-3"><c:out value="${car.topSpeed}" /></strong>
                                </li>
                                <li class="list-group-item d-flex justify-content-between align-items-start px-0 py-2">
                                    <span class="text-muted text-nowrap">Nhiên liệu / Pin:</span>
                                    <strong class="text-dark text-end ms-3"><c:out value="${car.rangeOrFuel}" /></strong>
                                </li>
                            </ul>
                        </div>

                        <div class="d-grid gap-2">
                            <a href="./home?bookCarId=${car.id}#booking" class="btn btn-gold py-3 fw-bold justify-content-center text-center shadow-sm">
                                <i class="fa-solid fa-key me-2"></i> Đăng Ký Lái Thử Mẫu Xe Này
                            </a>
                            <a href="tel:1900888999" class="btn btn-gold py-3 fw-bold justify-content-center text-center shadow-sm">
                                <i class="fa-solid fa-phone me-2"></i> Gọi Hotline Tư Vấn: 1900 888 999
                            </a>
                        </div>
                    </div>
                </div>
            </div>

            <div class="mt-5 pt-4 border-top">
                <div class="d-flex justify-content-between align-items-center mb-4">
                    <div>
                        <span class="text-warning text-uppercase fw-bold small">GỢI Ý TƯƠNG TỰ</span>
                        <h3 class="fw-bold text-dark mt-1 mb-0">Các Dòng Xe Khác Cùng Showroom</h3>
                    </div>
                    <a href="./home#collection" class="btn btn-outline-primary btn-sm rounded-pill px-3">
                        Xem tất cả xe <i class="fa-solid fa-arrow-right ms-1"></i>
                    </a>
                </div>

                <div class="row g-4">
                    <c:forEach items="${relatedCars}" var="rel">
                        <div class="col-md-4">
                            <div class="car-card shadow-sm h-100">
                                <div class="car-thumb-wrap">
                                    <img src="${fn:escapeXml(rel.imageUrl.startsWith('http') ? rel.imageUrl : pageContext.request.contextPath.concat('/').concat(rel.imageUrl))}" alt="${fn:escapeXml(rel.name)}" class="car-thumb">
                                    <c:if test="${not empty rel.badge}">
                                        <span class="car-badge"><c:out value="${rel.badge}" /></span>
                                    </c:if>
                                </div>
                                <div class="car-body">
                                    <div class="car-brand"><c:out value="${rel.brand}" /></div>
                                    <h5 class="car-title"><c:out value="${rel.name}" /></h5>
                                    <div class="car-price-row mt-auto">
                                        <div class="car-price">${rel.formattedPrice}</div>
                                    </div>
                                    <div class="d-flex gap-2 mt-2">
                                        <a href="./car-detail?id=${rel.id}" class="btn btn-outline-gold btn-sm w-50 text-center">
                                            <i class="fa-solid fa-circle-info me-1"></i> Chi tiết
                                        </a>
                                        <a href="./home?bookCarId=${rel.id}#booking" class="btn btn-gold btn-sm w-50 justify-content-center text-center">
                                            <i class="fa-solid fa-key me-1"></i> Lái thử
                                        </a>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </div>
        </div>
    </main>

    <jsp:include page="footer.jsp" />

    <script src="./assets/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
    <script>
        function switchCarAngle(btn) {
            const mainImg = document.getElementById('mainCarDetailImg');
            const newSrc = btn.getAttribute('data-img');
            if (mainImg && newSrc) {
                mainImg.src = newSrc;
            }
            document.querySelectorAll('#carAngleGallery .angle-thumb-btn').forEach(el => {
                el.classList.remove('border-warning');
                el.classList.add('border-light');
            });
            btn.classList.remove('border-light');
            btn.classList.add('border-warning');
        }
    </script>
</body>
</html>
