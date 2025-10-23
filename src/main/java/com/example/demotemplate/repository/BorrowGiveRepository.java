package com.example.demotemplate.repository;

import com.example.demotemplate.entity.BorrowGive;
import com.example.demotemplate.entity.BorrowGiveId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowGiveRepository extends JpaRepository<BorrowGive, BorrowGiveId> {
    List<BorrowGive> findByUserId(String userId);
    List<BorrowGive> findByBookIsbn(String bookIsbn);
    boolean existsByUserId(String userId);
    void deleteAllByUserId(String userId);
}
