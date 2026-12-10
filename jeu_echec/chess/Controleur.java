package chess;

import ihmgui.*;
import chess.metier.*;

public class Controleur extends Controle
{
	private   Plateau     metier;       // Classe Métier
	private   FrameGrille frame;        // Classe Vue

	public Controleur()
	{
		this.metier = new Plateau();
		this.frame  = new FrameGrille ( this );

		this.frame.setSize     ( 750, 400            );
		this.frame.setLocation ( 200,  10            );
		this.frame.setTitle    ( "Solitaire Chess"   );
		this.frame.setVisible  ( true                );
	}



	/*------------------------------------------------------*/
	/* Méthodes obligatoires pour l'IHM graphique           */
	/*------------------------------------------------------*/

	/* Méthode pour la gestion des boutons */
	public String getBouton(int numBtn)
	{
		String lib;

		switch ( numBtn )
		{
			case 0 : lib = "Recommencer";      break;
			case 1 : lib = "Niveau Suivant";   break;
			case 2 : lib = "Niveau Précédent"; break;
			default: lib = null;
		}

		return lib;
	}

	public String getLabel (int numLbl)
	{
		String lib;

		switch ( numLbl )
		{
			case 0 : lib = "nb Coup :";    break;
			case 1 : lib = "Niveau :";     break;
			default: lib = null;
		}

		return lib;
	}

	public int    getMargeHaute(){return 30; }
	public int    getLargeurImg(){return 52; }

	/* Méthode déclenchée par les touches de l'IHM          */
	/* A ne gérer qu'en fin de projet                       */
	public void jouer (String touche)
	{
		if ( touche.equals ( "CR-Z" ) ) this.metier.annuler();
		this.frame.majIHM();
	}

	/* Méthode déclenchée lors d'un Drag and Drop de la souris */
	public void glisser (int ligne1, int colonne1, int ligne2, int colonne2)
	{
		this.metier.deplacer (  ligne1+1,  colonne1+1,  ligne2+1,  colonne2+1 );
		this.frame.majIHM();

	}

	/* Méthode déclenchée lorsque l'on appuie sur l'un des Boutons de L'IHM */
	public void bouton  (int action            )
	{
		if ( action == 0 ) { this.metier.recommencer();      this.frame.majIHM(); }
		if ( action == 1 ) { this.metier.changerNiveau(+1);  this.frame.majIHM(); }
		if ( action == 2 ) { this.metier.changerNiveau(-1);  this.frame.majIHM(); }
	}


	/* Méthode utilisée par l'IHM (paintComponnent)         */
	public String getFondGrille()
	{
		if ( this.metier.getCategorie().equals ( "Débutant"      ) ) return "./images/plateauvert.gif";
		if ( this.metier.getCategorie().equals ( "Intermédiaire" ) ) return "./images/plateaubleu.gif";
		if ( this.metier.getCategorie().equals ( "Avancé"        ) ) return "./images/plateauviolet.gif";

		return "./images/plateaurouge.gif";
	}

	/* Méthode déclenchée pour afficher la Pièce */
	public String getImage ( int ligne, int colonne, int couche)
	{
		String symbole;
		String rep = "./images/";
		String sImage="";

		symbole = this.metier.getSymbole (ligne+1, colonne+1);

		if      ( symbole.equals ("T") ) sImage = rep + "tour.gif";
		else if ( symbole.equals ("C") ) sImage = rep + "cavalier.gif";
		else if ( symbole.equals ("P") ) sImage = rep + "pion.gif";
		else if ( symbole.equals ("F") ) sImage = rep + "fou.gif";
		else if ( symbole.equals ("Q") ) sImage = rep + "reine.gif";
		else if ( symbole.equals ("K") ) sImage = rep + "roi.gif";
		else                             sImage = rep + "vide52.gif";

		return sImage;
	}


	public int    getNbLignes   () { return this.metier.getNbLigne();      }
	public int    getNbColonnes () { return this.metier.getNbColonne();    }

	public String getTextLabel  (int numLbl)
	{
		if ( numLbl == 0 ) { return this.metier.getNbPas () + ""; }
		if ( numLbl == 1 ) { return this.metier.getNiveau() + " " + this.metier.getCategorie(); }

		return "";
	}

	public int    getLargeurLabel(){ return 200; }


	/*------------------------------------------------------*/
	/* Main                                                 */
	/*------------------------------------------------------*/

	public static void main(String[] arg)
	{
		Controleur ctrl = new Controleur();
	}
}