package com.library.libraryProject.repository;

import com.library.libraryProject.model.QuoteLike;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuoteLikeRepository extends JpaRepository<QuoteLike, Long> {
    boolean existsByUserIdAndQuoteId(Long userId, Long quoteId);
    Optional<QuoteLike> findByUserIdAndQuoteId(Long userId, Long quoteId);
    long countByQuoteId(Long quoteId);
}