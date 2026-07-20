package com.mayis.DevJointProject.service;

import com.mayis.DevJointProject.converter.CategoryConverter;
import com.mayis.DevJointProject.dto.CategoryRequestDto;
import com.mayis.DevJointProject.dto.CategoryResponseDto;
import com.mayis.DevJointProject.exception.ResourceNotFoundException;
import com.mayis.DevJointProject.model.entity.CategoryEntity;
import com.mayis.DevJointProject.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryConverter categoryConverter;

    public CategoryService(CategoryRepository categoryRepository, CategoryConverter categoryConverter) {
        this.categoryRepository = categoryRepository;
        this.categoryConverter = categoryConverter;
    }

    public CategoryResponseDto create(CategoryRequestDto request) {
        CategoryEntity category = categoryConverter.toEntity(request);
        return categoryConverter.toResponse(categoryRepository.save(category));
    }

    @Transactional(readOnly = true)
    public CategoryResponseDto findById(Long id) {
        return categoryConverter.toResponse(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<CategoryResponseDto> findAll() {
        return categoryRepository.findAll().stream()
                .map(categoryConverter::toResponse)
                .toList();
    }

    public CategoryResponseDto update(Long id, CategoryRequestDto request) {
        CategoryEntity category = findOrThrow(id);
        categoryConverter.updateEntityFromRequest(category, request);
        return categoryConverter.toResponse(categoryRepository.save(category));
    }

    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category : " + id);
        }
        categoryRepository.deleteById(id);
    }

    private CategoryEntity findOrThrow(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category : " + id));
    }
}