package com.gia.service;

import com.gia.dao.DaoUtilisateur;
import com.gia.modele.*;

public class ServiceAuthentification {
    private final DaoUtilisateur utilisateurDao = new DaoUtilisateur();

    public Utilisateur connexion(String email, String motDePasse) {
        if (estVide(email) || estVide(motDePasse))
            throw new ExceptionValidation("Veuillez saisir votre email et votre mot de passe.");
        Utilisateur u = utilisateurDao.trouverParEmail(email.trim());
        if (u == null || !u.getMotDePasse().equals(motDePasse))
            throw new ExceptionValidation("Email ou mot de passe incorrect.");
        return u;
    }

    public Utilisateur inscrire(String nom, String prenom, String email,
                                String mdp, String confirmation, Role role, Specialite specialite) {
        if (estVide(nom) || estVide(prenom) || estVide(email) || estVide(mdp))
            throw new ExceptionValidation("Tous les champs sont obligatoires.");
        if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))
            throw new ExceptionValidation("L'adresse email n'est pas valide.");
        if (!mdp.equals(confirmation))
            throw new ExceptionValidation("Les deux mots de passe ne correspondent pas.");
        if (role == null)
            throw new ExceptionValidation("Veuillez choisir un rôle.");
        if (role == Role.SUPERVISEUR)
            throw new ExceptionValidation("La création d'un compte Superviseur n'est pas autorisée.");
        if (role == Role.EQUIPE && specialite == null)
            throw new ExceptionValidation("Une Équipe doit choisir une spécialité.");
        if (utilisateurDao.existeParEmail(email.trim()))
            throw new ExceptionValidation("Un compte existe déjà avec cet email.");

        Specialite spec = (role == Role.EQUIPE) ? specialite : null;
        return utilisateurDao.enregistrer(new Utilisateur(nom.trim(), prenom.trim(), email.trim(), mdp, role, spec));
    }

    private boolean estVide(String s) { return s == null || s.trim().isEmpty(); }
}
