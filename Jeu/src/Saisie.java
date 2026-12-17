import java.util.Scanner;

/**
 * Gère tout ce que le joueur tape au clavier : lecture d'une case (lireCase),
 * lecture des commandes (aide, abandon) et gestion des saisies invalides.
 */
public class Saisie {
    static Scanner sc = new Scanner(System.in);

    public static int[] choisirPiece(char[][] echiquier, String tourDe) {
        while (true) {
            int[] coord = lireSaisie("Choisissez une pièce à déplacer (ex : e2) :");
            char piece = echiquier[coord[0]][coord[1]];
            if (!Plateau.dansLePlateau(coord[0], coord[1]))
                System.out.println("La case choisi ne se trouve pas sur le plateau.");
             else if (Plateau.estVide(piece))
                System.out.println("Aucune pièce à cette position.");
             else if (!Plateau.estAuJoueur(piece, tourDe))
                System.out.println("Ce n'est pas votre pièce.");
             else
                return coord;
        }
    }


    /**  */
    public static int[] choisirArrivee (char[][] echiquier, int [] depart ) {
        while (true) {
            int[] coord = lireSaisie("Choisissez la case d'arrivee de votre piece :");
            for (int[] coup : Mouvements.coupsPossibles(echiquier, depart)) {
                if (coup[0] == coord[0] && coup[1] == coord[1]) return coord;
            }
                System.out.println("Cette pièce ne peut pas aller sur cette case.");
        }
    }


    /** Lis la saisie de l'utilisateur, va servir pour quasiment toutes les fonctions de saisie. */
    public static int[] lireSaisie(String message) {
        while (true) {
            System.out.println(message);
            String saisie = sc.nextLine().trim().toLowerCase();

            if (verifSaisie(saisie)) return traduction(saisie); //retourne un int[] si les coordonnées sont correcte

        }
    }

  /** Traduit la saisie(ex :e2) en coordonnees */
    public static int[] traduction(String caseSaisie) {
        int ligne = 8 - Character.getNumericValue(caseSaisie.charAt(1));
        int col = caseSaisie.charAt(0) - 'a';

        return new int[]{ligne, col};
    }

    public static boolean verifSaisie(String saisie){
        if (saisie.length() != 2
                || saisie.charAt(0) < 'a' || saisie.charAt(0) > 'h'
                || saisie.charAt(1) < '1' || saisie.charAt(1) > '8'
        ) {
            System.out.println("Saisie invalide, entrez une case comme e2.");
            return false;
        }
        return true;
    }



    }







