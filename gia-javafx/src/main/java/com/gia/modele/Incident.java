package com.gia.modele;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    @Enumerated(EnumType.STRING)
    private Specialite categorie;
    @Enumerated(EnumType.STRING)
    private Gravite gravite;
    private String localisation;
    @Column(length = 1000)
    private String description;
    @Enumerated(EnumType.STRING)
    private Statut statut;
    private LocalDateTime dateDeclaration;
    @Column(length = 1000)
    private String solution;

    @ManyToOne
    private EquipeTechnique equipe;
    @ManyToOne
    private Utilisateur declarant;

    public Incident() {
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public Specialite getCategorie() {
        return categorie;
    }

    public void setCategorie(Specialite categorie) {
        this.categorie = categorie;
    }

    public Gravite getGravite() {
        return gravite;
    }

    public void setGravite(Gravite gravite) {
        this.gravite = gravite;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public LocalDateTime getDateDeclaration() {
        return dateDeclaration;
    }

    public void setDateDeclaration(LocalDateTime d) {
        this.dateDeclaration = d;
    }

    public String getSolution() {
        return solution;
    }

    public void setSolution(String solution) {
        this.solution = solution;
    }

    public EquipeTechnique getEquipe() {
        return equipe;
    }

    public void setEquipe(EquipeTechnique equipe) {
        this.equipe = equipe;
    }

    public Utilisateur getDeclarant() {
        return declarant;
    }

    public void setDeclarant(Utilisateur declarant) {
        this.declarant = declarant;
    }
}
