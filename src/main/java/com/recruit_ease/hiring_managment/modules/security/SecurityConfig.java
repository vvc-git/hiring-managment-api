
package com.recruit_ease.hiring_managment.modules.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private SecurityCompanyFilter securityCompanyFilter;

    @Autowired
    private SecurityCandidateFilter securityCandidateFilter;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers("/candidates/**").permitAll()
                            .requestMatchers("/companies/**").permitAll()
                            .requestMatchers("/auth/companies/**").permitAll()
                            .requestMatchers("/auth/candidates/**").permitAll();
                    auth.anyRequest().authenticated();
                })
                .addFilterBefore(this.securityCompanyFilter, BasicAuthenticationFilter.class)
                .addFilterBefore(this.securityCandidateFilter, BasicAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        // For enconder, we will use this implementation of password encoder.
        return new BCryptPasswordEncoder();
    }

}
