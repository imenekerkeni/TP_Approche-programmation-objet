package fr.diginamic.entites;

public class Salarie {

    private String nom;
    private double salaireMensuel;

    public Salarie(String nom, double salaireMensuel) {
        this.nom = nom;
        this.salaireMensuel = salaireMensuel;
    }

    public String getNom() {
        return nom;
    }

    public double getSalaireMensuel() {
        return salaireMensuel;
    }

    public double getSalaireAnnuel() {
        return salaireMensuel * 12;
    }

    @Override
    public String toString() {
        return "Salarie : " + nom + " | Salaire mensuel : " + salaireMensuel + "€";
    }
}
