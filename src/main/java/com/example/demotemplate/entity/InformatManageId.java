package com.example.demotemplate.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class InformatManageId implements Serializable {
    private String manId;
    private String userId;
}
