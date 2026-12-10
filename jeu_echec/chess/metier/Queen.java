package chess.metier;

import java.util.ArrayList;

public class Queen extends Piece
{
	public final String SYMBOLE = "Q";

	public Queen(int lig, int col)
	{
		super(lig, col);
	}
	
	public boolean deplacementValide ( int ligDest, int colDest, ArrayList<Piece> alPiece )
	{
		/* A compléter */
		if(!super.deplacementValide(ligDest, colDest, alPiece))return false;
		return (colDest == this.getColonne() || ligDest == this.getLigne()) ||
				(Math.abs(colDest - this.getColonne()) - Math.abs(ligDest - this.getLigne()) == 0);
	}
	
	public String  getSymbole ()
	{
		return this.SYMBOLE;
	}
}
