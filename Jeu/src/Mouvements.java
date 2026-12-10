import java.util.Scanner;

/**
 * Gère les déplacements des pièces.
 * Contient coupsPossibles, qui s'appuie sur une fonction par pièce
 * (coupsTour, coupsFou...), et deplacer, qui joue le coup sur le plateau.
 */
public class Mouvements {
	public String choisirPiece(Plateau plateau, String tourDe){
		boolean pieceChoisie = false;
		String position = "";
		Scanner sc = new Scanner(System.in);
		System.out.println("Choisissez une pièce à déplacer (ex : e2) : ");

		while (!pieceChoisie) {
			position = sc.nextLine();
			sc.close();
			int ligne = 8 - Character.getNumericValue(position.charAt(1));
			int col = position.charAt(0) - 'a';

			// Vérification des coordonnées saisies
			if(!Plateau.dansLePlateau(ligne, col)){
				System.out.println("La case choisi ne se trouve pas sur le plateau.");
				break;
			}
				char piece = plateau.echiquier[ligne][col];

			if (Plateau.estVide(piece)) {
				System.out.println("Aucune pièce à cette position.");
				break;
			} else if (tourDe.equals("blanc") && Plateau.estBlanc(piece)) {
				System.out.println("Ce n'est pas votre pièce.");
				break;
			} else if (tourDe.equals("noir") && Plateau.estNoir(piece)) {
				System.out.println("Ce n'est pas votre pièce.");
				break;
			} else {
				pieceChoisie = true;
				System.out.println("Vous avez choisi la pièce : " + piece + " en " + position);
			
			}
		}
		return position;
	}
}
