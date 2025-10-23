package com.example.demotemplate.repository;

import com.example.demotemplate.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, String> {
}
