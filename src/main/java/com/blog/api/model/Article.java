package com.blog.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "articles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Le titre est obligatoire")
    private String titre;

    @NotEmpty(message = "Le contenu est obligatoire")
    @Column(columnDefinition = "TEXT")
    private String contenu;

    @NotEmpty(message = "L'auteur est obligatoire")
    private String auteur;

    private String categorie;

    private String tags;

    private LocalDate date;

    @PrePersist
    public void prePersist() {
        if (this.date == null) {
            this.date = LocalDate.now();
        }
    }
}
