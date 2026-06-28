package fr.diginamic.essais;

import fr.diginamic.entites.Theatre;

public class TestTheatre {
    public static void main(String[] args) {

        Theatre theatre = new Theatre("Grand Rex", 100);

        theatre.inscrire(30, 12.5);
        theatre.inscrire(50, 12.5);
        theatre.inscrire(40, 12.5); // doit afficher erreur

        System.out.println("Total clients inscrits : " + theatre.getTotalClients());
        System.out.println("Recette totale : " + theatre.getRecette());
    }
}