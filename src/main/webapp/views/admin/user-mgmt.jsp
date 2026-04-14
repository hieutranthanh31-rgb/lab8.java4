<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản Lý Người Dùng - FPT CINEMA</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        .custom-nav { background-color: #212529; padding: 10px 0; margin-bottom: 20px; }
    </style>
</head>
<body class="bg-light">

<div class="custom-nav shadow-sm">
    <div class="container d-flex align-items-center">
        <button onclick="history.back()" class="btn btn-outline-light btn-sm me-3 border-0">
            <i class="bi bi-arrow-left-circle fs-3"></i>
        </button>
        <a class="navbar-brand fw-bold text-decoration-none" href="${pageContext.request.contextPath}/index.jsp">
            <span class="text-primary fs-4">polyoe</span>
        </a>
        <span class="text-white ms-3 border-start ps-3 small">Quản lý Người dùng</span>
    </div>
</div>

<div class="container mt-2">
    <h3 class="text-uppercase fw-bold text-primary mb-4">Quản lý Người dùng</h3>
    <c:if test="${not empty message}">
        <div class="alert alert-info alert-dismissible fade show shadow-sm">${message}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>
    </c:if>
    <div class="row">
        <div class="col-md-4">
            <div class="card shadow-sm">
                <div class="card-header bg-dark text-white fw-bold">Thiết lập tài khoản</div>
                <div class="card-body">
                    <form method="post">
                        <div class="mb-3"><label class="form-label fw-bold small">Username</label><input name="id" value="${form.id}" class="form-control" required ${not empty form.id ? 'readonly' : ''}></div>
                        <div class="mb-3"><label class="form-label fw-bold small">Họ và tên</label><input name="fullName" value="${form.fullName}" class="form-control" required></div>
                        <div class="mb-3"><label class="form-label fw-bold small">Email</label><input name="email" value="${form.email}" type="email" class="form-control" required></div>
                        <div class="mb-3"><label class="form-label fw-bold small">Mật khẩu</label><input name="password" value="${form.password}" type="password" class="form-control" required></div>
                        <div class="mb-3">
                            <label class="form-label fw-bold small d-block">Vai trò</label>
                            <input type="radio" name="admin" value="true" ${form.admin ? 'checked' : ''}> Admin
                            <input type="radio" name="admin" value="false" ${!form.admin ? 'checked' : ''}> User
                        </div>
                        <div class="d-grid gap-2 d-md-flex justify-content-between mt-4">
                            <button formaction="${pageContext.request.contextPath}/admin/user/create" class="btn btn-success btn-sm px-3">Thêm</button>
                            <button formaction="${pageContext.request.contextPath}/admin/user/update" class="btn btn-primary btn-sm px-3">Sửa</button>
                            <button formaction="${pageContext.request.contextPath}/admin/user/delete?id=${form.id}" class="btn btn-danger btn-sm px-3">Xóa</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
        <div class="col-md-8">
            <div class="card shadow-sm">
                <div class="card-header bg-dark text-white fw-bold">Danh sách người dùng</div>
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead><tr><th>Username</th><th>Email</th><th>Vai trò</th><th></th></tr></thead>
                        <tbody>
                            <c:forEach var="user" items="${items}">
                                <tr>
                                    <td>${user.id}</td>
                                    <td>${user.email}</td>
                                    <td>${user.admin ? 'Admin' : 'User'}</td>
                                    <td><a href="${pageContext.request.contextPath}/admin/user/edit/${user.id}" class="btn btn-outline-info btn-sm">Chọn</a></td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>