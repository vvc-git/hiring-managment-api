package com.recruit_ease.hiring_managment.modules.company.provider;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;

import org.springframework.beans.factory.annotation.Value;

@Service
public class JWTProvider {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${security.token.secret}")
    private String secretKey;

    public String validateToken(String token) {
        token = token.replace("Bearer ", "");

        try {
            var subject = JWT.require(Algorithm.HMAC256(this.secretKey))
                .build()
                .verify(token)
                .getSubject();
            return subject;
        } catch (JWTVerificationException e) {
            return "";
        }
    }

}
