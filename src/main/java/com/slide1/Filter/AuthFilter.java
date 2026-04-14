package com.slide1.Filter;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.slide1.Entity.User;

@WebFilter({
    "/admin/*",
    "/account/change-password",
    "/account/edit-profile",
    "/video/like/*",
    "/video/share/*"
})
public class AuthFilter implements Filter {
    
    public static final String SECURITY_URI = "securityUri";

    @Override public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();
        
        User user = (User) session.getAttribute("user");
        String uri = req.getRequestURI();
        
        // 1. Kiểm tra xem có phải đang vào trang login không để tránh vòng lặp
        boolean isLoginPage = uri.contains("/login");

        // 2. Kiểm tra đăng nhập và quyền Admin
        // Nếu chưa đăng nhập HOẶC (vào admin mà không phải admin)
        if (!isLoginPage && (user == null || (uri.contains("/admin/") && !user.isAdmin()))) {
            
            // Lưu lại trang người dùng đang định vào để sau khi login xong thì đẩy họ quay lại đó
            session.setAttribute(AuthFilter.SECURITY_URI, uri);
            
            // Chuyển hướng về trang login (khớp với AccountServlet của Hiếu)
            resp.sendRedirect(req.getContextPath() + "/login"); 
        } else {
            // Cho phép đi tiếp
            chain.doFilter(request, response);
        }
    }

    @Override public void destroy() {}
}