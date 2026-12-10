import java.util.Scanner;

/**
 * Gère les déplacements des pièces.
 * Contient coupsPossibles, qui s'appuie sur une fonction par pièce
 * (coupsTour, coupsFou...), et deplacer, qui joue le coup sur le plateau.
 */
public class Mouvements {
	public char choisirPiece(Plateau plateau, String tourDe){
		boolean pieceChoisie = false;
		String position = "";
		Scanner sc = new Scanner(System.in);
		System.out.println("Choisissez une pièce à déplacer (ex : e2) : ");
		while (!pieceChoisie) {
			position = sc.nextLine();
			sc.close();
			int ligne = 8 - Character.getNumericValue(position.charAt(1));
			int col = position.charAt(0) - 'a';
			char piece = plateau.echequier[ligne][col];
			if (piece == Plateau.VIDE) {
				System.out.println("Aucune pièce à cette position.");
				break;
			} else if (tourDe.equals("blanc") && Character.isLowerCase(piece)) {
				System.out.println("Ce n'est pas votre pièce.");
				break;
			} else if (tourDe.equals("noir") && Character.isUpperCase(piece)) {
				System.out.println("Ce n'est pas votre pièce.");
				break;
			} else {
				pieceChoisie = true;
				System.out.println("Vous avez choisi la pièce : " + piece);
			
			}
		}
		return plateau.echequier[8 - Character.getNumericValue(position.charAt(1))][position.charAt(0) - 'a'];
	}
}
