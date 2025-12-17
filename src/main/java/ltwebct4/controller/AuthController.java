package ltwebct4.controller;

import jakarta.servlet.http.HttpSession;
import ltwebct4.entity.User;
import ltwebct4.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Hiển thị trang Login
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // Trả về file login.html
    }

    // Xử lý logic Đăng nhập
    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, // Đổi email thành username
                              @RequestParam String password, 
                              HttpSession session, 
                              Model model) {
        
        // Tìm user theo username
        User user = userRepository.findByUsername(username).orElse(null);

        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("currentUser", user);
            if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                return "redirect:/admin";
            } else {
                return "redirect:/";
            }
        } else {
            model.addAttribute("error", "Username hoặc mật khẩu không đúng!");
            return "login";
        }
    }

    // Đăng xuất
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Xóa session
        return "redirect:/login";
    }
}