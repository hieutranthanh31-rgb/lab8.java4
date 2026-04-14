<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${video.title} - PolyOE</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    
    <%-- 1. BẮT BUỘC PHẢI CÓ DÒNG NÀY ĐỂ HIỆN ICON MŨI TÊN --%>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .video-title { color: #0d6efd; font-weight: bold; }
        .related-card:hover { background-color: #f8f9fa; }
        /* CSS cho thanh điều hướng tự chế */
        .custom-nav { background-color: #212529; padding: 10px 0; margin-bottom: 20px; }
    </style>
</head>
    
<body class="bg-light">

    <%-- 2. THANH ĐIỀU HƯỚNG CÓ NÚT QUAY LẠI (DÁN TRỰC TIẾP) --%>
    <div class="custom-nav shadow-sm">
        <div class="container d-flex align-items-center">
            <button onclick="history.back()" class="btn btn-outline-light btn-sm me-3 border-0" title="Quay lại">
                <i class="bi bi-arrow-left-circle fs-3"></i>
            </button>
            <a class="navbar-brand fw-bold text-decoration-none" href="${pageContext.request.contextPath}/index.jsp">
                <span class="text-primary fs-4">polyoe</span>
            </a>
        </div>
    </div>

    <div class="container mt-4">
        <div class="row">
            <div class="col-md-8">
                <c:if test="${not empty message}">
                    <div class="alert alert-info alert-dismissible fade show" role="alert">
                        ${message}
                        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                    </div>
                </c:if>

                <div class="ratio ratio-16x9 shadow-sm rounded">
                    <iframe src="https://www.youtube.com/embed/${video.id}" allowfullscreen></iframe>
                </div>
                
                <div class="bg-white p-3 mt-3 shadow-sm rounded">
                    <h3 class="video-title">${video.title}</h3>
                    <div class="d-flex justify-content-between align-items-center">
                        <span class="text-muted">${video.views} lượt xem</span>
                        <div class="d-flex gap-2">
                            <a href="${pageContext.request.contextPath}/video/like?id=${video.id}" class="btn btn-outline-danger btn-sm">
                                ❤ Yêu thích
                            </a>
                            <button type="button" class="btn btn-outline-success btn-sm" data-bs-toggle="modal" data-bs-target="#shareModal">
                                ✉ Chia sẻ
                            </button>
                        </div>
                    </div>
                    <hr>
                    <h5>Mô tả:</h5>
                    <p class="text-secondary">${video.description}</p>
                </div>
            </div>

            <div class="col-md-4">
                <h5 class="mb-3">Có thể bạn thích</h5>
                <c:forEach var="item" items="${listVideos}">
                    <c:if test="${item.id != video.id}">
                        <div class="card mb-2 related-card shadow-sm border-0">
                            <div class="row g-0 align-items-center">
                                <div class="col-4">
                                    <img src="${pageContext.request.contextPath}/images/${item.poster}" 
                                         class="img-fluid rounded-start" style="height: 70px; width: 100%; object-fit: cover;">
                                </div>
                                <div class="col-8">
                                    <div class="card-body p-2">
                                        <h6 class="card-title mb-0" style="font-size: 0.85rem;">
                                            <a href="${pageContext.request.contextPath}/video/detail?id=${item.id}" 
                                               class="text-decoration-none text-dark stretched-link">
                                                ${item.title}
                                            </a>
                                        </h6>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </c:if>
                </c:forEach>
            </div>
        </div>
    </div>

    <%-- Modal Chia sẻ (Giữ nguyên của Hiếu) --%>
    <div class="modal fade" id="shareModal" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <form action="${pageContext.request.contextPath}/video/share" method="post">
                    <div class="modal-header bg-primary text-white">
                        <h5 class="modal-title">Gửi video cho bạn bè</h5>
                        <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <input type="hidden" name="videoId" value="${video.id}">
                        <div class="mb-3">
                            <label class="form-label font-weight-bold">Email bạn bè:</label>
                            <input type="email" name="friendEmail" class="form-control" placeholder="nhapemail@gmail.com" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label font-weight-bold">Lời nhắn:</label>
                            <textarea name="message" class="form-control" rows="3">Chào bạn, mình thấy video này hay quá!</textarea>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                        <button type="submit" class="btn btn-primary">Gửi Mail</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

</body>
</html>