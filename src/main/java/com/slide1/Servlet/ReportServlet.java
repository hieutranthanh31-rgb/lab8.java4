package com.slide1.Servlet;

import java.io.IOException;
import java.util.List;
import com.slide1.Dao.VideoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/report")
public class ReportServlet extends HttpServlet {
    VideoDAO vdao = new VideoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Gọi hàm báo cáo từ VideoDAO đã viết ở các bước trước
        List<Object[]> shareReport = vdao.reportSharedVideo();
        
        // Đặt tên biến là 'reportList' để khớp với file report.jsp của Hiếu
        req.setAttribute("reportList", shareReport);
        
        // Đường dẫn đến file jsp bạn vừa gửi
        req.getRequestDispatcher("/views/admin/report.jsp").forward(req, resp);
    }
}