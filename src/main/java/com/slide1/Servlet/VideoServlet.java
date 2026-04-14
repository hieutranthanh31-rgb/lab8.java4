package com.slide1.Servlet;

import java.io.IOException;
import java.util.List;
import com.slide1.Dao.VideoDAO;
import com.slide1.Entity.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Thêm các đường dẫn rỗng "" hoặc "/" để làm trang mặc định
@WebServlet({"/index", "/home", ""}) 
public class VideoServlet extends HttpServlet {
    VideoDAO dao = new VideoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Lấy từ khóa tìm kiếm
        String keyword = req.getParameter("keyword");
        List<Video> list;

        // Logic: Nếu có từ khóa thì tìm, không thì lấy hết (giúp khởi động là thấy phim)
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = dao.findByKeyword(keyword);
        } else {
            list = dao.findAll(); 
        }

        // 2. Đẩy danh sách video ra giao diện
        req.setAttribute("videos", list);

        // 3. Quan trọng: Kiểm tra lại đường dẫn file JSP
        // Nếu file index.jsp của Hiếu nằm trong thư mục 'views', hãy sửa thành "/views/index.jsp"
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}