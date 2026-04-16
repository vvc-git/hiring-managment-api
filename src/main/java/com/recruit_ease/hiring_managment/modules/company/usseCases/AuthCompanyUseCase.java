package com.recruit_ease.hiring_managment.modules.company.usseCases;

import javax.naming.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.recruit_ease.hiring_managment.modules.company.CompanyRespository;
import com.recruit_ease.hiring_managment.modules.company.dto.AuthCompanyDTO;

@Service
public class AuthCompanyUseCase {

    @Autowired
    CompanyRespository companyRespository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${security.token.secret}")
    private String secretKey;

    public String execute(AuthCompanyDTO authCompanyDTO) throws AuthenticationException {
        var company = this.companyRespository
                .findByName(authCompanyDTO.getName
                    ())
                .orElseThrow(() -> new UsernameNotFoundException("username/password not found"));

        // generate token and return
        boolean isMatch = this.passwordEncoder.matches(authCompanyDTO.getPassword(), company.getPassword());
        if (!isMatch) {
            throw new AuthenticationException();
        }

        String token = JWT.create()
                .withIssuer("recruit_ease")
                .withSubject(company.getId().toString())
                .withClaim("roles", "COMPANY")
                .sign(com.auth0.jwt.algorithms.Algorithm.HMAC256(this.secretKey));
        return token;
    }

}
