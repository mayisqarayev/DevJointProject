package com.mayis.DevJointProject.converter;

import com.mayis.DevJointProject.dto.CategoryRequestDto;
import com.mayis.DevJointProject.dto.CategoryResponseDto;
import com.mayis.DevJointProject.model.entity.CategoryEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoryConverter {

    public CategoryEntity toEntity(CategoryRequestDto request) {
        if (request == null) {
            return null;
        }
        return CategoryEntity.builder()
                .name(request.getName())
                .build();
    }

    public CategoryResponseDto toResponse(CategoryEntity category) {
        if (category == null) {
            return null;
        }
        return new CategoryResponseDto(category.getId(), category.getName());
    }

    public void updateEntityFromRequest(CategoryEntity category, CategoryRequestDto request) {
        category.setName(request.getName());
    }
}