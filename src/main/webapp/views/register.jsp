<%@ page pageEncoding="utf-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng ký thành viên</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-5">
                <div class="card shadow border-0">
                    <div class="card-header bg-primary text-white text-center">
                        <h4 class="mb-0">ĐĂNG KÝ TÀI KHOẢN</h4>
                    </div>
                    <div class="card-body p-4">
                        <p class="text-danger">${error}</p>
                        <form action="${pageContext.request.contextPath}/register" method="post">
                            <div class="mb-3">
                                <label class="form-label font-weight-bold">Tên đăng nhập (ID):</label>
                                <input name="id" class="form-control" placeholder="Nhập ID..." required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label font-weight-bold">Mật khẩu:</label>
                                <input name="password" type="password" class="form-control" placeholder="Nhập mật khẩu..." required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label font-weight-bold">Họ và tên:</label>
                                <input name="fullName" class="form-control" placeholder="Nhập họ tên..." required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label font-weight-bold">Email:</label>
                                <input name="email" type="email" class="form-control" placeholder="example@gmail.com" required>
                            </div>
                            <button class="btn btn-primary w-100 py-2 shadow-sm">ĐĂNG KÝ NGAY</button>
                            <div class="text-center mt-3">
                                <small>Đã có tài khoản? <a href="${pageContext.request.contextPath}/login">Đăng nhập</a></small>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>