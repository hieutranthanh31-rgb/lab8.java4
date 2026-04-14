package com.slide1.Servlet;

import java.io.IOException;
import com.slide1.Dao.VideoDAO;
import com.slide1.Entity.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/video/detail")
public class VideoDetailServlet extends HttpServlet {
    VideoDAO vdao = new VideoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id"); 
        
        if (id != null) {
            Video video = vdao.findById(id);
            if (video != null) {
                // Tăng lượt xem lên 1
                video.setViews(video.getViews() + 1);
                vdao.update(video); // Cập nhật lại vào MariaDB
                
                req.setAttribute("video", video);
            }
        }
        
        req.getRequestDispatcher("/views/detail.jsp").forward(req, resp);
    }
}