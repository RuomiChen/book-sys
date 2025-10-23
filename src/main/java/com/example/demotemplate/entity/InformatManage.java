package com.example.demotemplate.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "informat_manage")
@Data
@IdClass(InformatManageId.class)
public class InformatManage {
    @Id
    @Column(name = "ManID")
    private String manId;

    @Id
    @Column(name = "UsersID")
    private String userId;
}
