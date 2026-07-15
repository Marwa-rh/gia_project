package com.gia.modele;

public enum Specialite {
    PISTE("Piste"), BAGAGES("Bagages"), SURETE("Sûreté");

    private final String libelle;

    Specialite(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
