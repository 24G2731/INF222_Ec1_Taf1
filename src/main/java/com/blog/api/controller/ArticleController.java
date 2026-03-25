package com.blog.api.controller;

import com.blog.api.model.Article;
import com.blog.api.service.ArticleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@CrossOrigin(origins = "*")
public class ArticleController {

    @Autowired
    private ArticleService service;

    // CREATE - Créer un article
    @PostMapping
    public ResponseEntity<Article> create(@Valid @RequestBody Article article) {
        return new ResponseEntity<>(service.save(article), HttpStatus.CREATED);
    }

    // READ - Lister tous les articles
    @GetMapping
    public ResponseEntity<List<Article>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // READ - Obtenir un article par ID
    @GetMapping("/{id}")
    public ResponseEntity<Article> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // UPDATE - Modifier un article
    @PutMapping("/{id}")
    public ResponseEntity<Article> update(@PathVariable Long id, @Valid @RequestBody Article article) {
        return ResponseEntity.ok(service.update(id, article));
    }

    // DELETE - Supprimer un article
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // SEARCH - Rechercher par catégorie
    @GetMapping("/categorie/{categorie}")
    public ResponseEntity<List<Article>> getByCategorie(@PathVariable String categorie) {
        return ResponseEntity.ok(service.findByCategorie(categorie));
    }

    // SEARCH - Recherche globale
    @GetMapping("/search")
    public ResponseEntity<List<Article>> search(@RequestParam String query) {
        return ResponseEntity.ok(service.search(query));
    }
}
