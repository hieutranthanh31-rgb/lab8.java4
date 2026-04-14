package com.slide1.Servlet;

import java.io.IOException;
import com.slide1.Dao.VideoDAO;    
import com.slide1.Services.MailUtils;
import com.slide1.Entity.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet({"/admin/video/index", "/admin/video/create", "/admin/video/update", "/admin/video/delete", "/admin/video/edit/*"})
public class VideoManagementServlet extends HttpServlet {
    private VideoDAO dao = new VideoDAO();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        Video formVideo = new Video(); // Đối tượng để chứa dữ liệu đổ lên form

        if (uri.contains("edit")) {
            // Lấy ID từ URL (ví dụ: /admin/video/edit/V001)
            String id = uri.substring(uri.lastIndexOf("/") + 1);
            formVideo = dao.findById(id);
        } else if (uri.contains("create")) {
            try {
                this.fillVideo(req, formVideo);
                dao.create(formVideo);
                req.setAttribute("message", "Thêm mới thành công!");
            } catch (Exception e) { req.setAttribute("message", "Lỗi thêm mới!"); }
        } else if (uri.contains("update")) {
            try {
                this.fillVideo(req, formVideo);
                dao.update(formVideo);
                req.setAttribute("message", "Cập nhật thành công!");
            } catch (Exception e) { req.setAttribute("message", "Lỗi cập nhật!"); }
        } else if (uri.contains("delete")) {
            try {
                String id = req.getParameter("id");
                dao.delete(id);
                formVideo = new Video(); // Xóa xong thì reset form trắng
                req.setAttribute("message", "Xóa thành công!");
            } catch (Exception e) { req.setAttribute("message", "Lỗi xóa!"); }
        }

        // Đổ danh sách và đối tượng form vào request để JSP hiển thị
        req.setAttribute("form", formVideo);
        req.setAttribute("items", dao.findAll());
        req.getRequestDispatcher("/views/admin/video-mgmt.jsp").forward(req, resp);
    }

    // Hàm phụ để lấy dữ liệu từ Form nhập vào Object Video
    private void fillVideo(HttpServletRequest req, Video video) {
        video.setId(req.getParameter("id"));
        video.setTitle(req.getParameter("title"));
        video.setPoster(req.getParameter("poster"));
        video.setDescription(req.getParameter("description"));
        video.setActive(Boolean.parseBoolean(req.getParameter("active")));
        // views mặc định là 0 khi tạo mới
        String views = req.getParameter("views");
        video.setViews(views == null ? 0 : Integer.parseInt(views));
    }
}