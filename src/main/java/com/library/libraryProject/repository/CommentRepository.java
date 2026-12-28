package com.library.libraryProject.repository;

import com.library.libraryProject.model.Comment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByBookIdOrderByCreatedAtAsc(Long bookId);
    List<Comment> findByUserIdOrderByCreatedAtDesc(Long userId);
    long countByBookId(Long bookId);
}