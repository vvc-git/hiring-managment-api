package com.recruit_ease.hiring_managment.modules.company.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.recruit_ease.hiring_managment.modules.company.entities.CompanyEntity;
import com.recruit_ease.hiring_managment.modules.company.usseCases.CreateCompanyUseCase;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/companies")
public class CompanyController {
    
    @Autowired
    CreateCompanyUseCase createCompanyUseCase;

    @PostMapping("/create")
    public ResponseEntity<Object> createCompany(@Valid @RequestBody CompanyEntity company) {

        try {
            var result = this.createCompanyUseCase.execute(company);
            return ResponseEntity.ok().body("Company created successfully with id: " + result.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
}
