package chess.metier;

import java.util.ArrayList;

public class Chevalier extends Piece
{
	public final String SYMBOLE = "C";

	public Chevalier(int lig, int col)
	{
		super(lig, col);
	}
	
	public boolean deplacementValide (int ligDest, int colDest, ArrayList<Piece> alPiece)
	{
		/* A compléter */
		if(!super.deplacementValide(ligDest, colDest, alPiece))return false;
		
		return Math.abs(colDest - this.getColonne()) == 1 || Math.abs(ligDest - this.getLigne()) == 1;
	}
	
	public String  getSymbole ()
	{
		return this.SYMBOLE;
	}
}
