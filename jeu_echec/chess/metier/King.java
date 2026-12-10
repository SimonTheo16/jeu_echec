package chess.metier;

import java.util.ArrayList;

public class King extends Piece
{
	public final String SYMBOLE = "K";

	public King(int lig, int col)
	{
		super(lig, col);
	}
	
	public boolean deplacementValide (int ligDest, int colDest, ArrayList<Piece> alPiece)
	{
		/* A compléter */
		if(!super.deplacementValide(ligDest, colDest, alPiece))return false;
		
		return !(Math.abs(ligDest - this.getLigne())   > 1 ||
		         Math.abs(colDest - this.getColonne()) > 1);
	}
	
	public String  getSymbole ()
	{
		return this.SYMBOLE;
	}
}
