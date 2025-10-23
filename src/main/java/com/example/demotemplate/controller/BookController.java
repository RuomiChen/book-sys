package com.example.demotemplate.controller;

import com.example.demotemplate.entity.Book;
import com.example.demotemplate.repository.BookRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository repo;

    @GetMapping
    public String list(HttpSession session,Model model) {
        model.addAttribute("books", repo.findAll());
        model.addAttribute("role", session.getAttribute("role"));

        return "book-list";
    }

    @GetMapping("/add")
    public String add( Model model) {
        model.addAttribute("book", new Book());

        return "book-edit";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        model.addAttribute("book", repo.findById(id).orElse(new Book()));
        return "book-edit";
    }

    @PostMapping("/save")
    public String save(Book book) {
        repo.save(book);
        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") String id) {
        repo.deleteById(id);
        return "redirect:/books";
    }
}
