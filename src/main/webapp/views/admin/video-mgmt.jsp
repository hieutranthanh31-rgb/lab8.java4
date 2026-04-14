<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản Lý Video - FPT CINEMA</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        .video-poster { width: 100px; height: 60px; object-fit: cover; border-radius: 4px; }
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
        <span class="text-white ms-3 border-start ps-3 small">Hệ thống quản trị Video</span>
    </div>
</div>

<div class="container mt-2">
    <h3 class="text-uppercase fw-bold text-primary mb-4">Quản lý Video</h3>
    <c:if test="${not empty message}">
        <div class="alert alert-info alert-dismissible fade show">${message}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>
    </c:if>
    <div class="row">
        <div class="col-md-5">
            <div class="card shadow-sm">
                <div class="card-header bg-dark text-white fw-bold">Thiết lập Video</div>
                <div class="card-body">
                    <form method="post">
                        <div class="mb-3"><label class="form-label">Video ID</label><input name="id" value="${form.id}" class="form-control" required></div>
                        <div class="mb-3"><label class="form-label">Tiêu đề phim</label><input name="title" value="${form.title}" class="form-control" required></div>
                        <div class="mb-3"><label class="form-label">Poster</label><input name="poster" value="${form.poster}" class="form-control"></div>
                        <div class="mb-3"><label class="form-label">Lượt xem</label><input name="views" value="${form.views}" type="number" class="form-control" readonly></div>
                        <div class="mb-3">
                            <label class="form-label d-block">Trạng thái</label>
                            <input type="radio" name="active" value="true" ${form.active ? 'checked' : ''}> Kích hoạt
                            <input type="radio" name="active" value="false" ${!form.active ? 'checked' : ''}> Tạm ngưng
                        </div>
                        <div class="mb-3"><label class="form-label">Mô tả</label><textarea name="description" class="form-control" rows="3">${form.description}</textarea></div>
                        <div class="d-flex justify-content-between">
                            <button formaction="${pageContext.request.contextPath}/admin/video/create" class="btn btn-success btn-sm">Thêm</button>
                            <button formaction="${pageContext.request.contextPath}/admin/video/update" class="btn btn-primary btn-sm">Sửa</button>
                            <button formaction="${pageContext.request.contextPath}/admin/video/delete?id=${form.id}" class="btn btn-danger btn-sm">Xóa</button>
                            <button formaction="${pageContext.request.contextPath}/admin/video/index" class="btn btn-secondary btn-sm">Mới</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
        <div class="col-md-7">
            <div class="card shadow-sm">
                <div class="card-header bg-dark text-white fw-bold">Danh sách phim</div>
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead><tr><th>ID</th><th>Ảnh</th><th>Tiêu đề</th><th></th></tr></thead>
                        <tbody>
                            <c:forEach var="item" items="${items}">
                                <tr>
                                    <td>${item.id}</td>
                                    <td><img src="${item.poster}" class="video-poster border"></td>
                                    <td>${item.title}</td>
                                    <td><a href="${pageContext.request.contextPath}/admin/video/edit/${item.id}" class="btn btn-outline-primary btn-sm">Sửa</a></td>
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