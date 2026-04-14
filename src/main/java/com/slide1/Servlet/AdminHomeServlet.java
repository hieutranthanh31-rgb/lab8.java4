package com.slide1.Servlet;

import java.io.IOException;
import com.slide1.Dao.UserDao;
import com.slide1.Dao.VideoDAO;
import com.slide1.Entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/home")
public class AdminHomeServlet extends HttpServlet {
    private VideoDAO vdao = new VideoDAO();
    private UserDao udao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Kiểm tra quyền Admin từ Session
        User currentUser = (User) req.getSession().getAttribute("user");
        
        if (currentUser == null || !currentUser.isAdmin()) {
            // Nếu không phải Admin, đẩy về trang chủ video
            resp.sendRedirect(req.getContextPath() + "/index");
            return;
        }

        // 2. Lấy dữ liệu thống kê để hiển thị lên Dashboard
        try {
            req.setAttribute("totalVideos", vdao.findAll().size());
            req.setAttribute("totalUsers", udao.findAll().size());
            // Hiếu có thể thêm các list khác nếu trang home.jsp cần hiển thị bảng
            req.setAttribute("videos", vdao.findAll()); 
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. Forward tới trang giao diện Admin Home
        req.getRequestDispatcher("/views/admin/home.jsp").forward(req, resp);
    }
}