package com.mayis.DevJointProject.dto;
import com.mayis.DevJointProject.model.enums.BookStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookResponseDto {
    private Long id;
    private String title;
    private String isbn;
    private LocalDate publishedDate;
    private Integer pageCount;
    private BookStatus status;
    private AuthorSummaryResponseDto author;
    private PublisherSummaryResponseDto publisher;
    private Set<CategoryResponseDto> categories;
}
