package com.superowl.rftg.luigi.models;

public class DVD {
    private int id;
    private String titre;
    private String description;
    private int annee;
    private String genre;
    private String realisateur;
    private int duree;
    private boolean disponible;

    // Constructeur vide
    public DVD() {
    }

    // Constructeur simple
    public DVD(int id, String titre, int annee, String genre) {
        this.id = id;
        this.titre = titre;
        this.annee = annee;
        this.genre = genre;
        this.disponible = true;
    }

    // Constructeur complet
    public DVD(int id, String titre, String description, int annee,
               String genre, String realisateur, int duree, boolean disponible) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.annee = annee;
        this.genre = genre;
        this.realisateur = realisateur;
        this.duree = duree;
        this.disponible = disponible;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getRealisateur() {
        return realisateur;
    }

    public void setRealisateur(String realisateur) {
        this.realisateur = realisateur;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Méthodes utilitaires
    public String getInfoComplete() {
        return titre + " (" + annee + ") - " + genre;
    }

    @Override
    public String toString() {
        return titre + " (" + annee + ")";
    }
}