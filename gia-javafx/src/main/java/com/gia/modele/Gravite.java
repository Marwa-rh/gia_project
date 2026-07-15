package com.gia.modele;

public enum Gravite {
    FAIBLE("Faible"), MOYENNE("Moyenne"), CRITIQUE("Critique");
    private final String libelle;
    Gravite(String libelle) { this.libelle = libelle; }
    @Override public String toString() { return libelle; }
}
