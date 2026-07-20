package com.mayis.DevJointProject.model.entity;

import com.mayis.DevJointProject.model.enums.BookStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books", uniqueConstraints = @UniqueConstraint(columnNames = "isbn"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(nullable = false, length = 20)
    private String isbn;

    private LocalDate publishedDate;

    @Column(nullable = false)
    private Integer pageCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BookStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private AuthorEntity author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "publisher_id")
    private PublisherEntity publisher;

    @Builder.Default
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BookCategoryEntity> categories = new ArrayList<>();

    public void addCategory(CategoryEntity category) {
        BookCategoryEntity link = BookCategoryEntity.builder()
                .book(this)
                .category(category)
                .build();
        categories.add(link);
        category.getBooks().add(link);
    }

    public void removeCategory(CategoryEntity category) {
        categories.removeIf(link -> {
            boolean match = link.getCategory().equals(category);
            if (match) {
                category.getBooks().remove(link);
                link.setBook(null);
                link.setCategory(null);
            }
            return match;
        });
    }
}