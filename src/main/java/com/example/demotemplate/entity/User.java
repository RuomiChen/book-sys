package com.example.demotemplate.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "Users")
@Data
public class User {

    @Id
    @Column(name = "UsersID", length = 20)
    private String id;

    @Column(name = "UsersNAME", nullable = false, length = 20)
    private String name;

    @Column(name = "UsersMIMA", nullable = false, length = 30)
    private String password;

    @Column(name = "Usersex", length = 2)
    private String sex;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "UsersID", referencedColumnName = "UsersID", insertable = false, updatable = false)
    private List<BorrowGive> borrowRecords;
}
