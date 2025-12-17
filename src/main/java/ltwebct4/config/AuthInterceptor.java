package ltwebct4.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ltwebct4.entity.User;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("currentUser");
        String uri = request.getRequestURI();

        // 1. Nếu chưa đăng nhập -> Đá về trang Login
        if (user == null) {
            response.sendRedirect("/login");
            return false;
        }

        // 2. Nếu cố vào trang Admin mà Role không phải ADMIN
        if (uri.startsWith("/admin") && !"ADMIN".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect("/"); // Đá về trang chủ user
            return false;
        }

        // 3. Admin vào trang chủ -> trang admin luôn
        if (uri.equals("/") && "ADMIN".equalsIgnoreCase(user.getRole())) {
             response.sendRedirect("/admin");
             return false;
        }

        return true; // Cho phép đi tiếp
    }
}