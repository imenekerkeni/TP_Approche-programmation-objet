package fr.diginamic.essais;

import fr.diginamic.entites.Salarie;

public class ManipulationChaine {

    public static void main(String[] args) {

        Salarie salarie = new Salarie("Imene", 1800);

        System.out.println(salarie);
        System.out.println("Salaire annuel : " + salarie.getSalaireAnnuel() + "€");
    }
}
