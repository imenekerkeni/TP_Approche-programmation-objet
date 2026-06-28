package fr.diginamic.entites;

public class Personnage {

    private String nom;
    private int pointsDeVie;
    private int force;

    public Personnage(String nom, int pointsDeVie, int force) {
        this.nom = nom;
        this.pointsDeVie = pointsDeVie;
        this.force = force;
    }

    public String getNom() {
        return nom;
    }

    public int getPointsDeVie() {
        return pointsDeVie;
    }

    public boolean estVivant() {
        return pointsDeVie > 0;
    }

    /** Le personnage frappe un autre */
    public void frapper(Personnage cible) {
        System.out.println(nom + " attaque " + cible.nom + " !");
        cible.pointsDeVie -= force;

        if (cible.pointsDeVie < 0) {
            cible.pointsDeVie = 0;
        }

        System.out.println(cible.nom + " perd " + force + " points de vie. PV restants : " + cible.pointsDeVie);
    }

    @Override
    public String toString() {
        return nom + " | PV : " + pointsDeVie + " | Force : " + force;
    }
}
