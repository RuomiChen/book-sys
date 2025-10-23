package com.example.demotemplate.controller;

import com.example.demotemplate.entity.Management;
import com.example.demotemplate.entity.User;
import com.example.demotemplate.repository.ManagementRepository;
import com.example.demotemplate.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ManagementRepository manRepo;

    @GetMapping({"/", "/login"})
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String role,
                          HttpSession session,
                          Model model) {
        if ("admin".equals(role)) {
            Management admin = manRepo.findByNameAndPassword(username, password);
            if (admin != null) {
                session.setAttribute("role", "admin");
                session.setAttribute("name", admin.getName());
                session.setAttribute("id", admin.getId());
                return "redirect:/home";
            }
        } else {
            User user = userRepo.findByNameAndPassword(username, password);
            if (user != null) {
                session.setAttribute("role", "user");
                session.setAttribute("name", user.getName());
                session.setAttribute("id", user.getId());
                return "redirect:/home";
            }
        }
        model.addAttribute("error", "用户名或密码错误！");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
