package com.gia.modele;

import jakarta.persistence.*;

@Entity
public class Utilisateur {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    @Column(unique = true)
    private String email;
    private String motDePasse;
    @Enumerated(EnumType.STRING) private Role role;
    @Enumerated(EnumType.STRING) private Specialite specialite;

    public Utilisateur() {}
    public Utilisateur(String nom, String prenom, String email, String motDePasse, Role role, Specialite specialite) {
        this.nom = nom; this.prenom = prenom; this.email = email;
        this.motDePasse = motDePasse; this.role = role; this.specialite = specialite;
    }
    public Long getId() { return id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public Specialite getSpecialite() { return specialite; }
    public void setSpecialite(Specialite specialite) { this.specialite = specialite; }
    public String nomComplet() { return prenom + " " + nom; }
}
