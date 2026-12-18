import java.util.ArrayList;

/**
 * Gère les déplacements des pièces.
 * Contient coupsPossibles, qui s'appuie sur une fonction par pièce
 * (coupsTour, coupsFou...), et deplacer, qui joue le coup sur le plateau.
 */
public class Mouvements {



	/** Renvoie la liste des cases où la pièce en "depart" peut aller */
	public static ArrayList<int[]> coupsPossibles(char[][] echiquier, int[] depart) {
		char piece = echiquier[depart[0]][depart[1]];

		switch (piece) {
			case 'p':
			case 'P': return coupsPion(echiquier, depart[0], depart[1]);
			case 'f':
			case 'F': return coupsFou(echiquier, depart[0], depart[1]);
			case 'd':
			case 'D':return coupsReine(echiquier, depart[0], depart[1]);
			case 't':
			case 'T':return coupsTour(echiquier, depart[0], depart[1]);
			case 'c':
			case 'C':return coupsCavalier(echiquier, depart[0], depart[1]);


			default:  return new ArrayList<>();
		}
	}



	public static void deplacement(char[][] echiquier, int l1, int l2, int c1, int c2 ){
		echiquier[l2][c2] = echiquier[l1][c1];
		echiquier[l1][c1] = Plateau.VIDE;
	}



	/** Coups du pion : 1 case en avant, 2 depuis la case de départ, prise en diagonale */
	public static ArrayList<int[]> coupsPion(char[][] echiquier, int ligne, int col) {
		ArrayList<int[]> coups = new ArrayList<>();
		char pion = echiquier[ligne][col];

		// Les blancs montent donc ligne - 1, les noirs descendent donc ligne + 1
		int sens = Plateau.estBlanc(pion) ? -1 : 1;
		int ligneDepart = Plateau.estBlanc(pion) ? 6 : 1;

		// 1 case en avant si elle est vide
		int l1 = ligne + sens;
		if (Plateau.dansLePlateau(l1, col) && Plateau.estVide(echiquier[l1][col])) {
			coups.add(new int[]{l1, col});

			// 2 cases en avant si le pion n'a pas encore bougé et que la voie est libre
			int l2 = ligne + 2 * sens;
			if (ligne == ligneDepart && Plateau.estVide(echiquier[l2][col])) {
				coups.add(new int[]{l2, col});
			}
		}
		// Diagonale gauche
		if (Plateau.dansLePlateau(l1, col - 1) && Plateau.estAdverse(pion, echiquier[l1][col - 1])) {
			coups.add(new int[]{l1, col - 1});
		}
		// Diagonale droite
		if (Plateau.dansLePlateau(l1, col + 1) && Plateau.estAdverse(pion, echiquier[l1][col + 1])) {
			coups.add(new int[]{l1, col + 1});
		}
		return coups;
	}


