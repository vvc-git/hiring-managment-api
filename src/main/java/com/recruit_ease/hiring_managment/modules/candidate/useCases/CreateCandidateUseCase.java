
package com.recruit_ease.hiring_managment.modules.candidate.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.recruit_ease.hiring_managment.modules.candidate.CandidateEntity;
import com.recruit_ease.hiring_managment.modules.candidate.CandidateRespository;
import com.recruit_ease.hiring_managment.modules.exceptions.UserFoundException;

@Service
public class CreateCandidateUseCase {

    @Autowired
    CandidateRespository candidateRespository;

    @Autowired
    PasswordEncoder passwordEncoder;

    public CandidateEntity execute(CandidateEntity candidate) {
        this.candidateRespository
            .findByEmailOrEmail(candidate.getName(), candidate.getEmail())
            .ifPresent((user) -> {
                throw new UserFoundException();
            });

        candidate.setPassword(this.passwordEncoder.encode(candidate.getPassword()));
        return candidateRespository.save(candidate);
    }

}