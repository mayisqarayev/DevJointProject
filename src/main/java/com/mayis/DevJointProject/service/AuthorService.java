package com.mayis.DevJointProject.service;

import com.mayis.DevJointProject.converter.AuthorConverter;
import com.mayis.DevJointProject.dto.AuthorRequestDto;
import com.mayis.DevJointProject.dto.AuthorResponseDto;
import com.mayis.DevJointProject.exception.ResourceNotFoundException;
import com.mayis.DevJointProject.model.entity.AuthorEntity;
import com.mayis.DevJointProject.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorConverter authorConverter;

    public AuthorService(AuthorRepository authorRepository, AuthorConverter authorConverter) {
        this.authorRepository = authorRepository;
        this.authorConverter = authorConverter;
    }

    public AuthorResponseDto create(AuthorRequestDto request) {
        AuthorEntity author = authorConverter.toEntity(request);
        return authorConverter.toResponse(authorRepository.save(author));
    }

    @Transactional(readOnly = true)
    public AuthorResponseDto findById(Long id) {
        AuthorEntity author = findOrThrow(id);
        return authorConverter.toResponse(author);
    }

    @Transactional(readOnly = true)
    public List<AuthorResponseDto> findAll() {
        return authorRepository.findAll().stream()
                .map(authorConverter::toResponse)
                .toList();
    }

    public AuthorResponseDto update(Long id, AuthorRequestDto request) {
        AuthorEntity author = findOrThrow(id);
        authorConverter.updateEntityFromRequest(author, request);
        return authorConverter.toResponse(authorRepository.save(author));
    }

    public void delete(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Author: " + id);
        }
        authorRepository.deleteById(id);
    }

    private AuthorEntity findOrThrow(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author: " + id));
    }
}