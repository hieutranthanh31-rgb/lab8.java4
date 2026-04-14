package com.slide1.Servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.slide1.Dao.VideoDAO;
import com.slide1.Entity.User;

@WebServlet("/video/like")
public class LikeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Lấy videoId từ tham số trên URL (ví dụ: ?id=V001)
        String videoId = request.getParameter("id");
        
        // 2. Lấy thông tin User từ Session để biết ai đang Like
        User user = (User) request.getSession().getAttribute("user");

        // 3. Kiểm tra bảo mật: Nếu chưa đăng nhập thì bắt đi Login
        if (user == null) {
            // Lưu thông báo lỗi để hiển thị ở trang login
            request.setAttribute("message", "Vui lòng đăng nhập để sử dụng tính năng này!");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
            return;
        }

        try {
            // 4. Khởi tạo VideoDAO (nơi chứa hàm toggleLike viết ké)
            VideoDAO vdao = new VideoDAO();
            
            // 5. Gọi hàm xử lý: Chưa like thì thêm, like rồi thì xóa
            vdao.toggleLike(user, videoId);
            
            // 6. Sau khi xử lý xong, quay lại trang chi tiết video để cập nhật trạng thái
            // request.getContextPath() giúp đường dẫn luôn đúng dù deploy ở đâu
            response.sendRedirect(request.getContextPath() + "/video/detail?id=" + videoId);
            
        } catch (Exception e) {
            e.printStackTrace();
            // Nếu có lỗi hệ thống, đẩy về trang chủ cho an toàn
            response.sendRedirect(request.getContextPath() + "/index");
        }
    }
}