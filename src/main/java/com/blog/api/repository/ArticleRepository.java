package com.blog.api.repository;

import com.blog.api.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

    List<Article> findByCategorie(String categorie);

    @Query("SELECT a FROM Article a WHERE " +
           "LOWER(a.titre) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(a.contenu) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(a.auteur) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(a.tags) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Article> search(@Param("query") String query);
}
