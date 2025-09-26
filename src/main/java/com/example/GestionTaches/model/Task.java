package com.example.GestionTaches.model;

import jakarta.persistence.*;

@Entity
public class Task {
//NoArgsConstructor sert à créer un constructeur sans arguments
    //builder sert à créer un constructeur avec des arguments
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    public Task() {
    }

    public Task(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

//comment on reconnait une constructeur?
//Un constructeur est une méthode spéciale utilisée pour initialiser les objets d'une classe. Il a le même nom que la classe et n'a pas de type de retour, pas même void. Un constructeur peut prendre des paramètres pour initialiser les attributs de l'objet lors de sa création.
