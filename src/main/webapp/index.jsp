<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>PHIM HAY - FPT POLY</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        .card-img-top { height: 250px; object-fit: cover; transition: 0.3s; }
        .card:hover .card-img-top { transform: scale(1.05); }
        .navbar-brand { font-weight: bold; letter-spacing: 1px; }
        .admin-badge { position: absolute; top: 10px; right: 10px; z-index: 10; }
    </style>
</head>
<body class="bg-light">
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm sticky-top">
        <div class="container">
            <a class="navbar-brand text-primary" href="${pageContext.request.contextPath}/index">FPT CINEMA</a>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto align-items-center">
                    <c:choose>
                        <c:when test="${not empty sessionScope.user}">
                            <%-- NÚT QUẢN TRỊ: JSTL gọi isAdmin() hoặc getAdmin() từ Entity --%>
                            <c:if test="${sessionScope.user.admin}">
                                <li class="nav-item me-3">
                                    <a class="btn btn-warning btn-sm fw-bold shadow-sm" href="${pageContext.request.contextPath}/admin/home">
                                        <i class="bi bi-speedometer2"></i> DASHBOARD ADMIN
                                    </a>
                                </li>
                            </c:if>
                            
                            <li class="nav-item">
                                <%-- FIX: Dùng fullName (chữ N hoa) để khớp với getFullName() --%>
                                <span class="nav-link text-white">Chào, <b class="text-info">${sessionScope.user.fullName}</b></span>
                            </li>
                            <li class="nav-item border-start ms-2 ps-2">
                                <a class="nav-link text-danger" href="${pageContext.request.contextPath}/logout">
                                    <i class="bi bi-box-arrow-right"></i> Thoát
                                </a>
                            </li>
                        </c:when>
                        <c:otherwise>
                            <li class="nav-item">
                                <a class="btn btn-outline-primary btn-sm px-4" href="${pageContext.request.contextPath}/login">Đăng nhập</a>
                            </li>
                        </c:otherwise>
                    </c:choose>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <div class="row mb-5 text-center">
            <div class="col-md-8 offset-md-2">
                <h1 class="display-6 fw-bold text-dark mb-4">Bạn muốn xem gì hôm nay?</h1>
                <form action="${pageContext.request.contextPath}/index" method="get" class="d-flex shadow rounded-pill overflow-hidden bg-white p-1">
                    <input name="keyword" class="form-control border-0 ps-4 shadow-none" placeholder="Nhập tên phim..." value="${param.keyword}">
                    <button class="btn btn-primary rounded-pill px-4 me-1" type="submit">
                        <i class="bi bi-search me-2"></i>Tìm ngay
                    </button>
                </form>
            </div> 
        </div>

        <div class="row">
            <c:forEach var="v" items="${videos}">
                <div class="col-md-4 mb-4">
                    <div class="card h-100 shadow-sm border-0 position-relative">
                        <c:if test="${sessionScope.user.admin}">
                            <span class="badge bg-danger admin-badge shadow">
                                <i class="bi bi-gear"></i> Admin View
                            </span>
                        </c:if>

                        <img src="${pageContext.request.contextPath}/images/${v.poster}" class="card-img-top" alt="${v.title}">
                        
                        <div class="card-body d-flex flex-column p-4">
                            <h5 class="card-title fw-bold">${v.title}</h5>
                            <p class="card-text text-muted small mb-4 text-truncate">${v.description}</p>
                            
                            <div class="mt-auto d-grid gap-2">
                                <a href="${pageContext.request.contextPath}/video/detail?id=${v.id}" class="btn btn-primary fw-bold">Xem phim</a>
                                
                                <c:if test="${sessionScope.user.admin}">
                                    <a href="${pageContext.request.contextPath}/admin/video/edit/${v.id}" class="btn btn-outline-danger btn-sm">
                                        <i class="bi bi-pencil-square"></i> Quản lý phim
                                    </a>
                                </c:if>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>