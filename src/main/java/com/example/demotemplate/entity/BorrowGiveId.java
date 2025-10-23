package com.example.demotemplate.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class BorrowGiveId implements Serializable {
    private String userId;
    private String bookIsbn;
}
