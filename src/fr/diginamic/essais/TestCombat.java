package fr.diginamic.essais;

import fr.diginamic.entites.Personnage;

public class TestCombat {
    public static void main(String[] args) {

        Personnage p1 = new Personnage("Imene", 50, 12);
        Personnage p2 = new Personnage("Dragon", 60, 10);

        System.out.println("Début du combat !");
        System.out.println(p1);
        System.out.println(p2);

        while (p1.estVivant() && p2.estVivant()) {
            p1.frapper(p2);

            if (!p2.estVivant()) {
                System.out.println(p2.getNom() + " est vaincu !");
                break;
            }

            p2.frapper(p1);

            if (!p1.estVivant()) {
                System.out.println(p1.getNom() + " est vaincu !");
                break;
            }
        }

        System.out.println("Combat terminé !");
    }
}
