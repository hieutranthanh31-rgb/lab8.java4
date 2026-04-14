<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập - PolyOE</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

    <div class="container mt-5">
        <div class="row">
            <div class="col-md-4 offset-md-4 shadow p-4 bg-white rounded">
                <h3 class="text-center text-primary mb-4">ĐĂNG NHẬP</h3>
                
                <%-- Hiển thị thông báo lỗi --%>
                <c:if test="${not empty message}">
                    <div class="alert alert-danger py-2 text-center">
                        ${message}
                    </div>
                </c:if>

                <form action="${pageContext.request.contextPath}/login" method="post">
                    <div class="mb-3">
                        <label class="form-label">Tên đăng nhập hoặc Email:</label>
                        <input name="username" class="form-control" 
                               value="${cookie.username.value}" 
                               placeholder="Nhập username..." required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Mật khẩu:</label>
                        <input name="password" type="password" class="form-control" 
                               value="${cookie.password.value}" 
                               placeholder="Nhập mật khẩu..." required>
                    </div>
                    
                    <%-- Bổ sung cho Lab 7: Remember me --%>
                    <div class="mb-3 form-check">
                        <input type="checkbox" name="remember" class="form-check-input" id="rememberMe" 
                               ${not empty cookie.username ? 'checked' : ''}>
                        <label class="form-check-label" for="rememberMe">Ghi nhớ tài khoản?</label>
                    </div>

                    <button type="submit" class="btn btn-primary w-100 shadow-sm">Đăng nhập</button>
                </form>
                
                <div class="mt-3 text-center">
                    <small>Chưa có tài khoản? <a href="register" class="text-decoration-none">Đăng ký ngay</a></small><br>
                    <small><a href="forgot-password" class="text-decoration-none text-muted">Quên mật khẩu?</a></small>
                </div>
            </div>
        </div>
    </div>
</body>
</html>