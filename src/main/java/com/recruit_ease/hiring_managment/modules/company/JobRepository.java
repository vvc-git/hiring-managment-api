package com.recruit_ease.hiring_managment.modules.company;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.recruit_ease.hiring_managment.modules.company.entities.JobEntity;

public interface JobRepository extends JpaRepository<JobEntity, UUID> {


    // Spring identify every method with prefix findBy as a query method, and it will automatically generate the query based on the method name
    // In this case, it will generate a query that will find a candidate by email or name
    public Optional<JobEntity> findByCompanyIdAndTitle(UUID companyId, String title);
}
