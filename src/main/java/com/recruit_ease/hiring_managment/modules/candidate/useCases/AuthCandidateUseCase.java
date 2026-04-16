package com.recruit_ease.hiring_managment.modules.candidate.useCases;

import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;

import javax.naming.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.recruit_ease.hiring_managment.modules.candidate.CandidateRespository;
import com.recruit_ease.hiring_managment.modules.candidate.dto.AuthCandidateRequestDTO;
import com.recruit_ease.hiring_managment.modules.candidate.dto.AuthCandidateResponseDTO;

@Service
public class AuthCandidateUseCase {

    @Autowired
    CandidateRespository candidateRespository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Value("${security.token.secret.candidate}")
    private String secretKey;


    public AuthCandidateResponseDTO execute(AuthCandidateRequestDTO authCandidateRequestDTO) throws AuthenticationException {
        var company = this.candidateRespository
                .findByName(authCandidateRequestDTO.name())
                .orElseThrow(() -> new UsernameNotFoundException("username/password not found"));

        // generate token and return
        boolean isMatch = this.passwordEncoder.matches(authCandidateRequestDTO.password(), company.getPassword());
        if (!isMatch) {
            throw new AuthenticationException();
        }

        var expiresIn = Instant.now().plus(Duration.ofMinutes(10));
        String token = JWT.create()
                .withIssuer("recruit_ease")
                .withSubject(company.getId().toString())
                .withExpiresAt(expiresIn)
                .withClaim("roles", Arrays.asList("candidate"))
                .sign(Algorithm.HMAC256(this.secretKey));

        return AuthCandidateResponseDTO.builder()
            .access_token(token)
            .expires_in(expiresIn.toEpochMilli())
            .build();
    }
    
}
