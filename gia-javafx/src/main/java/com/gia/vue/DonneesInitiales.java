package com.gia.vue;

import com.gia.dao.DaoEquipe;
import com.gia.dao.DaoUtilisateur;
import com.gia.modele.*;

// cree les equipes et les comptes par defaut au demarrage (s'ils n'existent pas deja)
public class DonneesInitiales {
    public static void initialiser() {
        DaoEquipe equipeDao = new DaoEquipe();
        DaoUtilisateur utilisateurDao = new DaoUtilisateur();

        creerEquipe(equipeDao, "Équipe Piste", Specialite.PISTE);
        creerEquipe(equipeDao, "Équipe Bagages", Specialite.BAGAGES);
        creerEquipe(equipeDao, "Équipe Sûreté", Specialite.SURETE);

        creerCompte(utilisateurDao, "Central", "Superviseur", "super@gia.ma", "1234", Role.SUPERVISEUR, null);
        creerCompte(utilisateurDao, "Alaoui", "Sara", "perso@gia.ma", "1234", Role.PERSONNEL, null);
        creerCompte(utilisateurDao, "Bennani", "Karim", "equipe@gia.ma", "1234", Role.EQUIPE, Specialite.PISTE);
    }

    private static void creerEquipe(DaoEquipe dao, String nom, Specialite s) {
        if (dao.listerParSpecialite(s) == null) dao.enregistrer(new EquipeTechnique(nom, s));
    }
    private static void creerCompte(DaoUtilisateur dao, String nom, String prenom, String email,
                                 String mdp, Role role, Specialite spec) {
        if (!dao.existeParEmail(email)) dao.enregistrer(new Utilisateur(nom, prenom, email, mdp, role, spec));
    }
}
