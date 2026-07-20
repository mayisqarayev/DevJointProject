package com.mayis.DevJointProject.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthorRequestDto {
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String biography;
}