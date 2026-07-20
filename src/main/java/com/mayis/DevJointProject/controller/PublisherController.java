package com.mayis.DevJointProject.controller;

import com.mayis.DevJointProject.dto.PublisherRequestDto;
import com.mayis.DevJointProject.dto.PublisherResponseDto;
import com.mayis.DevJointProject.service.PublisherService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/publishers")
public class PublisherController {

    private final PublisherService publisherService;

    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @PostMapping
    public ResponseEntity<PublisherResponseDto> create(@Valid @RequestBody PublisherRequestDto request) {
        PublisherResponseDto response = publisherService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(publisherService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<PublisherResponseDto>> getAll() {
        return ResponseEntity.ok(publisherService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> update(@PathVariable Long id, @Valid @RequestBody PublisherRequestDto request) {
        return ResponseEntity.ok(publisherService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        publisherService.delete(id);
    }
}