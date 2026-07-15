package com.gia.modele;

// les 5 etats d'un incident, du signalement jusqu'a la cloture
public enum Statut {
    SIGNALE("Signalé", 1, "Déclaré — en attente d'affectation"),
    AFFECTE("Affecté", 2, "Affecté à une équipe"),
    EN_COURS("En cours", 3, "Intervention en cours"),
    RESOLU("Résolu (à confirmer)", 4, "Résolu — en attente de confirmation"),
    CLOTURE("Clôturé", 5, "Clôturé");

    private final String libelle;
    private final int etape;
    private final String avancement;
    Statut(String libelle, int etape, String avancement) {
        this.libelle = libelle; this.etape = etape; this.avancement = avancement;
    }
    public String libelle() { return libelle; }
    public int etape() { return etape; }
    public String avancement() { return "Étape " + etape + "/5 — " + avancement; }
    @Override public String toString() { return libelle; }
}
