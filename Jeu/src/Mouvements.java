import java.util.Scanner;

/**
 * Gère les déplacements des pièces.
 * Contient coupsPossibles, qui s'appuie sur une fonction par pièce
 * (coupsTour, coupsFou...), et deplacer, qui joue le coup sur le plateau.
 */
public class Mouvements {
	static Scanner sc = new Scanner(System.in);







	public static void deplacement(char[][] echiquier, int l1, int l2, int c1, int c2 ){
		echiquier[l2][c2] = echiquier[l1][c1];
		echiquier[l1][c1] = Plateau.VIDE;
	}
	
}