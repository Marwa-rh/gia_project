package com.gia.modele;

import jakarta.persistence.*;

@Entity
public class EquipeTechnique {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    @Enumerated(EnumType.STRING)
    private Specialite specialite;

    public EquipeTechnique() {}
    public EquipeTechnique(String nom, Specialite specialite) { this.nom = nom; this.specialite = specialite; }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public Specialite getSpecialite() { return specialite; }
    public void setSpecialite(Specialite specialite) { this.specialite = specialite; }

    @Override public String toString() { return nom + " — " + specialite; }
}
