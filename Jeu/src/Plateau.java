/**
 * Gère le plateau de jeu : initialisation et affichage, avec les marques *
 * sur les cases où la pièce choisie peut aller.
 * Contient aussi les petites fonctions utiles aux autres classes
 * (estBlanc, estVide, dansLePlateau...).
 */
public class Plateau {
	char[][] echiquier = new char[8][8];
	static char VIDE = '.';
	static String PIECES = "TCFDRFCT";


	public void remplirEchiquier() {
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

	public void afficherEchiquier() {  //Antoine : je compte faire un affichage plus joli avec les lettres et chiffres sur les bords et des séparateurs.
		System.out.println("   a   b   c   d   e   f   g   h");
		for (int ligne = 0; ligne < 8; ligne++) {
			int numero = 8 - ligne;
			System.out.print(numero + "  ");
			for (int col = 0; col < 8; col++) {
				System.out.print(echiquier[ligne][col] + "   ");
			}
			System.out.println();
		}
		//System.out.println("   a   b   c   d   e   f   g   h");
	}


	/** Fonctions utiles pour les verifs, j'ai remplacé ces fonctions par les verifs dans "choisirPiece" **/
	public static boolean estVide(char c)  { return c == VIDE; }
	public static boolean estBlanc(char c) { return Character.isUpperCase(c); }
	public static boolean estNoir(char c)  { return Character.isLowerCase(c); }
	public static boolean dansLePlateau(int ligne, int col) {
		return ligne >= 0 && ligne < 8 && col >= 0 && col < 8;
	}
}








