package com.recruit_ease.hiring_managment.modules.candidate.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthCandidateResponseDTO {
    
    // using underline here is a convention for access token
    private String access_token;
    private Long expires_in;
}
