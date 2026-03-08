package fit.hutech.spring.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        // Chỉ đường tới thư mục templates/home/ và lấy file index.html
        return "home/index"; 
    }
}