package com.library.libraryProject.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "book_of_the_month",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_book_of_the_month_period",
                columnNames = {"book_month", "book_year"}
        )
)
@Getter
@Setter
@NoArgsConstructor
public class BookOfTheMonth {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(name = "book_month", nullable = false)
    private int month;

    @Column(name = "book_year", nullable = false)
    private int year;
}