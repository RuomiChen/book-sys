package com.example.demotemplate.controller;

import com.example.demotemplate.entity.User;
import com.example.demotemplate.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", repo.findAll());
        return "user-list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("user", new User());
        return "user-edit";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        model.addAttribute("user", repo.findById(id).orElse(new User()));
        return "user-edit";
    }

    @PostMapping("/save")
    public String save(User user) {
        repo.save(user);
        return "redirect:/users";
    }
}
