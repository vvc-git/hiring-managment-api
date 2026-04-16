package com.recruit_ease.hiring_managment.modules.company.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;

import com.recruit_ease.hiring_managment.modules.company.JobRepository;
import com.recruit_ease.hiring_managment.modules.company.dto.CreateJobDTO;
import com.recruit_ease.hiring_managment.modules.company.entities.JobEntity;

import jakarta.validation.Valid;

@RestController
@RequestMapping("auth/companies/jobs")
public class JobController {

    @Autowired
    JobRepository jobRepository;

    @PostMapping("/create")
    @PreAuthorize("hasRole('COMPANY')")
    public ResponseEntity<Object> createJob(@Valid @RequestBody CreateJobDTO createJobDTO, HttpServletRequest request) {
        var companyId = request.getAttribute("company_id");
        System.out.println("Company ID from request attribute: " + companyId);

        var jobEntity = JobEntity.builder()
                .title(createJobDTO.getTitle())
                .companyId(UUID.fromString(companyId.toString()))
                .benefits(createJobDTO.getBenefits())
                .description(createJobDTO.getDescription())
                .level(createJobDTO.getLevel())
                .build();

        try {
            var result = this.jobRepository.save(jobEntity);
            return ResponseEntity.ok().body("Job created successfully with id: " + result.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
