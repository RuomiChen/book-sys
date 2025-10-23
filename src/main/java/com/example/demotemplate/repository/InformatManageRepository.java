package com.example.demotemplate.repository;

import com.example.demotemplate.entity.InformatManage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InformatManageRepository extends JpaRepository<InformatManage, String> {
    void deleteAllByUserId(String userId);
}