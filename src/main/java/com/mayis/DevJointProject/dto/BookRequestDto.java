package com.mayis.DevJointProject.dto;

import com.mayis.DevJointProject.model.enums.BookStatus;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestDto {

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    @NotBlank(message = "ISBN is required")
    @Size(min = 10, max = 20, message = "ISBN must be between 10 and 20 characters")
    private String isbn;

    @PastOrPresent(message = "Published date cannot be in the future")
    private LocalDate publishedDate;

    @NotNull(message = "Page count is required")
    @Positive(message = "Page count must be a positive number")
    private Integer pageCount;

    @NotNull(message = "Status is required")
    private BookStatus status;

    @NotNull(message = "Author id is required")
    private Long authorId;

    private Long publisherId;

    private Set<Long> categoryIds;
}