/**
 * Classe principale du jeu d'échecs.
 * Contient le main et la boucle de jeu : tour de chaque joueur
 * et détection de la fin de partie.
 */
public class Main {
	public static void main(String[] args) {
		String tourDe = "blanc";
		char[][] echiquier = Plateau.creerEchiquier();
		Mouvements mouvements = new Mouvements();
		String piece = "";

		while (true) {
			System.out.println("Tour du joueur " + tourDe);

			Plateau.afficherEchiquier(echiquier, tourDe);
			piece = Saisie.choisirPiece(echiquier, tourDe);





			// Changement de tour
			if (tourDe.equals("blanc")) {
				tourDe = "noir";
			} else {
				tourDe = "blanc";
			}
		}
	}
}