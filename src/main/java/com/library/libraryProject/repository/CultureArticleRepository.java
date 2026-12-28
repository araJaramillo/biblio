package com.library.libraryProject.repository;

import com.library.libraryProject.model.Country;
import com.library.libraryProject.model.CultureArticle;
import com.library.libraryProject.model.StoryCategory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CultureArticleRepository extends JpaRepository<CultureArticle, Long> {
    List<CultureArticle> findByCountryOrderByCreatedAtDesc(Country country);
    List<CultureArticle> findByCategoryOrderByCreatedAtDesc(StoryCategory category);
    List<CultureArticle> findByCountryAndCategoryOrderByCreatedAtDesc(Country country, StoryCategory category);
}