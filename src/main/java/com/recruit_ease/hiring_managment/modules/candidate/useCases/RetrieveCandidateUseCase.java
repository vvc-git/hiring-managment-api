package com.recruit_ease.hiring_managment.modules.candidate.useCases;

import java.util.UUID;

import javax.naming.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.recruit_ease.hiring_managment.modules.candidate.CandidateRespository;
import com.recruit_ease.hiring_managment.modules.candidate.dto.ProfileCandidateResponseDTO;

@Service
public class RetrieveCandidateUseCase {

    @Autowired
    CandidateRespository candidateRespository;

    public ProfileCandidateResponseDTO execute(UUID candidateId) throws AuthenticationException {
         var candidate = this.candidateRespository
                .findById(candidateId)
                .orElseThrow(() -> new UsernameNotFoundException("username/password not found"));
        
        return ProfileCandidateResponseDTO.builder()
            .name(candidate.getName())
            .description(candidate.getDescription())
            .curriculium(candidate.getCurriculium())
            .build();
    }
}