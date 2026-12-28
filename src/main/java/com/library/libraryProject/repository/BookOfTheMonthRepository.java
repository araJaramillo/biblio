package com.library.libraryProject.repository;

import com.library.libraryProject.model.BookOfTheMonth;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookOfTheMonthRepository extends JpaRepository<BookOfTheMonth, Long> {
    Optional<BookOfTheMonth> findByMonthAndYear(int month, int year);
    Optional<BookOfTheMonth> findFirstByOrderByYearDescMonthDesc();
    boolean existsByMonthAndYear(int month, int year);
}