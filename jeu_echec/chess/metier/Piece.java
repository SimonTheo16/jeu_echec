package chess.metier;

import java.util.ArrayList;

public class Piece
{
	// Dimension du plateau Virtuelle sur lequel évolue les Pieces
	public static final int NB_LIG = 4;
	public static final int NB_COL = 4;

	private int lig;			// On aurait pu les mettre en protected pour que les expression soit plus simple dans laes classes filles
	private int col;			// Mais vaut vaut s'assurer que c'est la classe Piece qui aura l'entière responsabilité de modifier ces valaurs.


	/** Place la Piece en Lig Col */
	public Piece (int lig, int col)
	{
		this.lig = lig;
		this.col = col;
	}

	/** Tente d'effectuer le Déplacement de la Piece courante.
	  * @param ligDest ligne d'arrivée
	  * @param colDest colonne d'arrivée
	  */
	public boolean deplacer ( int ligDest, int colDest, ArrayList<Piece> alPiece )
	{
		/* A compléter */
		int indiceAEnlever = -1;
		
		if(this.deplacementValide(ligDest, colDest, alPiece))
		{
			for(int cpt = 0; cpt<alPiece.size(); cpt++)
			{
				if(alPiece.get(cpt).lig == ligDest && alPiece.get(cpt).col == colDest)
				{
					indiceAEnlever = cpt;
				}
			}
			alPiece.remove(indiceAEnlever);
			this.lig = ligDest;
			this.col = colDest;
			return true;
		}

		return false;
	}

	/** Retourne la ligne de la Piece Courante */
	public int getLigne   (){ return this.lig;                                    }

	/** Retourne la colonne de la Piece Courante */
	public int getColonne (){ return this.col;                                    }

	/** Affiche le symbole (T C F Q K P) et les coordonnées de la Pièce courante */
	public String toString(){ return this.getSymbole() + " (" + this.lig + ":" + this.col + ")"; }

	/** Indique si le déplacement est valide. Cad respecte la règle de déplacement avec prise. */
	public boolean deplacementValide ( int ligDest, int colDest, ArrayList<Piece> alPiece)
	{
		boolean bTrouve = false;
	
		if(this.lig == ligDest && this.col == colDest){return false;}
		if(ligDest < 1 || ligDest > Piece.NB_LIG ||
		   colDest < 1 || colDest > Piece.NB_COL)
		{
			return false;
		}
		for(Piece p : alPiece)
		{
			if(p.lig == ligDest && p.col == colDest && !(p instanceof King))
			{
				bTrouve = true;
			}
		}
		if(!bTrouve)return false;
		else return true;
	}
	/** Retourne le symbole de la Piece */
	public  String  getSymbole ()
	{
		return "";
	}
}
