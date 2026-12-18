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
			// 1. Affichage du plateau
			Plateau.afficherEchiquier(echiquier, tourDe);
			// 2. Choisir la pièce
			int[] depart = Saisie.choisirPiece(echiquier, tourDe);
			// 3. Choisir la case d'arrivée (à faire : vérifier qu'elle est dans les coups possibles)
			int[] arrivee = Saisie.choisirArrivee(echiquier, depart);
			// 4. Jouer le coup
			Mouvements.deplacement(echiquier, depart[0], arrivee[0], depart[1], arrivee[1]);




			// Changement de joueur
			if (tourDe.equals("blanc")) {
				tourDe = "noir";
				Regles.nbTour ++ ;
			} else {
				tourDe = "blanc";
				Regles.nbTour ++ ;
			}
		}
	}
}