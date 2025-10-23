package com.example.demotemplate.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "management")
@Data
public class Management {

    @Id
    @Column(name = "ManID", length = 20)
    private String id;

    @Column(name = "Manname", nullable = false, length = 20)
    private String name;

    @Column(name = "ManMIMA", nullable = false, length = 30)
    private String password;

    @Column(name = "Mansex", length = 2)
    private String sex;
}
