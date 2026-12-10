/**
 * Gère le plateau de jeu : initialisation et affichage, avec les marques *
 * sur les cases où la pièce choisie peut aller.
 * Contient aussi les petites fonctions utiles aux autres classes
 * (estBlanc, estVide, dansLePlateau...).
 */
public class Plateau {
	char[][] echequier = new char[8][8];
	static char VIDE = '.';
	static String PIECES = "TCFDRFCT";


		public void remplirEchiquier () {
			// 1. tout vider
			for (int ligne = 0; ligne < 8; ligne++) {
				for (int col = 0; col < 8; col++) {
					echequier[ligne][col] = VIDE;
				}
			}
			// 2. Mise en place des pièces
			for (int c = 0; c < 8; c++) {
				char pieces = PIECES.charAt(c);

				echequier[0][c] = Character.toLowerCase(pieces) ;
				echequier[1][c] = 'p';
				echequier[6][c] = 'P';
				echequier[7][c] = pieces;
			}
		}

		public void afficherEchiquier () {  //Antoine : je compte faire un affichage plus joli avec les lettres et chiffres sur les bords et des séparateurs.
			System.out.println("  a b c d e f g h");
			for (int ligne = 0; ligne < 8; ligne++) {
				System.out.print((8 - ligne) + " ");
				for (int col = 0; col < 8; col++) {
					System.out.print(echequier[ligne][col] + " ");
				}
				System.out.println((8 - ligne));
			}
			System.out.println("  a b c d e f g h");
		}
	}









