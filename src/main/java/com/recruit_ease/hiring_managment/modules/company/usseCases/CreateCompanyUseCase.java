package com.recruit_ease.hiring_managment.modules.company.usseCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.recruit_ease.hiring_managment.modules.company.CompanyRespository;
import com.recruit_ease.hiring_managment.modules.company.entities.CompanyEntity;
import com.recruit_ease.hiring_managment.modules.exceptions.UserFoundException;

@Service
public class CreateCompanyUseCase {

    @Autowired
    private CompanyRespository companyRespository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public CompanyEntity execute(CompanyEntity company) {
        this.companyRespository
                .findByNameOrEmail(company.getName(), company.getEmail())
                .ifPresent((user) -> {
                    throw new UserFoundException();
                });
        company.setPassword(passwordEncoder.encode(company.getPassword()));
        return companyRespository.save(company);
    }
}
