package com.rewire.backend.repository;

import com.rewire.backend.model.LibraryArticle;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryArticleRepository extends JpaRepository<LibraryArticle, Long> {

    List<LibraryArticle> findAllByOrderByPublishedAtDesc();
}
