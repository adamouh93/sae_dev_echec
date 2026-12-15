import java.util.Scanner;

/**
 * Gère les déplacements des pièces.
 * Contient coupsPossibles, qui s'appuie sur une fonction par pièce
 * (coupsTour, coupsFou...), et deplacer, qui joue le coup sur le plateau.
 */
public class Mouvements {
	static Scanner sc = new Scanner(System.in);

	public String choisirPiece(Plateau plateau, String tourDe){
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
			int ligne = 8 - Character.getNumericValue(position.charAt(1));
			int col = position.charAt(0) - 'a';

			// Vérification des coordonnées saisies
			if(!Plateau.dansLePlateau(ligne, col)){
				System.out.println("La case choisi ne se trouve pas sur le plateau.");
				continue;
			}
				char piece = plateau.echiquier[ligne][col];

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


	public String choisirCase (Plateau plateau, String position, String tourDe){
		if (position.length() != 2) {
			return "";
		}
		int ligne = 8 - Character.getNumericValue(position.charAt(1));
		int col = position.charAt(0) - 'a';
		char piece = plateau.echiquier[ligne][col];
		String coupsPossibles = "";
		String coupsChoisis = "";


		if (tourDe.equals("noir")) {
			switch (piece) {
				case 'P':
				case 'p':
					if (Plateau.dansLePlateau(ligne+1, col )&& Plateau.estVide(plateau.echiquier[ligne + 1][col])) {
						coupsPossibles += (char) ('a' + col) + Integer.toString(8 - (ligne + 1)) + " ";
					}
					System.out.println("Coups possibles pour le pion : " + coupsPossibles);
				
			}
		} else if (tourDe.equals("blanc")) {
			switch (piece) {
				case 'p':
				case 'P':
					if (ligne - 1 >= 0 && Plateau.estVide(plateau.echiquier[ligne - 1][col])) {
						coupsPossibles += (char) ('a' + col) + Integer.toString(8 - (ligne - 1)) + " ";
					}
					System.out.println("Coups possibles pour le pion : " + coupsPossibles);
				
			}
		}

		return coupsChoisis;
	}

	public static void deplacement(Plateau plateau, int l1, int l2, int c1, int c2 ){
		plateau.echiquier[l2][c2] = plateau.echiquier[l1][c1];
		plateau.echiquier[l1][c1] = Plateau.VIDE;
	}
	
}