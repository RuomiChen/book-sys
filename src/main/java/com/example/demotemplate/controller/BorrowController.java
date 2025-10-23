package com.example.demotemplate.controller;

import com.example.demotemplate.repository.BookRepository;
import com.example.demotemplate.service.LibraryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/borrow")
public class BorrowController {

    private final BookRepository bookRepo;
    private final LibraryService libraryService;

    public BorrowController(BookRepository bookRepo, LibraryService libraryService) {
        this.bookRepo = bookRepo;
        this.libraryService = libraryService;
    }

    @GetMapping
    public String page(Model model) {
        model.addAttribute("books", bookRepo.findAll());
        return "borrow";
    }

    @PostMapping("/action")
    public String action(@RequestParam String isbn, @RequestParam String action, HttpSession session, Model model) {
        String userId = (String) session.getAttribute("id");
        if (userId == null) {
            model.addAttribute("error", "请先登录");
            return "login";
        }
        String msg;
        if ("borrow".equals(action)) {
            msg = libraryService.borrowBook(userId, isbn);
        } else {
            msg = libraryService.returnBook(userId, isbn);
        }
        model.addAttribute("message", msg);
        model.addAttribute("books", bookRepo.findAll());
        return "borrow";
    }
}
