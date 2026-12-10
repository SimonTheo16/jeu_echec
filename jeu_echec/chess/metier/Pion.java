package chess.metier;

import java.util.ArrayList;

public class Pion extends Piece
{
	public final String SYMBOLE = "P";

	public Pion(int lig, int col)
	{
		super(lig, col);
	}
	
	public boolean deplacementValide ( int ligDest, int colDest, ArrayList<Piece> alPiece)
	{
		/* A compléter */
		if(!super.deplacementValide(ligDest, colDest, alPiece))return false;
		if(ligDest > this.getLigne())return false;
		return (ligDest == this.getLigne() -1 && (colDest == this.getColonne() -1 ||
												  colDest == this.getColonne() +1));
	}
	
	public String  getSymbole ()
	{
		return this.SYMBOLE;
	}
}
