package com.cal.modele;

public class Etudiant {
    private final int id;
    private final String nom;

    public Etudiant(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }
}
