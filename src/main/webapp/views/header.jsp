<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm mb-4">
    <div class="container">
        
        <%-- LOGIC NÚT QUAY LẠI --%>
        <c:set var="uri" value="${pageContext.request.requestURI}" />
        <c:if test="${not (uri.endsWith('index.jsp') or uri.endsWith('/') or uri.contains('/index'))}">
            <button onclick="history.back()" class="btn btn-outline-light btn-sm me-3 border-0" title="Quay lại">
                <i class="bi bi-arrow-left-circle fs-4"></i>
            </button>
        </c:if>

        <%-- Logo --%>
        <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/index.jsp">
            <span class="text-primary">polyoe</span>
        </a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/index.jsp">Trang chủ</a>
                </li>
                <li class="nav-item text-nowrap">
                    <a class="nav-link" href="${pageContext.request.contextPath}/report-share">Báo cáo chia sẻ</a>
                </li>

                <c:if test="${sessionScope.user.admin == true or sessionScope.user.admin == 1}">
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle text-warning fw-bold" href="#" id="adminDropdown" role="button" data-bs-toggle="dropdown">
                            Hệ thống
                        </a>
                        <ul class="dropdown-menu dropdown-menu-dark">
                            <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/video/index"><i class="bi bi-film"></i> Quản lý Video</a></li>
                            <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/user/index"><i class="bi bi-people"></i> Quản lý Người dùng</a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/report/index"><i class="bi bi-graph-up"></i> Thống kê báo cáo</a></li>
                        </ul>
                    </li>
                </c:if>
            </ul>

            <div class="me-4 text-light border-end pe-3 d-none d-md-block">
                <small>Lượt truy cập: <span class="badge bg-danger">${applicationScope.visitors}</span></small>
            </div>

            <div class="d-flex align-items-center text-white">
                <c:choose>
                    <c:when test="${!empty sessionScope.user}">
                        <div class="dropdown">
                            <a class="text-white text-decoration-none dropdown-toggle me-3" href="#" role="button" data-bs-toggle="dropdown">
                                Chào, <strong class="text-warning">${sessionScope.user.fullName}</strong>
                            </a>
                            <ul class="dropdown-menu dropdown-menu-end shadow">
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/user/profile">Hồ sơ cá nhân</a></li>
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/user/change-password">Đổi mật khẩu</a></li>
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/video/favorites">Phim yêu thích</a></li>
                                <li><hr class="dropdown-divider"></li>
                                <li><a class="dropdown-item text-danger" href="${pageContext.request.contextPath}/logout">Đăng xuất</a></li>
                            </ul>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext.request.contextPath}/login" class="btn btn-primary btn-sm px-4 rounded-pill">Đăng nhập</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</nav>