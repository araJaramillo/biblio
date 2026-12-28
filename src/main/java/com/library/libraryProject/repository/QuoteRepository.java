package com.library.libraryProject.repository;

import com.library.libraryProject.model.Quote;
import com.library.libraryProject.model.QuoteSource;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuoteRepository extends JpaRepository<Quote, Long> {
    List<Quote> findByBookIdAndVisibleTrueOrderByCreatedAtDesc(Long bookId);
    List<Quote> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<Quote> findBySourceAndVisibleTrue(QuoteSource source);
    Page<Quote> findByVisibleTrueOrderByCreatedAtDesc(Pageable pageable);
}