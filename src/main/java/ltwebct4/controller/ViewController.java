package ltwebct4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    // URL trang chủ -> Trả về giao diện User (user.html)
    @GetMapping("/")
    public String userHome() {
        return "user"; 
    }

    // URL quản trị -> Trả về giao diện Admin (admin.html)
    @GetMapping("/admin")
    public String adminHome() {
        return "admin"; 
    }
}