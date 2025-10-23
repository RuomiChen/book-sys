package com.example.demotemplate.controller;

import com.example.demotemplate.entity.InformatManage;
import com.example.demotemplate.entity.User;
import com.example.demotemplate.repository.BorrowGiveRepository;
import com.example.demotemplate.repository.InformatManageRepository;
import com.example.demotemplate.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/manage")
public class ManageController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private BorrowGiveRepository borrowGiveRepo;

    @Autowired
    private InformatManageRepository informatManageRepo;

    @Transactional(readOnly = true)
    @GetMapping("/users")
    public String manageUsers(Model model) {
        List<User> users = userRepo.findAll();  // 默认会拉取借阅记录，如果是 LAZY 需要事务
        model.addAttribute("users", users);
        return "manage-users";
    }

    @GetMapping("/users/delete/{id}")
    @Transactional
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        // 先删除该用户的借阅记录
        borrowGiveRepo.deleteAllByUserId(id);

        informatManageRepo.deleteAllByUserId(id);
        // 删除其他依赖表记录
        userRepo.deleteById(id);

        redirectAttributes.addFlashAttribute("message", "用户及其借阅记录删除成功！");
        return "redirect:/manage/users";
    }
}
