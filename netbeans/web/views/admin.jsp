<%@page contentType="text/html" pageEncoding="UTF-8" %>
    <%@taglib prefix="c" uri="jakarta.tags.core" %>
        <%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
            <%@taglib prefix="fn" uri="jakarta.tags.functions" %>

            <!DOCTYPE html>
            <html lang="vi">

            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>AutoLux Admin | Quản Lý Kho Xe & Lịch Hẹn Tư Vấn</title>
                <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
                <link rel="stylesheet" href="./assets/vendor/bootstrap/css/bootstrap.min.css">
                <link rel="stylesheet" href="./assets/css/style.css">
            </head>

            <body class="admin-light-body">

                <div id="toastContainer" class="toast-container-custom">
                    <c:if test="${not empty toastMessage}">
                        <div
                            class="toast-custom d-flex align-items-center justify-content-between border-${toastType == 'success' ? 'warning' : (toastType == 'warning' ? 'warning' : 'danger')}">
                            <div class="d-flex align-items-center gap-3">
                                <i
                                    class="fa-solid ${toastType == 'success' ? 'fa-circle-check text-success' : (toastType == 'warning' ? 'fa-triangle-exclamation text-warning' : 'fa-circle-exclamation text-danger')} fa-lg"></i>
                                <div>
                                    <strong class="d-block text-dark">${toastType == 'success' ? 'Thành công' :
                                        (toastType == 'warning' ? 'Cảnh báo' : 'Lỗi hệ thống')}</strong>
                                    <span class="text-secondary" style="font-size:0.9rem;"><c:out value="${toastMessage}" /></span>
                                </div>
                            </div>
                            <button type="button" class="btn-close ms-3" aria-label="Close"
                                onclick="this.parentElement.remove()"></button>
                        </div>
                    </c:if>
                </div>

                <nav class="navbar navbar-expand-lg admin-light-navbar sticky-top">
                    <div class="container-fluid px-4">
                        <a class="brand-logo text-decoration-none" href="./admin">
                            <div class="brand-icon"><i class="fa-solid fa-shield-halved"></i></div>
                            <div class="brand-text">AUTOLUX <span class="highlight">MOTORS</span></div>
                        </a>

                        <div class="d-flex align-items-center gap-3 ms-auto">
                            <div class="d-none d-md-flex align-items-center gap-2 pe-3 border-end border-slate-300">
                                <div class="staff-avatar">
                                    <i class="fa-solid fa-user-tie"></i>
                                </div>
                                <div>
                                    <span class="staff-name d-block"><c:out value="${sessionScope.adminUser != null ? sessionScope.adminUser : 'Quản Trị Viên'}" /></span>
                                    <span class="staff-status"><i
                                            class="fa-solid fa-circle fa-2xs text-success me-1"></i> Đang trực ca</span>
                                </div>
                            </div>

                            <a href="./home" target="_blank" class="btn btn-outline-dark btn-sm rounded-pill px-3">
                                <i class="fa-solid fa-arrow-up-right-from-square me-1"></i> Xem Showroom
                            </a>

                            <a href="./logout" class="btn btn-outline-danger btn-sm rounded-pill px-3">
                                <i class="fa-solid fa-power-off me-1"></i> Đăng Xuất
                            </a>
                        </div>
                    </div>
                </nav>

                <div class="container-fluid px-4 py-4">
                    <div class="admin-welcome-card mb-4 p-4 rounded-3">
                        <div class="d-flex flex-wrap justify-content-between align-items-center gap-3">
                            <div>
                                <span
                                    class="badge bg-primary bg-opacity-10 text-primary fw-bold mb-2 px-3 py-1 rounded-pill">
                                    <i class="fa-solid fa-shield-check me-1"></i> CỔNG ĐIỀU HÀNH NỘI BỘ
                                </span>
                                <h3 class="fw-bold text-dark mb-1">
                                    Hệ Thống Quản Lý Kho Xe & Điều Hành Showroom
                                </h3>
                                <p class="text-secondary mb-0">Thêm mới xe, cập nhật giá bán, quản lý lịch hẹn lái thử
                                    và phản hồi tư vấn trực tuyến.</p>
                            </div>
                            <div class="d-flex flex-wrap gap-2">
                                <a href="#carsSection" class="btn btn-dark btn-sm px-3 shadow-sm">
                                    <i class="fa-solid fa-warehouse me-1"></i> Kho Xe (${totalCars})
                                </a>
                                <a href="#bookingsSection" class="btn btn-outline-dark btn-sm px-3 shadow-sm">
                                    <i class="fa-solid fa-calendar-check me-1"></i> Đơn Lái Thử (${totalBookings})
                                </a>
                                <a href="#contactsTable" class="btn btn-primary btn-sm px-3 shadow-sm">
                                    <i class="fa-solid fa-comments me-1"></i> Tư Vấn (${pendingContacts})
                                </a>
                            </div>
                        </div>
                    </div>

                    <div class="row g-3 mb-4">
                        <div class="col-xl-3 col-md-6">
                            <div class="admin-stat-card border-primary-start">
                                <div class="stat-icon bg-blue-subtle text-primary">
                                    <i class="fa-solid fa-car-rear"></i>
                                </div>
                                <div>
                                    <span class="stat-label">Tổng Kho Xe Showroom</span>
                                    <h3 class="stat-value text-dark">${totalCars} <span
                                            class="fs-6 fw-normal text-muted">mẫu xe</span></h3>
                                </div>
                            </div>
                        </div>

                        <div class="col-xl-3 col-md-6">
                            <div class="admin-stat-card border-warning-start">
                                <div class="stat-icon bg-warning-subtle text-warning">
                                    <i class="fa-solid fa-clock-rotate-left"></i>
                                </div>
                                <div>
                                    <span class="stat-label text-warning-emphasis">Lái Thử Chờ Xác Nhận</span>
                                    <h3 class="stat-value text-warning-emphasis">${pendingBookings}</h3>
                                </div>
                            </div>
                        </div>

                        <div class="col-xl-3 col-md-6">
                            <div class="admin-stat-card border-success-start">
                                <div class="stat-icon bg-success-subtle text-success">
                                    <i class="fa-solid fa-circle-check"></i>
                                </div>
                                <div>
                                    <span class="stat-label text-success-emphasis">Lái Thử Đã Xác Nhận</span>
                                    <h3 class="stat-value text-success-emphasis">${confirmedBookings}</h3>
                                </div>
                            </div>
                        </div>

                        <div class="col-xl-3 col-md-6">
                            <div class="admin-stat-card border-danger-start">
                                <div class="stat-icon bg-danger-subtle text-danger">
                                    <i class="fa-solid fa-envelope-open-text"></i>
                                </div>
                                <div>
                                    <span class="stat-label text-danger-emphasis">Khách Chờ Tư Vấn</span>
                                    <h3 class="stat-value text-danger-emphasis">${pendingContacts}</h3>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="admin-card p-4 mb-4 shadow-sm" id="carsSection">
                        <div class="d-flex flex-wrap justify-content-between align-items-center mb-3 gap-3">
                            <div>
                                <h4 class="fw-bold text-dark mb-1">
                                    <i class="fa-solid fa-warehouse text-warning me-2"></i> Danh Mục Kho Xe Showroom
                                </h4>
                                <span class="text-secondary small">Quản lý toàn bộ xe hơi trong cơ sở dữ liệu. Xe mới
                                    nhập về sẽ tự động hiển thị lên trang đầu của khách.</span>
                            </div>
                            <div class="d-flex align-items-center gap-2">
                                <button type="button" class="btn btn-gold btn-sm px-3 shadow-sm fw-bold"
                                    data-bs-toggle="modal" data-bs-target="#addCarModal">
                                    <i class="fa-solid fa-plus-circle me-1"></i> Thêm Xe Mới Vào Kho
                                </button>
                                <span class="badge bg-light text-dark border px-3 py-2">
                                    Hiển thị <strong>${cars.size()} / ${totalCars}</strong> xe (Trang
                                    ${currentCarPage}/${totalCarPages})
                                </span>
                            </div>
                        </div>

                        <form action="./admin#carsSection" method="GET" class="p-3 mb-3 bg-light rounded-3 border">
                            <div class="row g-2 align-items-center">
                                <div class="col-lg-6 col-md-6">
                                    <div class="input-group input-group-sm">
                                        <span class="input-group-text bg-white"><i
                                                class="fa-solid fa-magnifying-glass text-warning"></i></span>
                                        <input type="text" name="carKeyword" value="${fn:escapeXml(carKeyword)}" class="form-control"
                                            placeholder="Nhập tên xe, hãng hoặc mã #ID (VD: AMG, Taycan, #15, Rolls-Royce...)">
                                    </div>
                                </div>
                                <div class="col-lg-4 col-md-4">
                                    <select name="carCategory" class="form-select form-select-sm">
                                        <option value="all">Tất cả danh mục</option>
                                        <c:forEach items="${categories}" var="cat">
                                            <option value="${fn:escapeXml(cat.slug)}" ${carCategory==cat.slug ? 'selected' : '' }><c:out value="${cat.name}" /></option>
                                        </c:forEach>
                                    </select>
                                </div>
                                <div class="col-lg-2 col-md-2 d-flex gap-1">
                                    <button type="submit" class="btn btn-warning btn-sm text-dark fw-bold w-100 text-nowrap">
                                        <i class="fa-solid fa-magnifying-glass me-1"></i> Tìm Kiếm
                                    </button>
                                    <c:if
                                        test="${not empty carKeyword || (carCategory != 'all' && not empty carCategory)}">
                                        <a href="./admin#carsSection" class="btn btn-outline-secondary btn-sm"
                                            title="Đặt lại bộ lọc">
                                            <i class="fa-solid fa-rotate-left"></i>
                                        </a>
                                    </c:if>
                                </div>
                            </div>
                        </form>

                        <div class="table-responsive">
                            <table class="table table-hover align-middle mb-0 admin-table">
                                <thead>
                                    <tr>
                                        <th style="width: 70px;">Mã Xe</th>
                                        <th style="width: 100px;">Hình Ảnh</th>
                                        <th>Tên Mẫu Xe & Hãng</th>
                                        <th>Phân Khúc / Tag</th>
                                        <th>Giá Bán Niêm Yết</th>
                                        <th>Động Cơ & Hộp Số</th>
                                        <th style="width: 110px;" class="text-center">Loại Xe</th>
                                        <th style="width: 170px;" class="text-center">Hành Động</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:if test="${empty cars}">
                                        <tr>
                                            <td colspan="8" class="text-center text-muted py-4">Kho xe hiện đang trống.
                                                Hãy bấm "Thêm Xe Mới Vào Kho".</td>
                                        </tr>
                                    </c:if>
                                    <c:forEach items="${cars}" var="car">
                                        <tr>
                                            <td class="fw-bold text-primary">#${car.id}</td>
                                            <td>
                                                <img src="${fn:escapeXml(car.imageUrl)}" alt="${fn:escapeXml(car.name)}"
                                                    class="rounded-2 border shadow-sm"
                                                    style="width: 85px; height: 55px; object-fit: cover;"
                                                    onerror="this.src='assets/images/car-1.jpg'">
                                            </td>
                                            <td>
                                                <strong class="text-dark d-block"><c:out value="${car.name}" /></strong>
                                                <small
                                                    class="badge bg-light text-secondary border mt-1"><c:out value="${car.brand}" /></small>
                                            </td>
                                            <td>
                                                <div class="d-flex flex-column align-items-start gap-1">
                                                    <span class="badge bg-primary-subtle text-primary text-uppercase"><c:out value="${car.category}" /></span>
                                                    <c:if test="${not empty car.badge}">
                                                        <span class="badge bg-warning-subtle text-warning-emphasis"><c:out value="${car.badge}" /></span>
                                                    </c:if>
                                                </div>
                                            </td>
                                            <td>
                                                <strong class="text-danger fs-6">${car.formattedPrice}</strong>
                                                <c:if test="${car.originalPrice > car.price}">
                                                    <small
                                                        class="text-decoration-line-through text-muted d-block">${car.formattedOriginalPrice}</small>
                                                </c:if>
                                            </td>
                                            <td>
                                                <div class="small fw-semibold text-dark"><i
                                                        class="fa-solid fa-gears text-muted me-1"></i><c:out value="${car.engine}" />
                                                </div>
                                                <div class="small text-muted"><i
                                                        class="fa-solid fa-sliders text-muted me-1"></i><c:out value="${car.transmission}" />
                                                </div>
                                            </td>
                                            <td class="text-center">
                                                <c:choose>
                                                    <c:when test="${car.featured}">
                                                        <span class="badge bg-warning text-dark fw-bold"><i
                                                                class="fa-solid fa-star me-1"></i> Nổi Bật</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-light text-muted border">Tiêu chuẩn</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td class="text-center">
                                                <div class="d-flex justify-content-center gap-1">
                                                    <button type="button" class="btn btn-outline-primary btn-sm px-2"
                                                        data-bs-toggle="modal" data-bs-target="#editCarModal${car.id}"
                                                        title="Chỉnh sửa thông số">
                                                        <i class="fa-solid fa-pen-to-square"></i> Sửa
                                                    </button>

                                                    <form action="./admin" method="POST"
                                                        data-car-id="${car.id}"
                                                        data-car-name="${fn:escapeXml(car.name)}"
                                                        onsubmit="return confirm('Bạn có chắc chắn muốn xóa mẫu xe: #' + this.dataset.carId + ' - ' + this.dataset.carName + '? Hành động này không thể hoàn tác!');"
                                                        class="d-inline">
                                                        <input type="hidden" name="csrfToken" value="${fn:escapeXml(sessionScope.csrfToken)}">
                                                        <input type="hidden" name="action" value="deleteCar">
                                                        <input type="hidden" name="id" value="${car.id}">
                                                        <button type="submit" class="btn btn-outline-danger btn-sm px-2"
                                                            title="Xóa xe khỏi kho">
                                                            <i class="fa-solid fa-trash-can"></i>
                                                        </button>
                                                    </form>
                                                </div>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>

                        <c:if test="${totalCarPages > 1}">
                            <div
                                class="d-flex flex-column flex-md-row justify-content-between align-items-center mt-3 pt-3 border-top gap-3">
                                <div class="text-secondary small">
                                    Đang xem trang <strong class="text-dark">${currentCarPage}</strong> / <strong
                                        class="text-dark">${totalCarPages}</strong> (Tổng ${totalCars} xe, mỗi trang
                                    ${carPageSize} xe)
                                </div>
                                <nav aria-label="Car pagination">
                                    <ul class="pagination pagination-sm pagination-luxury mb-0 gap-1">
                                        <li class="page-item ${currentCarPage <= 1 ? 'disabled' : ''}">
                                            <a class="page-link"
                                                href="./admin?carPage=${currentCarPage - 1}&carKeyword=${fn:escapeXml(carKeyword)}&carCategory=${fn:escapeXml(carCategory)}#carsSection">
                                                <i class="fa-solid fa-chevron-left me-1"></i> Trước
                                            </a>
                                        </li>

                                        <c:forEach begin="1" end="${totalCarPages}" var="p">
                                            <li class="page-item ${currentCarPage == p ? 'active' : ''}">
                                                <a class="page-link"
                                                    href="./admin?carPage=${p}&carKeyword=${fn:escapeXml(carKeyword)}&carCategory=${fn:escapeXml(carCategory)}#carsSection">${p}</a>
                                            </li>
                                        </c:forEach>

                                        <li class="page-item ${currentCarPage >= totalCarPages ? 'disabled' : ''}">
                                            <a class="page-link"
                                                href="./admin?carPage=${currentCarPage + 1}&carKeyword=${fn:escapeXml(carKeyword)}&carCategory=${fn:escapeXml(carCategory)}#carsSection">
                                                Sau <i class="fa-solid fa-chevron-right ms-1"></i>
                                            </a>
                                        </li>
                                    </ul>
                                </nav>
                            </div>
                        </c:if>
                    </div>

                    <div class="admin-card p-4 mb-4 shadow-sm" id="bookingsSection">
                        <div class="d-flex flex-wrap justify-content-between align-items-center mb-3 gap-3">
                            <div>
                                <h4 class="fw-bold text-dark mb-1">
                                    <i class="fa-solid fa-list-check text-warning me-2"></i> Danh Sách Lịch Lái Thử &
                                    Chế Độ Xác Nhận
                                </h4>
                                <span class="text-secondary small">Chuyển trạng thái trực tiếp: <strong>Chờ xác nhận
                                        &rarr; Đã xác nhận &rarr; Hoàn tất &rarr; Đã hủy</strong></span>
                            </div>
                            <div>
                                <span class="badge bg-light text-dark border px-3 py-2">
                                    Tổng cộng: <strong>${bookings.size()}</strong> đơn đăng ký
                                </span>
                            </div>
                        </div>

                        <div class="table-responsive">
                            <table class="table table-hover align-middle mb-0 admin-table">
                                <thead>
                                    <tr>
                                        <th style="width: 80px;">Mã ĐK</th>
                                        <th style="width: 220px;">Khách Hàng</th>
                                        <th>Xe Lái Thử</th>
                                        <th style="width: 150px;">Thời Gian Hẹn</th>
                                        <th style="width: 120px;">Địa Điểm</th>
                                        <th style="width: 165px;">Trạng Thái</th>
                                        <th style="width: 245px;" class="text-center">Thao Tác</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:if test="${empty bookings}">
                                        <tr>
                                            <td colspan="7" class="text-center text-muted py-4">Chưa có dữ liệu đặt lái
                                                thử.</td>
                                        </tr>
                                    </c:if>
                                    <c:forEach items="${bookings}" var="b">
                                        <tr>
                                            <td class="fw-bold text-primary">#${b.id}</td>
                                            <td>
                                                <strong class="text-dark d-block">
                                                    <c:out value="${b.fullName}" />
                                                </strong>
                                                <a href="tel:<c:out value='${b.phone}' />"
                                                    class="text-decoration-none text-primary small fw-bold d-inline-block">
                                                    <i class="fa-solid fa-phone me-1"></i><c:out value="${b.phone}" />
                                                </a>
                                                <div class="text-secondary small">
                                                    <c:out value="${b.email}" />
                                                </div>
                                            </td>
                                            <td class="fw-bold text-dark">
                                                <c:out value="${b.carName}" />
                                            </td>
                                            <td>
                                                <div class="d-flex flex-column align-items-start gap-1">
                                                    <span class="small fw-semibold text-dark d-inline-flex align-items-center text-nowrap">
                                                        <i class="fa-regular fa-calendar text-muted me-2" style="width: 14px; text-align: center;"></i><c:out value="${b.bookingDate}" />
                                                    </span>
                                                    <span class="small fw-bold text-warning-emphasis d-inline-flex align-items-center text-nowrap">
                                                        <i class="fa-regular fa-clock text-warning me-2" style="width: 14px; text-align: center;"></i><c:out value="${b.bookingTime}" />
                                                    </span>
                                                </div>
                                            </td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${b.locationType == 'home'}">
                                                        <span class="badge bg-info-subtle text-info-emphasis border border-info-subtle text-nowrap">
                                                            <i class="fa-solid fa-house me-1"></i> Tận nhà
                                                        </span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-light text-secondary border text-nowrap">
                                                            <i class="fa-solid fa-building me-1"></i> Showroom
                                                        </span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td class="text-nowrap">
                                                <c:choose>
                                                    <c:when test="${b.status == 'Đã xác nhận'}">
                                                        <span class="badge-status-confirmed text-nowrap"><i class="fa-solid fa-circle-check me-1"></i>Đã xác nhận</span>
                                                    </c:when>
                                                    <c:when test="${b.status == 'Hoàn tất'}">
                                                        <span class="badge-status-completed text-nowrap"><i class="fa-solid fa-flag-checkered me-1"></i>Hoàn tất</span>
                                                    </c:when>
                                                    <c:when test="${b.status == 'Đã hủy'}">
                                                        <span class="badge-status-cancelled text-nowrap"><i class="fa-solid fa-ban me-1"></i>Đã hủy</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge-status-pending text-nowrap"><i class="fa-solid fa-clock me-1"></i>Chờ xác nhận</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${b.status == 'Hoàn tất'}">
                                                        <div class="text-center">
                                                            <span class="badge bg-success bg-opacity-10 text-success border border-success-subtle px-3 py-2 fw-semibold text-nowrap">
                                                                <i class="fa-solid fa-lock me-1"></i> Đã đóng hồ sơ
                                                            </span>
                                                        </div>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <form action="./admin" method="POST"
                                                            class="d-flex align-items-center gap-2 justify-content-center flex-nowrap">
                                                            <input type="hidden" name="csrfToken" value="${fn:escapeXml(sessionScope.csrfToken)}">
                                                            <input type="hidden" name="action" value="updateStatus">
                                                            <input type="hidden" name="bookingId" value="${b.id}">

                                                            <select name="newStatus"
                                                                class="form-select form-select-sm bg-white border-secondary-subtle rounded-2"
                                                                style="width: 142px; font-weight: 500;">
                                                                <option value="Chờ xác nhận" ${b.status !=null &&
                                                                    b.status.trim()=='Chờ xác nhận' ? 'selected' : '' }>
                                                                    Chờ xác nhận</option>
                                                                <option value="Đã xác nhận" ${b.status !=null &&
                                                                    b.status.trim()=='Đã xác nhận' ? 'selected' : '' }>
                                                                    Đã xác nhận</option>
                                                                <option value="Hoàn tất" ${b.status !=null &&
                                                                    b.status.trim()=='Hoàn tất' ? 'selected' : '' }>Hoàn
                                                                    tất</option>
                                                                <option value="Đã hủy" ${b.status !=null &&
                                                                    b.status.trim()=='Đã hủy' ? 'selected' : '' }>Đã hủy
                                                                </option>
                                                            </select>
                                                            <button type="submit"
                                                                class="btn btn-warning btn-sm text-dark fw-semibold px-3 d-inline-flex align-items-center gap-1 text-nowrap rounded-2 shadow-sm"
                                                                title="Lưu cập nhật">
                                                                <i class="fa-solid fa-floppy-disk"></i><span>Lưu</span>
                                                            </button>
                                                        </form>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>

                    <div class="admin-card p-4 shadow-sm" id="contactsTable">
                        <div class="d-flex flex-wrap justify-content-between align-items-center mb-3 gap-3">
                            <div>
                                <h4 class="fw-bold text-dark mb-1">
                                    <i class="fa-solid fa-comments text-primary me-2"></i> Hộp Thư Tư Vấn Khách Hàng &
                                    Chức Năng Trả Lời
                                </h4>
                                <span class="text-secondary small">Nhân viên trực tiếp phản hồi thắc mắc về giá lăn
                                    bánh, chính sách trả góp và thông số xe</span>
                            </div>
                            <div>
                                <span
                                    class="badge bg-danger-subtle text-danger border border-danger-subtle px-3 py-2 fw-bold">
                                    Đang chờ phản hồi: <strong>${pendingContacts}</strong>
                                </span>
                            </div>
                        </div>

                        <div class="table-responsive">
                            <table class="table table-hover align-middle mb-0 admin-table">
                                <thead>
                                    <tr>
                                        <th style="width: 80px;">Mã TN</th>
                                        <th style="width: 200px;">Khách Hàng</th>
                                        <th style="width: 270px;">Nội Dung Khách Hỏi</th>
                                        <th style="width: 140px;">Trạng Thái</th>
                                        <th>Nội Dung Tư Vấn Viên Đã Phản Hồi</th>
                                        <th style="width: 140px;" class="text-center">Thao Tác</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:if test="${empty contacts}">
                                        <tr>
                                            <td colspan="6" class="text-center text-muted py-4">Chưa có tin nhắn tư vấn
                                                nào.</td>
                                        </tr>
                                    </c:if>
                                    <c:forEach items="${contacts}" var="c">
                                        <tr>
                                            <td class="text-primary fw-bold">#${c.id}</td>
                                            <td>
                                                <strong class="text-dark d-block">
                                                    <c:out value="${c.fullName}" />
                                                </strong>
                                                <a href="tel:<c:out value='${c.phone}' />"
                                                    class="text-decoration-none text-primary small fw-bold">
                                                    <i class="fa-solid fa-phone me-1"></i>
                                                    <c:out value="${c.phone}" />
                                                </a>
                                                <div class="text-secondary small">
                                                    <c:out value="${c.email}" />
                                                </div>
                                            </td>
                                            <td>
                                                <strong class="text-dark d-block small mb-1">
                                                    <c:out value="${c.subject}" />
                                                </strong>
                                                <span class="text-secondary small">
                                                    <c:out value="${c.message}" />
                                                </span>
                                                <small class="d-block text-muted mt-1"><i
                                                        class="fa-regular fa-clock me-1"></i> Gửi lúc:
                                                    <c:out value="${c.createdAt}" />
                                                </small>
                                            </td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${c.status == 'Đã phản hồi'}">
                                                        <span
                                                            class="badge bg-success-subtle text-success border border-success-subtle px-2 py-1 fw-bold">
                                                            <i class="fa-solid fa-check-double me-1"></i> Đã phản hồi
                                                        </span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span
                                                            class="badge bg-danger-subtle text-danger border border-danger-subtle px-2 py-1 fw-bold">
                                                            <i class="fa-solid fa-hourglass-half me-1"></i> Chưa phản
                                                            hồi
                                                        </span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${not empty c.replyMessage}">
                                                        <div class="admin-reply-box-bright">
                                                            <div class="d-flex align-items-center gap-2 small mb-1">
                                                                <strong class="text-primary">
                                                                    <i class="fa-solid fa-user-tie me-1"></i>
                                                                    <c:out value="${c.repliedBy}" />
                                                                </strong>
                                                                <span class="text-muted small">(
                                                                    <c:out value="${c.repliedAt}" />)
                                                                </span>
                                                            </div>
                                                            <div class="text-dark" style="white-space: pre-line;">
                                                                <c:out value="${c.replyMessage}" />
                                                            </div>
                                                        </div>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="text-muted fst-italic small">Chưa có câu trả lời.
                                                            Hãy bấm nút "Trả lời ngay" bên phải.</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td class="text-center text-nowrap">
                                                <button type="button"
                                                    class="btn btn-sm ${empty c.replyMessage ? 'btn-primary fw-semibold' : 'btn-outline-primary fw-semibold'} px-3 d-inline-flex align-items-center gap-1 text-nowrap rounded-2"
                                                    data-bs-toggle="modal" data-bs-target="#replyModal${c.id}">
                                                    <i class="fa-solid fa-reply"></i><span>${empty c.replyMessage ? 'Trả lời ngay' : 'Sửa trả lời'}</span>
                                                </button>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>

                <datalist id="brandOptions">
                    <c:forEach items="${brands}" var="bName">
                        <option value="${bName}"></option>
                    </c:forEach>
                </datalist>

                <div class="modal fade" id="addCarModal" tabindex="-1" aria-labelledby="addCarModalLabel"
                    aria-hidden="true">
                    <div class="modal-dialog modal-dialog-centered modal-lg">
                        <div class="modal-content admin-modal-light border-0 shadow">
                            <form action="./admin" method="POST">
                                <input type="hidden" name="csrfToken" value="${fn:escapeXml(sessionScope.csrfToken)}">
                                <input type="hidden" name="action" value="addCar">

                                <div class="modal-header bg-warning bg-opacity-10 border-bottom">
                                    <h5 class="modal-title fw-bold text-dark" id="addCarModalLabel">
                                        <i class="fa-solid fa-plus-circle text-warning me-2"></i> Thêm Mẫu Xe Mới Vào
                                        Showroom
                                    </h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal"
                                        aria-label="Close"></button>
                                </div>

                                <div class="modal-body p-4">
                                    <div class="row g-3">
                                        <div class="col-md-7">
                                            <label class="form-label fw-bold text-dark">Tên Mẫu Xe <span
                                                    class="text-danger">*</span></label>
                                            <input type="text" name="name" class="form-control"
                                                placeholder="Ví dụ: Mercedes-Maybach GLS 600 4MATIC" required>
                                        </div>
                                        <div class="col-md-5">
                                            <label class="form-label fw-bold text-dark">Hãng Sản Xuất <span
                                                    class="text-danger">*</span></label>
                                            <input type="text" name="brand" list="brandOptions" class="form-control"
                                                placeholder="Chọn hãng có sẵn hoặc nhập hãng mới..." required>
                                        </div>

                                        <div class="col-md-6">
                                            <label class="form-label fw-bold text-dark">Phân Khúc (Category) <span
                                                    class="text-danger">*</span></label>
                                            <select name="category" class="form-select" required>
                                                <c:forEach items="${categories}" var="cat">
                                                    <option value="${fn:escapeXml(cat.slug)}"><c:out value="${cat.name}" /></option>
                                                </c:forEach>
                                            </select>
                                        </div>
                                        <div class="col-md-6">
                                            <label class="form-label fw-bold text-dark">Huy Hiệu (Tag Badge)</label>
                                            <input type="text" name="badge" class="form-control"
                                                placeholder="Ví dụ: Mới nhập về, Siêu phẩm, Bán chạy...">
                                        </div>

                                        <div class="col-md-6">
                                            <label class="form-label fw-bold text-dark">Giá Bán Niêm Yết (VNĐ) <span
                                                    class="text-danger">*</span></label>
                                            <input type="number" name="price" class="form-control"
                                                placeholder="Ví dụ: 12500000000" min="1000000" step="1000000" required>
                                            <small class="text-muted">Nhập số nguyên, hệ thống tự định dạng tiền
                                                tệ</small>
                                        </div>
                                        <div class="col-md-6">
                                            <label class="form-label fw-bold text-dark">Giá Gốc Ban Đầu (VNĐ)</label>
                                            <input type="number" name="originalPrice" class="form-control"
                                                placeholder="Ví dụ: 13500000000" min="0" step="1000000">
                                            <small class="text-muted">Để trống nếu không có giảm giá</small>
                                        </div>

                                        <div class="col-12">
                                            <label class="form-label fw-bold text-dark">Đường Dẫn Hình Ảnh Xe Chính (Image
                                                URL)</label>
                                            <input type="text" name="imageUrl" class="form-control"
                                                placeholder="assets/images/car-1.jpg hoặc link https://..."
                                                value="assets/images/car-1.jpg">
                                            <small class="text-muted">Mặc định: assets/images/car-1.jpg (có thể nhập
                                                link ảnh ngoài https://...)</small>
                                        </div>

                                        <div class="col-md-4">
                                            <label class="form-label fw-bold text-dark small">Ảnh góc khác 1</label>
                                            <input type="text" name="galleryImage1" class="form-control form-control-sm"
                                                placeholder="assets/images/car-1-2.jpg">
                                        </div>
                                        <div class="col-md-4">
                                            <label class="form-label fw-bold text-dark small">Ảnh góc khác 2</label>
                                            <input type="text" name="galleryImage2" class="form-control form-control-sm"
                                                placeholder="assets/images/car-1-3.jpg">
                                        </div>
                                        <div class="col-md-4">
                                            <label class="form-label fw-bold text-dark small">Ảnh góc khác 3</label>
                                            <input type="text" name="galleryImage3" class="form-control form-control-sm"
                                                placeholder="assets/images/car-1-4.jpg">
                                        </div>

                                        <div class="col-md-6">
                                            <label class="form-label fw-bold text-dark">Động Cơ (Engine)</label>
                                            <input type="text" name="engine" class="form-control"
                                                placeholder="Ví dụ: 4.0L V8 Biturbo Handcrafted">
                                        </div>
                                        <div class="col-md-6">
                                            <label class="form-label fw-bold text-dark">Công Suất (Power)</label>
                                            <input type="text" name="power" class="form-control"
                                                placeholder="Ví dụ: 585 mã lực / 850 Nm">
                                        </div>

                                        <div class="col-md-4">
                                            <label class="form-label fw-bold text-dark">Tăng Tốc (0-100 km/h)</label>
                                            <input type="text" name="acceleration" class="form-control"
                                                placeholder="Ví dụ: 3.5 giây">
                                        </div>
                                        <div class="col-md-4">
                                            <label class="form-label fw-bold text-dark">Hộp Số (Transmission)</label>
                                            <input type="text" name="transmission" class="form-control"
                                                placeholder="Ví dụ: Tự động 9 cấp">
                                        </div>
                                        <div class="col-md-4">
                                            <label class="form-label fw-bold text-dark">Vận Tốc Tối Đa (Top
                                                Speed)</label>
                                            <input type="text" name="topSpeed" class="form-control"
                                                placeholder="Ví dụ: 250 km/h">
                                        </div>

                                        <div class="col-md-8">
                                            <label class="form-label fw-bold text-dark">Nhiên Liệu / Dung Tích
                                                Pin</label>
                                            <input type="text" name="rangeOrFuel" class="form-control"
                                                placeholder="Ví dụ: Xăng RON 98 hoặc Pin 107.8 kWh (650 km)">
                                        </div>
                                        <div class="col-md-4 d-flex align-items-center mt-4">
                                            <div class="form-check form-switch">
                                                <input class="form-check-input" type="checkbox" name="isFeatured"
                                                    id="addFeaturedCheck" value="true" checked>
                                                <label class="form-check-label fw-bold text-dark"
                                                    for="addFeaturedCheck">Đặt làm Xe Nổi Bật</label>
                                            </div>
                                        </div>

                                        <div class="col-12">
                                            <label class="form-label fw-bold text-dark">Mô Tả Đặc Quyền & Giới Thiệu
                                                Xe</label>
                                            <textarea name="description" rows="3" class="form-control"
                                                placeholder="Giới thiệu điểm nổi bật, trang bị độc quyền của dòng xe..."></textarea>
                                        </div>
                                    </div>
                                </div>

                                <div class="modal-footer bg-light border-top">
                                    <button type="button" class="btn btn-secondary btn-sm px-3"
                                        data-bs-dismiss="modal">Hủy bỏ</button>
                                    <button type="submit" class="btn btn-warning btn-sm px-4 fw-bold text-dark">
                                        <i class="fa-solid fa-plus me-1"></i> Xác Nhận Thêm Xe
                                    </button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>

                <c:forEach items="${cars}" var="car">
                    <div class="modal fade" id="editCarModal${car.id}" tabindex="-1"
                        aria-labelledby="editCarModalLabel${car.id}" aria-hidden="true">
                        <div class="modal-dialog modal-dialog-centered modal-lg">
                            <div class="modal-content admin-modal-light border-0 shadow">
                                <form action="./admin" method="POST">
                                    <input type="hidden" name="csrfToken" value="${fn:escapeXml(sessionScope.csrfToken)}">
                                    <input type="hidden" name="action" value="editCar">
                                    <input type="hidden" name="id" value="${car.id}">

                                    <div class="modal-header bg-primary bg-opacity-10 border-bottom">
                                        <h5 class="modal-title fw-bold text-dark" id="editCarModalLabel${car.id}">
                                            <i class="fa-solid fa-pen-to-square text-primary me-2"></i> Chỉnh Sửa Thông
                                            Tin Xe #${car.id} - <c:out value="${car.name}" />
                                        </h5>
                                        <button type="button" class="btn-close" data-bs-dismiss="modal"
                                            aria-label="Close"></button>
                                    </div>

                                    <div class="modal-body p-4">
                                        <div class="row g-3">
                                            <div class="col-md-7">
                                                <label class="form-label fw-bold text-dark">Tên Mẫu Xe <span
                                                        class="text-danger">*</span></label>
                                                <input type="text" name="name" class="form-control" value="${fn:escapeXml(car.name)}"
                                                    required>
                                            </div>
                                            <div class="col-md-5">
                                                <label class="form-label fw-bold text-dark">Hãng Sản Xuất <span
                                                        class="text-danger">*</span></label>
                                                <input type="text" name="brand" list="brandOptions" class="form-control"
                                                    value="${fn:escapeXml(car.brand)}" placeholder="Chọn hãng có sẵn hoặc nhập hãng mới..." required>
                                            </div>

                                            <div class="col-md-6">
                                                <label class="form-label fw-bold text-dark">Phân Khúc (Category) <span
                                                        class="text-danger">*</span></label>
                                                <select name="category" class="form-select" required>
                                                    <c:forEach items="${categories}" var="cat">
                                                        <option value="${fn:escapeXml(cat.slug)}" ${car.category==cat.slug ? 'selected' : '' }><c:out value="${cat.name}" /></option>
                                                    </c:forEach>
                                                </select>
                                            </div>
                                            <div class="col-md-6">
                                                <label class="form-label fw-bold text-dark">Huy Hiệu (Tag Badge)</label>
                                                <input type="text" name="badge" class="form-control"
                                                    value="${fn:escapeXml(car.badge)}">
                                            </div>

                                            <div class="col-md-6">
                                                <label class="form-label fw-bold text-dark">Giá Bán Niêm Yết (VNĐ) <span
                                                        class="text-danger">*</span></label>
                                                <input type="number" name="price" class="form-control"
                                                    value="${car.price}" min="1000000" step="1000000" required>
                                            </div>
                                            <div class="col-md-6">
                                                <label class="form-label fw-bold text-dark">Giá Gốc Ban Đầu
                                                    (VNĐ)</label>
                                                <input type="number" name="originalPrice" class="form-control"
                                                    value="${car.originalPrice}" min="0" step="1000000">
                                            </div>

                                            <div class="col-12">
                                                <label class="form-label fw-bold text-dark">Đường Dẫn Hình Ảnh
                                                    Xe Chính</label>
                                                <input type="text" name="imageUrl" class="form-control"
                                                    value="${fn:escapeXml(car.imageUrl)}">
                                            </div>

                                            <div class="col-md-4">
                                                <label class="form-label fw-bold text-dark small">Ảnh góc khác 1</label>
                                                <input type="text" name="galleryImage1" class="form-control form-control-sm"
                                                    value="${not empty car.galleryImages && car.galleryImages.size() > 0 ? fn:escapeXml(car.galleryImages[0]) : ''}"
                                                    placeholder="assets/images/...">
                                            </div>
                                            <div class="col-md-4">
                                                <label class="form-label fw-bold text-dark small">Ảnh góc khác 2</label>
                                                <input type="text" name="galleryImage2" class="form-control form-control-sm"
                                                    value="${not empty car.galleryImages && car.galleryImages.size() > 1 ? fn:escapeXml(car.galleryImages[1]) : ''}"
                                                    placeholder="assets/images/...">
                                            </div>
                                            <div class="col-md-4">
                                                <label class="form-label fw-bold text-dark small">Ảnh góc khác 3</label>
                                                <input type="text" name="galleryImage3" class="form-control form-control-sm"
                                                    value="${not empty car.galleryImages && car.galleryImages.size() > 2 ? fn:escapeXml(car.galleryImages[2]) : ''}"
                                                    placeholder="assets/images/...">
                                            </div>

                                            <div class="col-md-6">
                                                <label class="form-label fw-bold text-dark">Động Cơ (Engine)</label>
                                                <input type="text" name="engine" class="form-control"
                                                    value="${fn:escapeXml(car.engine)}">
                                            </div>
                                            <div class="col-md-6">
                                                <label class="form-label fw-bold text-dark">Công Suất (Power)</label>
                                                <input type="text" name="power" class="form-control"
                                                    value="${fn:escapeXml(car.power)}">
                                            </div>

                                            <div class="col-md-4">
                                                <label class="form-label fw-bold text-dark">Tăng Tốc (0-100
                                                    km/h)</label>
                                                <input type="text" name="acceleration" class="form-control"
                                                    value="${fn:escapeXml(car.acceleration)}">
                                            </div>
                                            <div class="col-md-4">
                                                <label class="form-label fw-bold text-dark">Hộp Số
                                                    (Transmission)</label>
                                                <input type="text" name="transmission" class="form-control"
                                                    value="${fn:escapeXml(car.transmission)}">
                                            </div>
                                            <div class="col-md-4">
                                                <label class="form-label fw-bold text-dark">Vận Tốc Tối Đa</label>
                                                <input type="text" name="topSpeed" class="form-control"
                                                    value="${fn:escapeXml(car.topSpeed)}">
                                            </div>

                                            <div class="col-md-8">
                                                <label class="form-label fw-bold text-dark">Nhiên Liệu / Dung Tích
                                                    Pin</label>
                                                <input type="text" name="rangeOrFuel" class="form-control"
                                                    value="${fn:escapeXml(car.rangeOrFuel)}">
                                            </div>
                                            <div class="col-md-4 d-flex align-items-center mt-4">
                                                <div class="form-check form-switch">
                                                    <input class="form-check-input" type="checkbox" name="isFeatured"
                                                        id="editFeaturedCheck${car.id}" value="true" ${car.featured
                                                        ? 'checked' : '' }>
                                                    <label class="form-check-label fw-bold text-dark"
                                                        for="editFeaturedCheck${car.id}">Xe Nổi Bật</label>
                                                </div>
                                            </div>

                                            <div class="col-12">
                                                <label class="form-label fw-bold text-dark">Mô Tả Đặc Quyền</label>
                                                <textarea name="description" rows="3"
                                                    class="form-control"><c:out value="${car.description}" /></textarea>
                                            </div>
                                        </div>
                                    </div>

                                    <div class="modal-footer bg-light border-top">
                                        <button type="button" class="btn btn-secondary btn-sm px-3"
                                            data-bs-dismiss="modal">Hủy bỏ</button>
                                        <button type="submit" class="btn btn-primary btn-sm px-4 fw-bold">
                                            <i class="fa-solid fa-floppy-disk me-1"></i> Lưu Cập Nhật
                                        </button>
                                    </div>
                                </form>
                            </div>
                        </div>
                    </div>
                </c:forEach>

                <c:forEach items="${contacts}" var="c">
                    <div class="modal fade" id="replyModal${c.id}" tabindex="-1" aria-labelledby="modalLabel${c.id}"
                        aria-hidden="true">
                        <div class="modal-dialog modal-dialog-centered modal-lg">
                            <div class="modal-content admin-modal-light border-0 shadow">
                                <form action="./admin" method="POST">
                                    <input type="hidden" name="csrfToken" value="${fn:escapeXml(sessionScope.csrfToken)}">
                                    <input type="hidden" name="action" value="replyContact">
                                    <input type="hidden" name="contactId" value="${c.id}">

                                    <div class="modal-header bg-light border-bottom">
                                        <h5 class="modal-title fw-bold text-dark" id="modalLabel${c.id}">
                                            <i class="fa-solid fa-reply text-primary me-2"></i> Trả Lời Tư Vấn Khách
                                            Hàng #${c.id}
                                        </h5>
                                        <button type="button" class="btn-close" data-bs-dismiss="modal"
                                            aria-label="Close"></button>
                                    </div>

                                    <div class="modal-body p-4">
                                        <div class="p-3 rounded-3 bg-light border mb-3">
                                            <div class="row g-2">
                                                <div class="col-sm-6">
                                                    <span class="text-muted small d-block">Khách hàng:</span>
                                                    <strong class="text-dark">
                                                        <c:out value="${c.fullName}" />
                                                    </strong>
                                                </div>
                                                <div class="col-sm-6">
                                                    <span class="text-muted small d-block">Liên hệ:</span>
                                                    <span class="text-dark fw-bold">
                                                        <c:out value="${c.phone}" />
                                                    </span> | <span class="text-muted">
                                                        <c:out value="${c.email}" />
                                                    </span>
                                                </div>
                                            </div>
                                            <hr class="my-2 border-secondary-subtle">
                                            <div>
                                                <span class="text-muted small d-block">Chủ đề & Câu hỏi:</span>
                                                <div class="fw-bold text-primary mb-1">
                                                    <c:out value="${c.subject}" />
                                                </div>
                                                <div class="p-2 bg-white rounded border text-dark fst-italic">
                                                    "
                                                    <c:out value="${c.message}" />"
                                                </div>
                                            </div>
                                        </div>

                                        <div class="mb-3">
                                            <label for="replyMessageTextarea${c.id}"
                                                class="form-label fw-bold text-dark">
                                                Nội Dung Phản Hồi Tư Vấn Của Nhân Viên: <span
                                                    class="text-danger">*</span>
                                            </label>
                                            <textarea id="replyMessageTextarea${c.id}" name="replyMessage" rows="5"
                                                class="form-control"
                                                placeholder="Ví dụ: Chào anh/chị, về chính sách trả góp mẫu xe này, hiện ngân hàng đối tác hỗ trợ vay đến 85% giá trị xe trong 8 năm..."
                                                required><c:out value="${c.replyMessage}" /></textarea>
                                        </div>

                                        <div
                                            class="alert alert-info py-2 px-3 small d-flex align-items-center gap-2 mb-0 border-0">
                                            <i class="fa-solid fa-circle-info text-info"></i>
                                            <span>Phản hồi này sẽ được lưu vào hệ thống và tự động gửi qua email nếu khách hàng có để lại địa chỉ email.</span>
                                        </div>
                                    </div>

                                    <div class="modal-footer bg-light border-top">
                                        <button type="button" class="btn btn-secondary btn-sm px-3"
                                            data-bs-dismiss="modal">Đóng</button>
                                        <button type="submit" class="btn btn-primary btn-sm px-4 fw-bold">
                                            <i class="fa-solid fa-paper-plane me-1"></i> Lưu & Gửi Phản Hồi
                                        </button>
                                    </div>
                                </form>
                            </div>
                        </div>
                    </div>
                </c:forEach>

                <script src="./assets/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
            </body>

            </html>
