package com.example.demotemplate.controller;

import com.example.demotemplate.entity.Management;
import com.example.demotemplate.repository.ManagementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admins")
public class AdminController {

    @Autowired
    private ManagementRepository repo;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("admins", repo.findAll());
        return "admin-list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("admin", new Management());
        return "admin-edit";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        model.addAttribute("admin", repo.findById(id).orElse(new Management()));
        return "admin-edit";
    }

    @PostMapping("/save")
    public String save(Management admin) {
        repo.save(admin);
        return "redirect:/admins";
    }
}
