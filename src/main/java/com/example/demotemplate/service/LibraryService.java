package com.example.demotemplate.service;

import com.example.demotemplate.entity.Book;
import com.example.demotemplate.entity.BorrowGive;
import com.example.demotemplate.repository.BookRepository;
import com.example.demotemplate.repository.BorrowGiveRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

@Service
public class LibraryService {

    private final BookRepository bookRepo;
    private final BorrowGiveRepository borrowRepo;

    public LibraryService(BookRepository bookRepo, BorrowGiveRepository borrowRepo) {
        this.bookRepo = bookRepo;
        this.borrowRepo = borrowRepo;
    }

    @Transactional
    public String borrowBook(String userId, String isbn) {
        Optional<Book> ob = bookRepo.findById(isbn);
        if (ob.isEmpty()) return "图书不存在";
        Book book = ob.get();
        if (book.getStock() == null || book.getStock() <= 0) return "库存不足";
        // reduce stock
        book.setStock(book.getStock() - 1);
        book.setBorrower(userId);
        book.setBorrowDate(new Date());
        bookRepo.save(book);

        BorrowGive bg = new BorrowGive();
        bg.setUserId(userId);
        bg.setBookIsbn(isbn);
        bg.setBorrowDate(new Date());
        borrowRepo.save(bg);
        return "借阅成功";
    }

    @Transactional
    public String returnBook(String userId, String isbn) {
        Optional<Book> ob = bookRepo.findById(isbn);
        if (ob.isEmpty()) return "图书不存在";
        Book book = ob.get();
        // increase stock
        book.setStock((book.getStock() == null ? 0 : book.getStock()) + 1);
        book.setBorrower(null);
        book.setBorrowDate(null);
        bookRepo.save(book);

        // update borrow record
        var list = borrowRepo.findByUserId(userId);
        for (BorrowGive bg : list) {
            if (isbn.equals(bg.getBookIsbn()) && bg.getReturnDate() == null) {
                bg.setReturnDate(new Date());
                borrowRepo.save(bg);
                break;
            }
        }
        return "归还成功";
    }
}
