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
		char piece = ' ';

		plateau.remplirEchiquier();
		plateau.afficherEchiquier();
		piece = mouvements.choisirPiece(plateau, tourDe);
		

	}
}
