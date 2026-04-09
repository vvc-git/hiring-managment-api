package com.recruit_ease.hiring_managment.modules.candidate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CandidateEntity {

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotBlank
    private String password;

    private String description;
    private String curriculium;

}
