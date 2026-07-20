package com.mayis.DevJointProject.converter;

import com.mayis.DevJointProject.dto.BookRequestDto;
import com.mayis.DevJointProject.dto.BookResponseDto;
import com.mayis.DevJointProject.model.entity.AuthorEntity;
import com.mayis.DevJointProject.model.entity.BookEntity;
import com.mayis.DevJointProject.model.entity.PublisherEntity;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class BookConverter {

    private final AuthorConverter authorConverter;
    private final PublisherConverter publisherConverter;
    private final CategoryConverter categoryConverter;

    public BookConverter(AuthorConverter authorConverter,
                         PublisherConverter publisherConverter,
                         CategoryConverter categoryConverter) {
        this.authorConverter = authorConverter;
        this.publisherConverter = publisherConverter;
        this.categoryConverter = categoryConverter;
    }

    public BookEntity toEntity(BookRequestDto request, AuthorEntity author, PublisherEntity publisher) {
        if (request == null) {
            return null;
        }
        return BookEntity.builder()
                .title(request.getTitle())
                .isbn(request.getIsbn())
                .publishedDate(request.getPublishedDate())
                .pageCount(request.getPageCount())
                .status(request.getStatus())
                .author(author)
                .publisher(publisher)
                .build();
    }

    public void updateEntityFromRequest(BookEntity book, BookRequestDto request,
                                        AuthorEntity author, PublisherEntity publisher) {
        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setPublishedDate(request.getPublishedDate());
        book.setPageCount(request.getPageCount());
        book.setStatus(request.getStatus());
        book.setAuthor(author);
        book.setPublisher(publisher);
    }

    public BookResponseDto toResponse(BookEntity book) {
        if (book == null) {
            return null;
        }
        BookResponseDto response = new BookResponseDto();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setIsbn(book.getIsbn());
        response.setPublishedDate(book.getPublishedDate());
        response.setPageCount(book.getPageCount());
        response.setStatus(book.getStatus());
        response.setAuthor(authorConverter.toSummaryResponse(book.getAuthor()));
        response.setPublisher(publisherConverter.toSummaryResponse(book.getPublisher()));
        response.setCategories(
                book.getCategories() == null ? Set.of() :
                        book.getCategories().stream()
                                .map(bookCategory -> categoryConverter.toResponse(bookCategory.getCategory()))
                                .collect(Collectors.toSet())
        );
        return response;
    }
}