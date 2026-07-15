package com.gia.service;

import com.gia.dao.DaoEquipe;
import com.gia.dao.DaoIncident;
import com.gia.modele.*;
import java.time.LocalDateTime;
import java.util.List;

public class ServiceIncident {
    private final DaoIncident incidentDao = new DaoIncident();
    private final DaoEquipe equipeDao = new DaoEquipe();
    private final ServiceNotification notifications = new ServiceNotification();

    public List<Incident> tous() {
        return incidentDao.listerTous();
    }

    public List<Incident> mesDeclarations(Long userId) {
        return incidentDao.listerParDeclarant(userId);
    }

    public List<Incident> pourSpecialite(Specialite s) {
        return incidentDao.listerParSpecialite(s);
    }

    public List<Incident> rechercher(String terme) {
        return (terme == null || terme.isBlank()) ? incidentDao.listerTous() : incidentDao.chercher(terme.trim());
    }

    public Incident declarer(String titre, Specialite categorie, Gravite gravite,
            String localisation, String description, Utilisateur declarant) {
        if (estVide(titre))
            throw new ExceptionValidation("Le titre de l'incident est obligatoire.");
        if (categorie == null)
            throw new ExceptionValidation("Veuillez choisir une catégorie.");
        if (gravite == null)
            throw new ExceptionValidation("Veuillez choisir une gravité.");
        if (estVide(localisation))
            throw new ExceptionValidation("La localisation est obligatoire.");
        if (estVide(description))
            throw new ExceptionValidation("La description est obligatoire.");

        Incident i = new Incident();
        i.setTitre(titre.trim());
        i.setCategorie(categorie);
        i.setGravite(gravite);
        i.setLocalisation(localisation.trim());
        i.setDescription(description.trim());
        i.setStatut(Statut.SIGNALE);
        i.setDateDeclaration(LocalDateTime.now());
        i.setDeclarant(declarant);
        incidentDao.enregistrer(i);
        notifications.notifierRole(Role.SUPERVISEUR,
                "Nouvel incident #" + i.getId() + " « " + i.getTitre() + " » à affecter.");
        return i;
    }

    public void affecter(Long incidentId, Long equipeId) {
        Incident i = exiger(incidentId);

        if (i.getStatut() != Statut.SIGNALE)
            throw new ExceptionValidation("Seul un incident au statut « Signalé » peut être affecté.");

        EquipeTechnique eq = equipeDao.trouverParId(equipeId);

        if (eq == null)
            throw new ExceptionValidation("Affectation impossible : Équipe technique introuvable en base.");

    
        if (i.getCategorie() != eq.getSpecialite()) {
            throw new ExceptionValidation("Affectation refusée : L'équipe « " + eq.getNom() 
                + " » gère la spécialité « " + eq.getSpecialite() 
                + " » et ne peut pas traiter un incident de type « " + i.getCategorie() + " ».");
        }

        i.setEquipe(eq);
        i.setStatut(Statut.AFFECTE);
        incidentDao.modifier(i);
        
        notifications.notifierSpecialite(eq.getSpecialite(),
                "Incident #" + i.getId() + " « " + i.getTitre() + " » affecté à votre équipe.");
    }

    public void demarrer(Long incidentId) {
        Incident i = exiger(incidentId);
        if (i.getStatut() != Statut.AFFECTE)
            throw new ExceptionValidation("L'intervention ne peut démarrer que sur un incident « Affecté ».");
        i.setStatut(Statut.EN_COURS);
        incidentDao.modifier(i);
        if (i.getDeclarant() != null)
            notifications.notifierUtilisateur(i.getDeclarant().getId(),
                    "Votre incident #" + i.getId() + " est maintenant en cours de traitement.");
    }

    public void proposerResolution(Long incidentId, String solution) {
        Incident i = exiger(incidentId);
        if (i.getStatut() != Statut.EN_COURS)
            throw new ExceptionValidation("La résolution ne peut être proposée que sur un incident « En cours ».");
        if (estVide(solution))
            throw new ExceptionValidation("Veuillez décrire la solution appliquée.");
        i.setSolution(solution.trim());
        i.setStatut(Statut.RESOLU);
        incidentDao.modifier(i);
        notifications.notifierRole(Role.SUPERVISEUR,
                "Résolution de l'incident #" + i.getId() + " à confirmer.");
    }

    public void confirmerCloture(Long incidentId) {
        Incident i = exiger(incidentId);
        if (i.getStatut() != Statut.RESOLU)
            throw new ExceptionValidation("Seul un incident « Résolu (à confirmer) » peut être clôturé.");
        i.setStatut(Statut.CLOTURE);
        incidentDao.modifier(i);
        if (i.getDeclarant() != null)
            notifications.notifierUtilisateur(i.getDeclarant().getId(),
                    "Votre incident #" + i.getId() + " a été clôturé.");
        if (i.getEquipe() != null)
            notifications.notifierSpecialite(i.getEquipe().getSpecialite(),
                    "Incident #" + i.getId() + " confirmé et clôturé par le superviseur.");
    }

    private Incident exiger(Long id) {
        if (id == null)
            throw new ExceptionValidation("Aucun incident sélectionné.");
        Incident i = incidentDao.trouverParId(id);
        if (i == null)
            throw new ExceptionValidation("Incident introuvable.");
        return i;
    }

    private boolean estVide(String s) {
        return s == null || s.trim().isEmpty();
    }
}
