<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - FPT CINEMA</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        .custom-nav { background-color: #212529; padding: 10px 0; margin-bottom: 20px; }
        .card-hover:hover { transform: translateY(-5px); transition: 0.3s; }
    </style>
</head>
<body class="bg-light">

<%-- THANH ĐIỀU HƯỚNG CÓ NÚT QUAY LẠI (DÁN TRỰC TIẾP) --%>
<div class="custom-nav shadow-sm">
    <div class="container d-flex align-items-center">
        <button onclick="history.back()" class="btn btn-outline-light btn-sm me-3 border-0" title="Quay lại">
            <i class="bi bi-arrow-left-circle fs-3"></i>
        </button>
        <a class="navbar-brand fw-bold text-decoration-none" href="${pageContext.request.contextPath}/index.jsp">
            <span class="text-primary fs-4">polyoe</span>
        </a>
        <span class="text-white ms-3 border-start ps-3 small">Bảng điều khiển Admin</span>
    </div>
</div>

<div class="container mt-2">
    <h2 class="mb-4 text-uppercase fw-bold text-dark">Thống kê hệ thống</h2>
    
    <div class="row g-4">
        <%-- Card Video --%>
        <div class="col-md-4">
            <div class="card bg-primary text-white shadow-sm border-0 card-hover">
                <div class="card-body d-flex justify-content-between align-items-center p-4">
                    <div>
                        <h6 class="text-uppercase mb-1 small">Tổng Video</h6>
                        <h2 class="display-6 fw-bold mb-0">${totalVideos}</h2>
                    </div>
                    <i class="bi bi-film fs-1 opacity-50"></i>
                </div>
                <div class="card-footer bg-dark bg-opacity-10 border-0">
                    <a href="${pageContext.request.contextPath}/admin/video/index" class="text-white text-decoration-none small">Quản lý ngay <i class="bi bi-arrow-right"></i></a>
                </div>
            </div>
        </div>

        <%-- Card Người dùng --%>
        <div class="col-md-4">
            <div class="card bg-success text-white shadow-sm border-0 card-hover">
                <div class="card-body d-flex justify-content-between align-items-center p-4">
                    <div>
                        <h6 class="text-uppercase mb-1 small">Người dùng</h6>
                        <h2 class="display-6 fw-bold mb-0">${totalUsers}</h2>
                    </div>
                    <i class="bi bi-people fs-1 opacity-50"></i>
                </div>
                <div class="card-footer bg-dark bg-opacity-10 border-0">
                    <a href="${pageContext.request.contextPath}/admin/user/index" class="text-white text-decoration-none small">Xem chi tiết <i class="bi bi-arrow-right"></i></a>
                </div>
            </div>
        </div>

        <%-- Card Lượt truy cập --%>
        <div class="col-md-4">
            <div class="card bg-warning text-dark shadow-sm border-0 card-hover">
                <div class="card-body d-flex justify-content-between align-items-center p-4">
                    <div>
                        <h6 class="text-uppercase mb-1 small">Lượt truy cập</h6>
                        <h2 class="display-6 fw-bold mb-0">${applicationScope.visitors}</h2>
                    </div>
                    <i class="bi bi-eye fs-1 opacity-50"></i>
                </div>
                <div class="card-footer bg-dark bg-opacity-10 border-0">
                    <span class="small">Dữ liệu thời gian thực</span>
                </div>
            </div>
        </div>
    </div>

    <div class="row mt-5">
        <div class="col-12">
            <div class="p-5 bg-white border rounded-3 shadow-sm text-center">
                <i class="bi bi-shield-lock-fill text-primary display-1"></i>
                <h3 class="mt-3">Chào mừng Admin, ${sessionScope.user.fullName}!</h3>
                <p class="text-muted">Hệ thống đang hoạt động ổn định. Chúc bạn một ngày làm việc hiệu quả.</p>
                <div class="mt-4">
                    <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-outline-primary">
                        <i class="bi bi-house-door"></i> Xem trang chủ người dùng
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>