package com.library.libraryProject.repository;

import com.library.libraryProject.model.JournalEntry;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JournalEntryRepository extends JpaRepository<JournalEntry, Long> {
    List<JournalEntry> findByUserIdOrderByEntryDateDescCreatedAtDesc(Long userId);
    List<JournalEntry> findByUserIdAndBookIdOrderByEntryDateDesc(Long userId, Long bookId);
    List<JournalEntry> findByUserIdAndEntryDateBetween(Long userId, LocalDate start, LocalDate end);
}