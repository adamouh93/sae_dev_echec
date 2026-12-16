/**
 * Gère le plateau de jeu : initialisation et affichage, avec les marques *
 * sur les cases où la pièce choisie peut aller.
 * Contient aussi les petites fonctions utiles aux autres classes
 * (estBlanc, estVide, dansLePlateau...).
 */
public class Plateau {
	static final char VIDE = '.';
	static final String PIECES = "TCFDRFCT";


	/** Crée un échiquier 8x8 avec les pièces en position de départ. */
	public static char[][] creerEchiquier() {
		char[][] echiquier = new char[8][8];
		remplirEchiquier(echiquier);
		return echiquier;
	}

	/** Remet toutes les pièces de l'échiquier en position de départ. */
	public static void remplirEchiquier(char[][] echiquier) {
		// 1. tout vider
		for (int ligne = 0; ligne < 8; ligne++) {
			for (int col = 0; col < 8; col++) {
				echiquier[ligne][col] = VIDE;
			}
		}
		// 2. Mise en place des pièces
		for (int c = 0; c < 8; c++) {
			char pieces = PIECES.charAt(c);

			echiquier[0][c] = Character.toLowerCase(pieces);
			echiquier[1][c] = 'p';
			echiquier[6][c] = 'P';
			echiquier[7][c] = pieces;
		}
	}

	// Couleurs ANSI
	static final String RESET        = "\u001B[0m";
	static final String CASE_BLANCHE = "\033[48;5;180m"; // beige
	static final String CASE_NOIRE   = "\033[48;5;130m";
	static final String PIECE_BLANCHE = "\u001B[1;97m"; // blanc vif gras
	static final String PIECE_NOIRE   = "\u001B[1;30m"; // noir gras
	static final String SEPARATEUR    = "\u001B[90m";
	static final String ACTIF         = "\u001B[1;93m";

	public static void afficherEchiquier(char[][] echiquier, String tourDe) {
		final char VERT = '│', CROIX = '┼', INTER = '├', INTERD = '┤';

		System.out.println("\n      a     b     c     d     e     f     g     h");
		System.out.println("   ┌─────┬─────┬─────┬─────┬─────┬─────┬─────┬─────┐");

		for (int ligne = 0; ligne < 8; ligne++) {
			int numero = 8 - ligne;
			System.out.print(" " + numero + " ");
			for (int col = 0; col < 8; col++) {
				String fond = (ligne + col) % 2 == 0 ? CASE_BLANCHE : CASE_NOIRE;
				char p = echiquier[ligne][col];
				String couleur = Character.isUpperCase(p) ? PIECE_BLANCHE : PIECE_NOIRE;
				String symbole = (p == VIDE) ? " " : String.valueOf(p);
				System.out.print(SEPARATEUR + VERT + RESET + fond + couleur + "  " + symbole + "  " + RESET);
			}
			System.out.print(SEPARATEUR + VERT + RESET);
			afficherEtiquetteCote(ligne, tourDe);

			if (ligne < 7) {
				System.out.println("   " + INTER + "─────" + CROIX + "─────" + CROIX + "─────" + CROIX + "─────"
						+ CROIX + "─────" + CROIX + "─────" + CROIX + "─────" + CROIX + "─────" + INTERD);
			}
		}
		System.out.println("   └─────┴─────┴─────┴─────┴─────┴─────┴─────┴─────┘");
	}

	/** Affiche à droite du plateau (rangées 8 et 1) quel joueur est en haut / en bas,
	 *  avec un marqueur sur celui qui a le tour. Termine la ligne. */
	private static void afficherEtiquetteCote(int ligne, String tourDe) {
		String etiquette = null;
		if (ligne == 0) etiquette = "Joueur Noir (en haut)";
		if (ligne == 7) etiquette = "Joueur Blanc (en bas)";
		if (etiquette == null) {
			System.out.println();
			return;
		}
		boolean aLeTour = (tourDe.equals("noir") && ligne == 0) || (tourDe.equals("blanc") && ligne == 7);
		if (aLeTour) {
			System.out.println("   " + ACTIF + "◀ " + etiquette + " — à toi de jouer !" + RESET);
		} else {
			System.out.println("   " + SEPARATEUR + etiquette + RESET);
		}
	}


	/** Fonctions utiles pour les verifs, j'ai remplacé ces fonctions par les verifs dans "choisirPiece" **/
	public static boolean estVide(char c)  { return c == VIDE; }
	public static boolean estBlanc(char c) { return Character.isUpperCase(c); }
	public static boolean estNoir(char c)  { return Character.isLowerCase(c); }
	public static boolean dansLePlateau(int ligne, int col) {
		return ligne >= 0 && ligne < 8 && col >= 0 && col < 8;
	}
	public static boolean estAuJoueur(char piece, String tourDe) {
		if (estVide(piece)) return false;
		return tourDe.equals("blanc") ? estBlanc(piece) : estNoir(piece);
	}
	public static boolean estAdverse(char piece, char cible) {
		return !estVide(cible) && estBlanc(piece) != estBlanc(cible);
	}
}








