package com.slide1.Services;

import java.io.IOException;

import com.slide1.Dao.UserDao;
import com.slide1.Entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/forgot-password")
public class ForgotPWServlet extends HttpServlet {
    UserDao dao = new UserDao();
    
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        User user = dao.findByIdOrEmail(email); // Hàm này Hiếu đã có ở Lab 7

        if (user != null) {
            String subject = "Lấy lại mật khẩu PolyOE";
            String body = "Mật khẩu của bạn là: " + user.getPassword();
            try {
                com.slide1.Services.MailUtils.send(email, subject, body);
                req.setAttribute("message", "Mật khẩu đã được gửi vào Email!");
            } catch (Exception e) {
                req.setAttribute("message", "Lỗi gửi mail: " + e.getMessage());
            }
        } else {
            req.setAttribute("message", "Email không tồn tại trong hệ thống!");
        }
        req.getRequestDispatcher("/views/forgot.jsp").forward(req, resp);
    }
}
