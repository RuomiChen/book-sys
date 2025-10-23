package com.example.demotemplate.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "borrow_give")
@Data
@IdClass(BorrowGiveId.class)
public class BorrowGive {

    @Id
    @Column(name = "UsersID")
    private String userId;

    @Id
    @Column(name = "bookISBN")
    private String bookIsbn;

    @Temporal(TemporalType.DATE)
    @Column(name = "borrow_date", nullable = false)
    private Date borrowDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "return_date")
    private Date returnDate;
}
