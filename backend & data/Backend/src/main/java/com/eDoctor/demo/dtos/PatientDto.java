package com.eDoctor.demo.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientDto {

    private Long id;
    private String prenom;
    private String nom;
    private String email;
    private String token;
    private String role;
    private Integer age;
    private String region;

}