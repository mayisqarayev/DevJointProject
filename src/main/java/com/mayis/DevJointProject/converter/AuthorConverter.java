package com.mayis.DevJointProject.converter;

import com.mayis.DevJointProject.dto.AuthorRequestDto;
import com.mayis.DevJointProject.dto.AuthorResponseDto;
import com.mayis.DevJointProject.dto.AuthorSummaryResponseDto;
import com.mayis.DevJointProject.model.entity.AuthorEntity;
import org.springframework.stereotype.Component;

@Component
public class AuthorConverter {

    public AuthorEntity toEntity(AuthorRequestDto request) {
        if (request == null) {
            return null;
        }
        return AuthorEntity.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .birthDate(request.getBirthDate())
                .biography(request.getBiography())
                .build();
    }

    public AuthorResponseDto toResponse(AuthorEntity author) {
        if (author == null) {
            return null;
        }
        AuthorResponseDto response = new AuthorResponseDto();
        response.setId(author.getId());
        response.setFirstName(author.getFirstName());
        response.setLastName(author.getLastName());
        response.setBirthDate(author.getBirthDate());
        response.setBiography(author.getBiography());
        response.setBookCount(author.getBooks() == null ? 0 : author.getBooks().size());
        return response;
    }

    public AuthorSummaryResponseDto toSummaryResponse(AuthorEntity author) {
        if (author == null) {
            return null;
        }
        return new AuthorSummaryResponseDto(author.getId(), author.getFirstName(), author.getLastName());
    }

    public void updateEntityFromRequest(AuthorEntity author, AuthorRequestDto request) {
        author.setFirstName(request.getFirstName());
        author.setLastName(request.getLastName());
        author.setBirthDate(request.getBirthDate());
        author.setBiography(request.getBiography());
    }
}