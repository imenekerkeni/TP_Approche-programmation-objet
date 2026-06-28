package fr.diginamic.maison;

public abstract class Piece {

    private double superficie;
    private int etage;

    public Piece(double superficie, int etage) {
        if (superficie <= 0 || etage < 0) {
            throw new IllegalArgumentException("Superficie ou étage invalide");
        }
        this.superficie = superficie;
        this.etage = etage;
    }

    public double getSuperficie() {
        return superficie;
    }

    public int getEtage() {
        return etage;
    }
}
