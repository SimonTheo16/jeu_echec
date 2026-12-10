package chess.metier;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;
import java.io.FileReader;
import java.io.FileInputStream;


/** Classe Metier Principale.
  * Plateau est un plateau virtuel.
  * L'ensemble des Pieces est contenu dans une ArrayList ensPiece, et ce sont les Pieces qui connaissent leur coordonnées
  */

public class Plateau
{
	private int     nbPas;
	private int     niveau;		// de 1 à 60
	private String  categorie;	// Débutant, Intermédiaire, Avancé, Expert

	private ArrayList<Piece>        ensPiece;  		// Esnemble des Pièces du Niveau
	private LinkedList<Deplacement> action;			// Sert pour la gestion du CTRl+Z, à ne gérer qu'en fin de projet.

	public Plateau()
	{
		this.nbPas  = 0;
		this.niveau = 1;

		this.initTab ();

		this.action = new LinkedList<Deplacement>();
	}


	public ArrayList<Piece> getPieces() { return this.ensPiece; }


	public int getNbLigne     () { return Piece.NB_LIG;   }
	public int getNbColonne   () { return Piece.NB_COL;   }
	public int getNbPas       () { return this.nbPas;     }

	public int    getNiveau   () { return this.niveau ;   }
	public String getCategorie() { return this.categorie; }

	/* Méthode à supprimer, présente uniquement pour avoir un premier niveau de Base,
	qui ne respecte pas le nombre de Piece possible du Jeu*/

	private void initTabBase()
	{
		this.ensPiece.add ( new Fou  ( 1, 1 ) );
		this.ensPiece.add ( new King  ( 1, 3 ) );
		this.ensPiece.add ( new Queen  ( 2, 4 ) );
		this.ensPiece.add ( new Tour  ( 3, 4 ) );
		this.ensPiece.add ( new Pion  ( 4, 4 ) );
		this.ensPiece.add ( new Chevalier  ( 1, 2 ) );
		this.ensPiece.add ( new Chevalier  ( 3, 2 ) );
	}


	private void initTab ()
	{
		this.ensPiece = new ArrayList<Piece>();
		this.categorie = "Débutant";

		/* A compléter */
		try
		{
			FileReader fr = new FileReader ( "./niveaux/niveau"+this.niveau+".txt" );
			Scanner sc = new Scanner ( fr );
			int cpt = 0;
			
			while ( sc.hasNextLine() )
			{
				if(cpt == 0)this.categorie = sc.nextLine();
				
				else if(cpt % 2 == 0)
				{
					String ligne = sc.nextLine();
					
					for(int i = 0; i<4; i++)
					{
						if(ligne.charAt(2+4*i)!=' ')
						{
							switch(ligne.charAt(2+4*i))
							{
								case 'K'-> this.ensPiece.add(new King(cpt/4, i+1));
								case 'Q'-> this.ensPiece.add(new Queen(cpt/4, i+1));
								case 'P'-> this.ensPiece.add(new Pion(cpt/4, i+1));
								case 'F'-> this.ensPiece.add(new Fou(cpt/4, i+1));
								case 'T'-> this.ensPiece.add(new Tour(cpt/4, i+1));
								case 'C'-> this.ensPiece.add(new Chevalier(cpt/4, i+1));
							}
						}
					}
				}
				cpt++;
			}
			fr.close();
		}
		catch (Exception e){ e.printStackTrace(); } 
		
	}


	// Version sans la gestion du CTRL+Z
	public boolean deplacer (int lig1, int col1, int lig2, int col2 )
	{
		// On recherche la pièce à déplacer
		for ( Piece p:this.ensPiece)
		{
			//On tente de déplacer la pièce;
			if ( p.getLigne() == lig1 && p.getColonne() == col1 && p.deplacer ( lig2, col2, ensPiece ) )
			{
				this.nbPas++;
				return true;
			}

		}

		return false;
	}



	/** Retourne le symbole de la Piece présente sur la ligne et colonne passées en paramètre. */
	public String getSymbole ( int ligne, int colonne )
	{

		for ( Piece p:this.ensPiece)
			if ( p.getLigne() == ligne && p.getColonne() == colonne ) return p.getSymbole();

		return "";
	}


	/* Pour la gestion du CTRL+Z */
	public void annuler()
	{

	}



	public void changerNiveau(int delta)
	{
		if ( delta == 1 && niveau < 60 )
		{
			this.niveau++;
			this.nbPas = 0;
			this.initTab();
			this.action = new LinkedList<Deplacement>();
		}
		if ( delta == -1 && niveau > 0 )
		{
			this.niveau--;
			this.nbPas = 0;
			this.initTab();
			this.action = new LinkedList<Deplacement>();
		}

	}

	public void recommencer()
	{
		this.initTab();
		this.action = new LinkedList<Deplacement>();
	}

}




