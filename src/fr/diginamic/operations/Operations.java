package fr.diginamic.operations;

public class Operations {

    public static double calcul(double a, double b, char operateur) {
        switch (operateur) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                return a / b;
            default:
                System.out.println("Opérateur invalide");
                return 0;
        }
    }
}
