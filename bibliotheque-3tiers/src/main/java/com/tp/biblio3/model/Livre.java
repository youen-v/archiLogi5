package com.tp.biblio3.model;

public class Livre {
    private final String isbn;
    private final String titre;
    private final String auteur;
    private final int annee;
    private boolean disponible;

    public Livre(String isbn, String titre, String auteur, int annee) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.disponible = true;
    }

    public String getIsbn() { return isbn; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getAnnee() { return annee; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public String afficherInfo() {
        String statut = disponible ? "Disponible" : "Emprunté";
        return titre + " par " + auteur + " (" + annee + ") - " + statut + " [ISBN " + isbn + "]";
    }
}
