import java.util.Scanner;

/**
 * Gère tout ce que le joueur tape au clavier : lecture d'une case (lireCase),
 * lecture des commandes (aide, abandon) et gestion des saisies invalides.
 */
public class Saisie {
    static Scanner sc = new Scanner(System.in);

    public static String choisirPiece(char[][] echiquier, String tourDe){
        boolean pieceChoisie = false;
        String position = "";



        while (!pieceChoisie) {
            System.out.println("Choisissez une pièce à déplacer (ex : e2) : ");
            if (!sc.hasNextLine()) {
                System.out.println("Plus aucune entrée disponible.");
                return "";
            }
            position = sc.nextLine().trim();
            if (position.length() != 2) {
                System.out.println("Saisie invalide, entrez une case comme e2.");
                continue;
            }


            int ligne = traduction(position)[0];
            int col = traduction(position)[1];

            // Vérification des coordonnées saisies
            if(!Plateau.dansLePlateau(ligne, col)){
                System.out.println("La case choisi ne se trouve pas sur le plateau.");
                continue;
            }
            char piece = echiquier[ligne][col];

            if (Plateau.estVide(piece)) {
                System.out.println("Aucune pièce à cette position.");
                continue;
            } else if (!Plateau.estAuJoueur(piece, tourDe)) {
                System.out.println("Ce n'est pas votre pièce.");
                continue;
            }  else {
                pieceChoisie = true;
                System.out.println("Vous avez choisi la pièce : " + piece + " en " + position);

            }
        }
        return position;
    }

    public static int[] traduction(String caseSaisie) {
        int ligne = 8 - Character.getNumericValue(caseSaisie.charAt(1));
        int col = caseSaisie.charAt(0) - 'a';

        return new int[]{ligne, col};
    }

}
