package com.recruit_ease.hiring_managment.modules.candidate;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRespository extends JpaRepository<CandidateEntity, UUID> {   
}
