package com.recruit_ease.hiring_managment.modules.company;

import com.recruit_ease.hiring_managment.modules.company.entities.CompanyEntity;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRespository extends JpaRepository<CompanyEntity, UUID> {

    // Spring identify every method with prefix findBy as a query method, and it will automatically generate the query based on the method name
    // In this case, it will generate a query that will find a candidate by email or name
    public Optional<CompanyEntity> findByNameOrEmail(String name, String email);
    public Optional<CompanyEntity> findByName(String username);
    
}
