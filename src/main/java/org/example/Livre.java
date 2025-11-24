package org.example;


public class Livre {

    private String code;
    private String titre;
    private String auteur;
    private int nbTotal;
    private int nbDispo;

    public Livre(String code, String titre, String auteur, int nbTotal, int nbDispo) {
        this.code = code;
        this.titre = titre;
        this.auteur = auteur;
        this.nbTotal = nbTotal;
        this.nbDispo = nbDispo;
    }

    public String getCode() { return code; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getNbTotal() { return nbTotal; }
    public int getNbDispo() { return nbDispo; }

    // Setters
    public void setCode(String code) { this.code = code; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setAuteur(String auteur) { this.auteur = auteur; }
    public void setNbTotal(int nbTotal) { this.nbTotal = nbTotal; }
    public void setNbDispo(int nbDispo) { this.nbDispo = nbDispo; }

    public boolean emprunter() {
        if (nbDispo > 0) {
            nbDispo--;
            return true;
        }
        return false;
    }

    public boolean rendre() {
        if (nbDispo < nbTotal) {
            nbDispo++;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return code + " - " + titre;
    }
}

