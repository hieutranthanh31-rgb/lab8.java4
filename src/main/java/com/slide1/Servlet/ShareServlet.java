package com.slide1.Servlet;

import java.io.IOException;

import com.slide1.Dao.VideoDAO;
import com.slide1.Services.MailUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/video/share")
public class ShareServlet extends HttpServlet {

    @Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String toEmail = req.getParameter("friendEmail");
    String videoId = req.getParameter("videoId");
    String msgContent = req.getParameter("message"); // Đổi tên biến để tránh trùng với attribute

    String videoLink = "http://localhost:8080/video/detail?id=" + videoId;
    String subject = "Bạn của bạn chia sẻ một video từ PolyOE!";
    String body = "<h3>Lời nhắn:</h3><p>" + msgContent + "</p><br> Xem phim tại đây: <a href='" + videoLink + "'>" + videoLink + "</a>";

    try {
        MailUtils.send(toEmail, subject, body);
        req.setAttribute("message", "Đã chia sẻ thành công đến " + toEmail);
    } catch (Exception e) {
        req.setAttribute("message", "Gửi mail thất bại: " + e.getMessage());
        e.printStackTrace();
    }

    // Dùng Forward thay vì Redirect để giữ lại cái "message" vừa set ở trên
    // Đồng thời gọi lại VideoDAO để lấy dữ liệu video đổ ra trang detail
    VideoDAO vdao = new VideoDAO();
    req.setAttribute("video", vdao.findById(videoId));
    req.getRequestDispatcher("/views/detail.jsp").forward(req, resp);
}
}