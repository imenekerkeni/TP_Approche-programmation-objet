package fr.diginamic.maison;

import java.util.Arrays;

public class Maison {

    private Piece[] pieces = new Piece[0];

    /** Ajoute une pièce à la maison */
    public void ajouterPiece(Piece piece) {
        if (piece == null) {
            System.out.println("Erreur : pièce null");
            return;
        }

        if (piece.getSuperficie() <= 0 || piece.getEtage() < 0) {
            System.out.println("Erreur : données incohérentes");
            return;
        }

        pieces = Arrays.copyOf(pieces, pieces.length + 1);
        pieces[pieces.length - 1] = piece;
    }

    /** Superficie totale */
    public double getSuperficieTotale() {
        double total = 0;
        for (Piece p : pieces) {
            total += p.getSuperficie();
        }
        return total;
    }

    /** Superficie par étage */
    public double getSuperficieParEtage(int etage) {
        double total = 0;
        for (Piece p : pieces) {
            if (p.getEtage() == etage) {
                total += p.getSuperficie();
            }
        }
        return total;
    }

    /** Superficie par type de pièce */
    public double getSuperficieParTypePiece(Class<?> type) {
        double total = 0;
        for (Piece p : pieces) {
            if (type.isInstance(p)) {
                total += p.getSuperficie();
            }
        }
        return total;
    }

    /** Nombre de pièces par type */
    public int getNbPiecesParTypePiece(Class<?> type) {
        int count = 0;
        for (Piece p : pieces) {
            if (type.isInstance(p)) {
                count++;
            }
        }
        return count;
    }
}
