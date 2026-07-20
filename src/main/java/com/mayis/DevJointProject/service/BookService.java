package com.mayis.DevJointProject.service;

import com.mayis.DevJointProject.converter.BookConverter;
import com.mayis.DevJointProject.dto.BookRequestDto;
import com.mayis.DevJointProject.dto.BookResponseDto;
import com.mayis.DevJointProject.exception.ResourceNotFoundException;
import com.mayis.DevJointProject.model.entity.AuthorEntity;
import com.mayis.DevJointProject.model.entity.BookEntity;
import com.mayis.DevJointProject.model.entity.CategoryEntity;
import com.mayis.DevJointProject.model.entity.PublisherEntity;
import com.mayis.DevJointProject.repository.AuthorRepository;
import com.mayis.DevJointProject.repository.BookRepository;
import com.mayis.DevJointProject.repository.CategoryRepository;
import com.mayis.DevJointProject.repository.PublisherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final PublisherRepository publisherRepository;
    private final CategoryRepository categoryRepository;
    private final BookConverter bookConverter;

    public BookService(BookRepository bookRepository,
                           AuthorRepository authorRepository,
                           PublisherRepository publisherRepository,
                           CategoryRepository categoryRepository,
                           BookConverter bookConverter) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.publisherRepository = publisherRepository;
        this.categoryRepository = categoryRepository;
        this.bookConverter = bookConverter;
    }

    public BookResponseDto create(BookRequestDto request) {
        AuthorEntity author = resolveAuthor(request.getAuthorId());
        PublisherEntity publisher = resolvePublisher(request.getPublisherId());

        BookEntity book = bookConverter.toEntity(request, author, publisher);
        BookEntity saved = bookRepository.save(book);

        applyCategories(saved, request.getCategoryIds());
        BookEntity withCategories = bookRepository.save(saved);

        return bookConverter.toResponse(withCategories);
    }

    @Transactional(readOnly = true)
    public BookResponseDto findById(Long id) {
        return bookConverter.toResponse(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<BookResponseDto> findAll() {
        return bookRepository.findAll().stream()
                .map(bookConverter::toResponse)
                .toList();
    }

    public BookResponseDto update(Long id, BookRequestDto request) {
        BookEntity book = findOrThrow(id);
        AuthorEntity author = resolveAuthor(request.getAuthorId());
        PublisherEntity publisher = resolvePublisher(request.getPublisherId());

        bookConverter.updateEntityFromRequest(book, request, author, publisher);
        applyCategories(book, request.getCategoryIds());

        return bookConverter.toResponse(bookRepository.save(book));
    }

    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book : " + id);
        }
        bookRepository.deleteById(id);
    }

    private BookEntity findOrThrow(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book : " + id));
    }

    private AuthorEntity resolveAuthor(Long authorId) {
        return authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author : " + authorId));
    }

    private PublisherEntity resolvePublisher(Long publisherId) {
        if (publisherId == null) {
            return null;
        }
        return publisherRepository.findById(publisherId)
                .orElseThrow(() -> new ResourceNotFoundException("Publisher : " + publisherId));
    }

    private void applyCategories(BookEntity book, Set<Long> categoryIds) {
        List.copyOf(book.getCategories()).forEach(bookCategory ->
                book.removeCategory(bookCategory.getCategory()));

        if (categoryIds == null || categoryIds.isEmpty()) {
            return;
        }

        for (Long categoryId : categoryIds) {
            CategoryEntity category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new ResourceNotFoundException("Category : " + categoryId));
            book.addCategory(category);
        }
    }
}