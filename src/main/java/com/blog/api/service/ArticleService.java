package com.blog.api.service;

import com.blog.api.exception.ResourceNotFoundException;
import com.blog.api.model.Article;
import com.blog.api.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    @Autowired
    private ArticleRepository repository;

    public Article save(Article article) {
        return repository.save(article);
    }

    public List<Article> getAll() {
        return repository.findAll();
    }

    public Article getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article non trouvé avec l'id : " + id));
    }

    public Article update(Long id, Article articleDetails) {
        Article article = getById(id);
        article.setTitre(articleDetails.getTitre());
        article.setContenu(articleDetails.getContenu());
        article.setAuteur(articleDetails.getAuteur());
        article.setCategorie(articleDetails.getCategorie());
        article.setTags(articleDetails.getTags());
        if (articleDetails.getDate() != null) {
            article.setDate(articleDetails.getDate());
        }
        return repository.save(article);
    }

    public void delete(Long id) {
        Article article = getById(id);
        repository.delete(article);
    }

    public List<Article> findByCategorie(String categorie) {
        return repository.findByCategorie(categorie);
    }

    public List<Article> search(String query) {
        return repository.search(query);
    }
}
