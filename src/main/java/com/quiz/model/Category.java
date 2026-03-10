package com.quiz.model;

import java.util.ArrayList;
import java.util.List;

public class Category {
    private Long id;
    private String nom;
    private String description;
    private String icone;

    public Category() {}

    public Category(Long id, String nom, String description, String icone) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.icone = icone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIcone() { return icone; }
    public void setIcone(String icone) { this.icone = icone; }
}