	/** Mouvement du pion, verifie les 4 diagonale, basse droite et gauche, haute droite et gauche*/
	public static ArrayList<int[]> coupsFou(char[][] echiquier, int ligne, int col) {
		ArrayList<int[]> coupsFou = new ArrayList<>();
		char fou = echiquier[ligne][col];

		//DIAGONAL GAUCHE HAUT
		for(int i = 1; i < 8; i++) {
			int l = ligne - i;
			int c = col - i;
			if(Plateau.dansLePlateau(l, c)) {
				if(Plateau.estVide(echiquier[l][c])) {
					coupsFou.add(new int[]{l, c});
				} else if(Plateau.estAdverse(fou, echiquier[l][c])) {
					coupsFou.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		//DIAGONAL DROITE HAUT
		for(int i = 1; i < 8; i++) {
			int l = ligne - i;
			int c = col + i;
			if(Plateau.dansLePlateau(l, c)) {
				if(Plateau.estVide(echiquier[l][c])) {
					coupsFou.add(new int[]{l, c});
				} else if(Plateau.estAdverse(fou, echiquier[l][c])) {
					coupsFou.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		//DIAGONAL GAUCHE BAS
		for(int i = 1; i < 8; i++) {
			int l = ligne + i;
			int c = col - i;
			if(Plateau.dansLePlateau(l, c)) {
				if(Plateau.estVide(echiquier[l][c])) {
					coupsFou.add(new int[]{l, c});
				} else if(Plateau.estAdverse(fou, echiquier[l][c])) {
					coupsFou.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		//DIAGONAL DROITE BAS
		for(int i = 1; i < 8; i++) {
			int l = ligne + i;
			int c = col + i;
			if(Plateau.dansLePlateau(l, c)) {
				if(Plateau.estVide(echiquier[l][c])) {
					coupsFou.add(new int[]{l, c});
				} else if(Plateau.estAdverse(fou, echiquier[l][c])) {
					coupsFou.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		return coupsFou;
	}


	/**  Calcul les coups possibles de la reine et les envoies a coupsPossibles*/
	public static ArrayList<int[]> coupsReine(char[][] echiquier, int ligne, int col) {
		ArrayList<int[]> coupsReine = new ArrayList<>();
		char reine = echiquier[ligne][col];


		/** DIAGONAL GAUCHE HAUT */
		for(int i = 1; i < 8; i++) {
			int l = ligne - i;
		 	int c = col - i;
			if(Plateau.dansLePlateau(l, c)) {
				if(Plateau.estVide(echiquier[l][c])) {
					coupsReine.add(new int[]{l, c});
				} else if(Plateau.estAdverse(reine, echiquier[l][c])) {
					coupsReine.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		/** DIAGONAL DROITE HAUT */
		for(int i = 1; i < 8; i++) {
			int l = ligne - i;
			int c = col + i;
			if(Plateau.dansLePlateau(l, c)) {
				if(Plateau.estVide(echiquier[l][c])) {
					coupsReine.add(new int[]{l, c});
				} else if(Plateau.estAdverse(reine, echiquier[l][c])) {
					coupsReine.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		/** DIAGONALE DROITE BAS */
		for(int i = 1; i < 8; i++) {
			int l = ligne + i;
			int c = col + i;
			if(Plateau.dansLePlateau(l, c)) {
				if(Plateau.estVide(echiquier[l][c])) {
					coupsReine.add(new int[]{l, c});
				} else if(Plateau.estAdverse(reine, echiquier[l][c])) {
					coupsReine.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}



		/** DIAGONAL GAUCHE BAS  */
		for(int i = 1; i < 8; i++) {
			int l = ligne + i;
			int c = col - i;
			if(Plateau.dansLePlateau(l, c)) {
				if(Plateau.estVide(echiquier[l][c])) {
					coupsReine.add(new int[]{l, c});
				} else if(Plateau.estAdverse(reine, echiquier[l][c])) {
					coupsReine.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}


		/**	VERS LE BAS */
		for(int i = 1 ; i < 8 ; i++) {
			int l = ligne + i;

			if (Plateau.dansLePlateau(l, col)) {
				if (Plateau.estVide(echiquier[l][col])) {
					coupsReine.add(new int[]{l, col});
				} else if (Plateau.estAdverse(echiquier[ligne][col], echiquier[l][col])) {
					coupsReine.add(new int[]{l, col});
					break;
				} else {
					break;
				}
			}
		}

		/** VERS LE HAUT */
		for(int i = 1 ; i < 8 ; i++) {
			int l = ligne - i;

			if (Plateau.dansLePlateau(l, col)) {
				if (Plateau.estVide(echiquier[l][col])) {
					coupsReine.add(new int[]{l, col});
				} else if (Plateau.estAdverse(echiquier[ligne][col], echiquier[l][col])) {
					coupsReine.add(new int[]{l, col});
					break;
				} else {
					break;
				}
			}
		}


		/**	VERS LA GAUCHE */
		for(int i = 1 ; i < 8 ; i++) {
			int c = col - i;

			if (Plateau.dansLePlateau(ligne, c)) {
				if (Plateau.estVide(echiquier[ligne][c])) {
					coupsReine.add(new int[]{ligne, c});
				} else if (Plateau.estAdverse(echiquier[ligne][c], echiquier[ligne][c])) {
					coupsReine.add(new int[]{ligne, c});
					break;
				} else {
					break;
				}
			}
		}

		/**	VERS LA DROITE */
		for(int i = 1 ; i < 8 ; i++) {
			int c = col + i;

			if (Plateau.dansLePlateau(ligne, c)) {
				if (Plateau.estVide(echiquier[ligne][c])) {
					coupsReine.add(new int[]{ligne, c});
				} else if (Plateau.estAdverse(echiquier[ligne][c], echiquier[ligne][c])) {
					coupsReine.add(new int[]{ligne, c});
					break;
				} else {
					break;
				}
			}
		}
		return coupsReine;
	}
	/** MOUVEMENT DE LA TOUR, HORIZONTALE ET VERTICAL */
	public static ArrayList<int[]> coupsTour(char[][] echiquier, int ligne, int col){
		ArrayList<int[]> coupsTour = new ArrayList<>();
		char tour = echiquier[ligne][col];


		/**	VERS LA GAUCHE */
		for(int i = 1 ; i < 8 ; i++) {
			int c = col - i;

			if (Plateau.dansLePlateau(ligne, c)) {
				if (Plateau.estVide(echiquier[ligne][c])) {
					coupsTour.add(new int[]{ligne, c});
				} else if (Plateau.estAdverse(tour, echiquier[ligne][c])) {
					coupsTour.add(new int[]{ligne, c});
					break;
				} else {
					break;
				}
			}
		}

		/**	VERS LA DROITE */
		for(int i = 1 ; i < 8 ; i++) {
			int c = col + i;

			if (Plateau.dansLePlateau(ligne, c)) {
				if (Plateau.estVide(echiquier[ligne][c])) {
					coupsTour.add(new int[]{ligne, c});
				} else if (Plateau.estAdverse(tour, echiquier[ligne][c])) {
					coupsTour.add(new int[]{ligne, c});
					break;
				} else {
					break;
				}
			}
		}

		/**	VERS LE BAS */
		for(int i = 1 ; i < 8 ; i++) {
			int l = ligne + i;

			if (Plateau.dansLePlateau(l, col)) {
				if (Plateau.estVide(echiquier[l][col])) {
					coupsTour.add(new int[]{l, col});
				} else if (Plateau.estAdverse(tour, echiquier[l][col])) {
					coupsTour.add(new int[]{l, col});
					break;
				} else {
					break;
				}
			}
		}

		/** VERS LE HAUT */
		for(int i = 1 ; i < 8 ; i++) {
			int l = ligne - i;

			if (Plateau.dansLePlateau(l, col)) {
				if (Plateau.estVide(echiquier[l][col])) {
					coupsTour.add(new int[]{l, col});
				} else if (Plateau.estAdverse(tour, echiquier[l][col])) {
					coupsTour.add(new int[]{l, col});
					break;
				} else {
					break;
				}
			}
		}

		return coupsTour;
	}

	/**  MOUVEMENT CAVALIER,  +2 OU -2 SUR COL POUR DROITE ET GAUCHE/ET SUR LIGNE POUR HAUT ET BAS    */
	public static ArrayList<int[]> coupsCavalier(char[][] echiquier, int ligne, int col){
		char cavalier = echiquier[ligne][col];
		ArrayList<int[]> coupsCavalier = new ArrayList<>();

		/** VERIFICATION VERS LE HAUT */
		for(int i = -1 ; i < 0 ; i += 2) {
			int c = col + i;
			int l = ligne + 2;
			if (Plateau.dansLePlateau(l, c)) {
				if (Plateau.estVide(echiquier[l][c])) {
					coupsCavalier.add(new int[]{l, c});
				} else if (Plateau.estAdverse(cavalier, echiquier[l][c])) {
					coupsCavalier.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		/** VERIFICATION VERS LE BAS  */
		for(int i = -1 ; i < 0 ; i += 2) {
			int c = col + i;
			int l = ligne -2;
			if (Plateau.dansLePlateau(l, c)) {
				if (Plateau.estVide(echiquier[l][c])) {
					coupsCavalier.add(new int[]{l, c});
				} else if (Plateau.estAdverse(cavalier, echiquier[l][c])) {
					coupsCavalier.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		/** VERIFICATION VERS LA GAUCHE */
		for(int i = -1 ; i < 0 ; i += 2) {
			int c = col - 2;
			int l = ligne + i;
			if (Plateau.dansLePlateau(l, c)) {
				if (Plateau.estVide(echiquier[l][c])) {
					coupsCavalier.add(new int[]{l, c});
				} else if (Plateau.estAdverse(cavalier, echiquier[l][c])) {
					coupsCavalier.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		/** VERS LA DROITE */
		for(int i = -1 ; i < 0 ; i += 2) {
			int c = col + 2;
			int l = ligne + i;
			if (Plateau.dansLePlateau(l, c)) {
				if (Plateau.estVide(echiquier[l][c])) {
					coupsCavalier.add(new int[]{l, c});
				} else if (Plateau.estAdverse(cavalier, echiquier[l][c])) {
					coupsCavalier.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}

		return coupsCavalier;
	}


	/** PAS FINIIIIIIIIIIIIII */
	public static ArrayList<int[]> coupsRoi (char[][] echiquier, int ligne, int col){
		char roi = echiquier[ligne][col];
		ArrayList<int[]> coupsRoi = new ArrayList<>();

		for(int i = -1 ; i < 1 ; i += 2) {
			int c = col + i;
			int l = ligne + i;
			if (Plateau.dansLePlateau(l, c)) {
				if (Plateau.estVide(echiquier[l][c])) {
					coupsRoi.add(new int[]{l, c});
				} else if (Plateau.estAdverse(roi, echiquier[l][c])) {
					coupsRoi.add(new int[]{l, c});
					break;
				} else {
					break;
				}
			}
		}
		return coupsRoi;
	}





	
}