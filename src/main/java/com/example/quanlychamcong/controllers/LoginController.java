package com.example.quanlychamcong.controllers;

import com.example.quanlychamcong.services.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import java.util.Map;

@Controller
public class LoginController {

    @Autowired
    private LoginService loginService;

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam("username") String username,
                               @RequestParam("password") String password,
                               HttpSession session,
                               Model model) {
        
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            model.addAttribute("error", "Vui lòng nhập đầy đủ tài khoản và mật khẩu.");
            return "login";
        }

        Map<String, Object> doanhNghiepInfo = loginService.login(username, password);

        if (doanhNghiepInfo != null) {
            session.setAttribute("doanhNghiepId", doanhNghiepInfo.get("id"));
            session.setAttribute("tenDoanhNghiep", doanhNghiepInfo.get("ten_doanh_nghiep"));
            return "redirect:/dashboard"; // Chuyển hướng đến trang chính
        } else {
            model.addAttribute("error", "Sai tên đăng nhập hoặc mật khẩu.");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
