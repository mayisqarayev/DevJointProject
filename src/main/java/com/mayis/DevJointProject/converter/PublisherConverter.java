package com.mayis.DevJointProject.converter;

import com.mayis.DevJointProject.dto.PublisherRequestDto;
import com.mayis.DevJointProject.dto.PublisherResponseDto;
import com.mayis.DevJointProject.dto.PublisherSummaryResponseDto;
import com.mayis.DevJointProject.model.entity.PublisherEntity;
import org.springframework.stereotype.Component;

@Component
public class PublisherConverter {

    public PublisherEntity toEntity(PublisherRequestDto request) {
        if (request == null) {
            return null;
        }
        return PublisherEntity.builder()
                .name(request.getName())
                .address(request.getAddress())
                .country(request.getCountry())
                .build();
    }

    public PublisherResponseDto toResponse(PublisherEntity publisher) {
        if (publisher == null) {
            return null;
        }
        PublisherResponseDto response = new PublisherResponseDto();
        response.setId(publisher.getId());
        response.setName(publisher.getName());
        response.setAddress(publisher.getAddress());
        response.setCountry(publisher.getCountry());
        response.setBookCount(publisher.getBooks() == null ? 0 : publisher.getBooks().size());
        return response;
    }

    public PublisherSummaryResponseDto toSummaryResponse(PublisherEntity publisher) {
        if (publisher == null) {
            return null;
        }
        return new PublisherSummaryResponseDto(publisher.getId(), publisher.getName());
    }

    public void updateEntityFromRequest(PublisherEntity publisher, PublisherRequestDto request) {
        publisher.setName(request.getName());
        publisher.setAddress(request.getAddress());
        publisher.setCountry(request.getCountry());
    }
}