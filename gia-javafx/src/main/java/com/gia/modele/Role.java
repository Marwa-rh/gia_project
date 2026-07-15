package com.gia.modele;

public enum Role {
    PERSONNEL("Personnel"), EQUIPE("Équipe"), SUPERVISEUR("Superviseur");
    private final String libelle;
    Role(String libelle) { this.libelle = libelle; }
    @Override public String toString() { return libelle; }
}
