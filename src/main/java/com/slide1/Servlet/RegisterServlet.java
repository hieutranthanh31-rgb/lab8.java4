package com.slide1.Servlet;

import java.io.IOException;
import com.slide1.Dao.UserDao;
import com.slide1.Entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDao dao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Hiển thị trang đăng ký
        req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // 1. Lấy dữ liệu từ form
            String id = req.getParameter("id");
            String password = req.getParameter("password");
            String fullName = req.getParameter("fullName");
            String email = req.getParameter("email");

            // 2. Tạo đối tượng User
            User user = new User();
            user.setId(id);
            user.setPassword(password);
            user.setFullName(fullName);
            user.setEmail(email);
            user.setAdmin(false); // Mặc định là người dùng, không phải Admin

            // 3. Gọi DAO để lưu vào CSDL
            dao.create(user);

            // 4. Thành công thì chuyển sang trang đăng nhập
            resp.sendRedirect(req.getContextPath() + "/login");
        } catch (Exception e) {
            // Thất bại (ví dụ trùng ID) thì báo lỗi lại trang đăng ký
            req.setAttribute("error", "Đăng ký không thành công. Có thể ID đã tồn tại!");
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
        }
    }
}