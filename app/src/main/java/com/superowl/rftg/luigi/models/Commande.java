package com.superowl.rftg.luigi.models;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Commande {
    private int id;
    private int idClient;
    private int idDVD;
    private Date dateLocation;
    private Date dateRetourPrevue;
    private Date dateRetourEffective;
    private String statut; // "EN_COURS", "TERMINEE", "EN_RETARD"

    // Pour l'affichage
    private String nomClient;
    private String titreDVD;

    // Constructeur vide
    public Commande() {
        this.dateLocation = new Date();
    }

    // Constructeur simple
    public Commande(int id, int idClient, int idDVD, Date dateLocation, String statut) {
        this.id = id;
        this.idClient = idClient;
        this.idDVD = idDVD;
        this.dateLocation = dateLocation;
        this.statut = statut;
    }

    // Constructeur complet
    public Commande(int id, int idClient, int idDVD, Date dateLocation,
                    Date dateRetourPrevue, Date dateRetourEffective, String statut) {
        this.id = id;
        this.idClient = idClient;
        this.idDVD = idDVD;
        this.dateLocation = dateLocation;
        this.dateRetourPrevue = dateRetourPrevue;
        this.dateRetourEffective = dateRetourEffective;
        this.statut = statut;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdClient() {
        return idClient;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }

    public int getIdDVD() {
        return idDVD;
    }

    public void setIdDVD(int idDVD) {
        this.idDVD = idDVD;
    }

    public Date getDateLocation() {
        return dateLocation;
    }

    public void setDateLocation(Date dateLocation) {
        this.dateLocation = dateLocation;
    }

    public Date getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public void setDateRetourPrevue(Date dateRetourPrevue) {
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public Date getDateRetourEffective() {
        return dateRetourEffective;
    }

    public void setDateRetourEffective(Date dateRetourEffective) {
        this.dateRetourEffective = dateRetourEffective;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getTitreDVD() {
        return titreDVD;
    }

    public void setTitreDVD(String titreDVD) {
        this.titreDVD = titreDVD;
    }

    // Méthodes utilitaires
    public String getDateLocationFormatee() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE);
        return sdf.format(dateLocation);
    }

    public String getStatutAffichage() {
        switch (statut) {
            case "EN_COURS":
                return "En cours";
            case "TERMINEE":
                return "Terminée";
            case "EN_RETARD":
                return "En retard";
            default:
                return statut;
        }
    }

    @Override
    public String toString() {
        return "Commande #" + id + " - " + getStatutAffichage();
    }
}