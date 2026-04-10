package com.recruit_ease.hiring_managment.modules.company.usseCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.recruit_ease.hiring_managment.modules.company.CompanyRespository;
import com.recruit_ease.hiring_managment.modules.company.entities.CompanyEntity;
import com.recruit_ease.hiring_managment.modules.exceptions.UserFoundException;

@Service
public class CreateCompanyUseCase {

    @Autowired
    CompanyRespository companyRespository;

    public CompanyEntity execute(CompanyEntity company) {
        this.companyRespository
            .findByEmailOrEmail(company.getName(), company.getEmail())
            .ifPresent((user) -> {
                throw new UserFoundException();
            });
        return companyRespository.save(company);
    }
}
