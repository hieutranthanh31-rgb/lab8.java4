package com.slide1.Servlet;

import java.io.IOException;
import com.slide1.Dao.UserDao;
import com.slide1.Entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet({"/login", "/logout"})
public class AccountServlet extends HttpServlet {
    UserDao dao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        
        if (uri.endsWith("/login")) {
            // Hiển thị trang Login từ folder views
            req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
        } else if (uri.endsWith("/logout")) {
            // Xóa sạch session để đăng xuất
            req.getSession().invalidate();
            // Đăng xuất xong quay về trang chủ
            resp.sendRedirect(req.getContextPath() + "/index");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        
        if (uri.endsWith("/login")) {
            String id = req.getParameter("username");
            String pw = req.getParameter("password");
            boolean remember = req.getParameter("remember") != null;

            // Tìm user dựa trên ID hoặc Email
            User user = dao.findByIdOrEmail(id);

            if (user != null && user.getPassword().equals(pw)) {
                // 1. Lưu User vào Session (Quan trọng để JSP kiểm tra quyền)
                HttpSession session = req.getSession();
                session.setAttribute("user", user);

                // 2. Xử lý Cookie để ghi nhớ đăng nhập
                Cookie ckUser = new Cookie("username", id);
                Cookie ckPass = new Cookie("password", pw);
                if (remember) {
                    ckUser.setMaxAge(24 * 60 * 60); // 1 ngày
                    ckPass.setMaxAge(24 * 60 * 60);
                } else {
                    ckUser.setMaxAge(0);
                    ckPass.setMaxAge(0);
                }
                resp.addCookie(ckUser);
                resp.addCookie(ckPass);

                // 3. ĐIỀU HƯỚNG: Luôn quay về trang chủ
                // Dù là Admin hay User, đăng nhập xong đều về index để xem phim
                // Các nút quản trị sẽ tự hiện ở index.jsp nhờ thẻ <c:if>
                resp.sendRedirect(req.getContextPath() + "/index");

            } else {
                // Đăng nhập thất bại
                req.setAttribute("message", "Sai tài khoản hoặc mật khẩu!");
                req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
            }
        }
    }
}