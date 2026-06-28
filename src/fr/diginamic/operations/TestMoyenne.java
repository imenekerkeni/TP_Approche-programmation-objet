package fr.diginamic.essais;

import fr.diginamic.operations.CalculMoyenne;

public class TestMoyenne {
    public static void main(String[] args) {

        CalculMoyenne cm = new CalculMoyenne();

        cm.ajout(10);
        cm.ajout(20);
        cm.ajout(30);

        System.out.println("Moyenne 1 : " + cm.calcul());

        CalculMoyenne cm2 = new CalculMoyenne();
        cm2.ajout(5);
        cm2.ajout(15);

        System.out.println("Moyenne 2 : " + cm2.calcul());
    }
}
