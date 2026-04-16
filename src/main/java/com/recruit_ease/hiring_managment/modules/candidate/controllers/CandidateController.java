package com.recruit_ease.hiring_managment.modules.candidate.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.recruit_ease.hiring_managment.modules.candidate.CandidateEntity;
import com.recruit_ease.hiring_managment.modules.candidate.useCases.CreateCandidateUseCase;
import com.recruit_ease.hiring_managment.modules.exceptions.UserFoundException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    @Autowired
    CreateCandidateUseCase createCandidateUseCase;


    @GetMapping
    public ResponseEntity<Object> getCandidates() {
        return ResponseEntity.ok("Hello world");
    }

    @PostMapping("/create")
    public ResponseEntity<Object> createCandidate(@Valid @RequestBody CandidateEntity candidate) {
        try {
            var result = this.createCandidateUseCase.execute(candidate);
            return ResponseEntity.ok().body(result);
        } catch (UserFoundException e) {
            
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}