package com.mayis.DevJointProject.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthorSummaryResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
}
