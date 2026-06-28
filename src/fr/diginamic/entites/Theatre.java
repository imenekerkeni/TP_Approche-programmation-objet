package fr.diginamic.entites;

public class Theatre {

    private String nom;
    private int capaciteMax;
    private int totalClients;
    private double recette;

    public Theatre(String nom, int capaciteMax) {
        this.nom = nom;
        this.capaciteMax = capaciteMax;
        this.totalClients = 0;
        this.recette = 0;
    }

    public void inscrire(int nbClients, double prixPlace) {
        if (totalClients + nbClients > capaciteMax) {
            System.out.println("Erreur : capacité maximale atteinte !");
        } else {
            totalClients += nbClients;
            recette += nbClients * prixPlace;
        }
    }

    public int getTotalClients() {
        return totalClients;
    }

    public double getRecette() {
        return recette;
    }
}
