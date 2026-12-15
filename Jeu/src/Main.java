/**
 * Classe principale du jeu d'échecs.
 * Contient le main et la boucle de jeu : tour de chaque joueur
 * et détection de la fin de partie.
 */
public class Main {
	public static void main(String[] args) {
		String tourDe = "blanc";
		Plateau plateau = new Plateau();
		Mouvements mouvements = new Mouvements();
		String piece = "";

		plateau.remplirEchiquier();
		while (true) {
			System.out.println("Tour du joueur " + tourDe);
			
			plateau.afficherEchiquier(tourDe);
			piece = mouvements.choisirPiece(plateau, tourDe);
			mouvements.choisirCase(plateau, piece, tourDe);





			// Changement de tour
			if (tourDe.equals("blanc")) {
				tourDe = "noir";
			} else {
				tourDe = "blanc";
			}
		}
	}
}