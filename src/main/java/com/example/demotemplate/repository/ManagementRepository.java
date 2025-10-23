package com.example.demotemplate.repository;

import com.example.demotemplate.entity.Management;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManagementRepository extends JpaRepository<Management, String> {
    Management findByNameAndPassword(String name, String password);
}
