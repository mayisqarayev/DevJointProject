package com.mayis.DevJointProject.service;

import com.mayis.DevJointProject.converter.PublisherConverter;
import com.mayis.DevJointProject.dto.PublisherRequestDto;
import com.mayis.DevJointProject.dto.PublisherResponseDto;
import com.mayis.DevJointProject.exception.ResourceNotFoundException;
import com.mayis.DevJointProject.model.entity.PublisherEntity;
import com.mayis.DevJointProject.repository.PublisherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PublisherService{

    private final PublisherRepository publisherRepository;
    private final PublisherConverter publisherConverter;

    public PublisherService(PublisherRepository publisherRepository, PublisherConverter publisherConverter) {
        this.publisherRepository = publisherRepository;
        this.publisherConverter = publisherConverter;
    }

    public PublisherResponseDto create(PublisherRequestDto request) {
        PublisherEntity publisher = publisherConverter.toEntity(request);
        return publisherConverter.toResponse(publisherRepository.save(publisher));
    }

    @Transactional(readOnly = true)
    public PublisherResponseDto findById(Long id) {
        return publisherConverter.toResponse(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<PublisherResponseDto> findAll() {
        return publisherRepository.findAll().stream()
                .map(publisherConverter::toResponse)
                .toList();
    }

    public PublisherResponseDto update(Long id, PublisherRequestDto request) {
        PublisherEntity publisher = findOrThrow(id);
        publisherConverter.updateEntityFromRequest(publisher, request);
        return publisherConverter.toResponse(publisherRepository.save(publisher));
    }

    public void delete(Long id) {
        if (!publisherRepository.existsById(id)) {
            throw new ResourceNotFoundException("Publisher :" + id);
        }
        publisherRepository.deleteById(id);
    }

    private PublisherEntity findOrThrow(Long id) {
        return publisherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Publisher :" + id));
    }
}