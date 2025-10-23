package com.example.demotemplate.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @Column(name = "bookISBN", length = 20)
    private String isbn;

    @Column(name = "bookNAME", nullable = false, length = 100)
    private String name;

    @Column(name = "bookPRICE", nullable = false)
    private BigDecimal price;

    @Column(name = "bookjieyueren", length = 20)
    private String borrower;

    @Temporal(TemporalType.DATE)
    @Column(name = "bookdata")
    private Date borrowDate;

    @Column(name = "kucun")
    private Integer stock;
}
