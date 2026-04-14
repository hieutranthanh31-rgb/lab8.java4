package com.slide1.Servlet;

import java.io.IOException;
import com.slide1.Dao.UserDao;
import com.slide1.Entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet({"/admin/user/index", "/admin/user/edit/*", "/admin/user/create", "/admin/user/update", "/admin/user/delete"})
public class UserManagementServlet extends HttpServlet {
    private UserDao dao = new UserDao();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        User formUser = new User();
        String message = "";

        try {
            if (uri.contains("edit")) {
                String id = uri.substring(uri.lastIndexOf("/") + 1);
                User user = dao.findById(id);
                if (user != null) formUser = user;
            } 
            else if (uri.contains("create")) {
                this.fillUser(req, formUser);
                dao.create(formUser);
                message = "Thêm người dùng thành công!";
                formUser = new User(); 
            } 
            else if (uri.contains("update")) {
                this.fillUser(req, formUser);
                dao.update(formUser);
                message = "Cập nhật thành công!";
            } 
            else if (uri.contains("delete")) {
                String id = req.getParameter("id");
                dao.delete(id);
                message = "Xóa người dùng thành công!";
                formUser = new User();
            }
        } catch (Exception e) {
            message = "Lỗi xử lý hệ thống!";
            e.printStackTrace();
        }

        req.setAttribute("form", formUser);
        req.setAttribute("items", dao.findAll());
        req.setAttribute("message", message);

        // Chuyển hướng đến đúng thư mục admin mà Hiếu vừa kéo vào
        req.getRequestDispatcher("/views/admin/user-mgmt.jsp").forward(req, resp);
    }

    private void fillUser(HttpServletRequest req, User user) {
        user.setId(req.getParameter("id"));
        user.setPassword(req.getParameter("password"));
        // SỬA Ở ĐÂY: Khớp với name="fullName" trong JSP của Hiếu
        user.setFullName(req.getParameter("fullName"));
        user.setEmail(req.getParameter("email"));
        user.setAdmin(Boolean.parseBoolean(req.getParameter("admin")));
    }
}