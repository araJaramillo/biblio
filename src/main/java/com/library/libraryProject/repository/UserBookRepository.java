package com.library.libraryProject.repository;

import com.library.libraryProject.model.ReadingStatus;
import com.library.libraryProject.model.UserBook;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserBookRepository extends JpaRepository<UserBook, Long> {
    List<UserBook> findByUserIdAndStatus(Long userId, ReadingStatus status);
    List<UserBook> findByUserIdAndFavoriteTrue(Long userId);
    Optional<UserBook> findByUserIdAndBookId(Long userId, Long bookId);
    boolean existsByUserIdAndBookId(Long userId, Long bookId);
    long countByUserIdAndStatus(Long userId, ReadingStatus status);
    List<UserBook> findByUserId(Long userId); //Returns every book in a user library, whatever the status is
}