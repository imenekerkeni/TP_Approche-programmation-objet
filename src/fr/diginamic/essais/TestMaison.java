package fr.diginamic.essais;

import fr.diginamic.maison.*;

public class TestMaison {
    public static void main(String[] args) {

        Maison maison = new Maison();

        maison.ajouterPiece(new Chambre(12, 0));
        maison.ajouterPiece(new Salon(30, 0));
        maison.ajouterPiece(new Cuisine(10, 0));
        maison.ajouterPiece(new Chambre(15, 1));
        maison.ajouterPiece(new SalleDeBain(8, 1));
        maison.ajouterPiece(new WC(3, 1));

        // Test null
        maison.ajouterPiece(null);


        System.out.println("Superficie totale : " + maison.getSuperficieTotale());
        System.out.println("Superficie RDC : " + maison.getSuperficieParEtage(0));
        System.out.println("Superficie 1er étage : " + maison.getSuperficieParEtage(1));

        System.out.println("Superficie des chambres : " +
                maison.getSuperficieParTypePiece(Chambre.class));

        System.out.println("Nombre de chambres : " +
                maison.getNbPiecesParTypePiece(Chambre.class));
    }
}
