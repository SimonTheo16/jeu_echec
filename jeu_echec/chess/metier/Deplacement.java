package chess.metier;

/** Cette classe sert que pour la gestion du Ctrl+Z : Annuler.
  * Tous les coups sont enregistrés dans  l'attribut : private LinkedList<Deplacement> action de la classe Plateau
  */
public class Deplacement
{
	int lig1;
	int col1;
	int lig2;
	int col2;

	public Deplacement (int lig1, int col1, int lig2, int col2 )
	{
		this.lig1 = lig1;
		this.col1 = col1;
		this.lig2 = lig2;
		this.col2 = col2;
	}

	public String toString () { return lig1 + " " + col1; }
}
