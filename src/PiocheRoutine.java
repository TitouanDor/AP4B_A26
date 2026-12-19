import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * Représente la pioche des cartes routine ({@link CarteRoutine}).
 * Les cartes ne sont pas mélangées : chaque tirage se fait au hasard.
 */
public class PiocheRoutine {

	/** Cartes restantes dans la pioche. */
	private ArrayList<CarteRoutine> cartes;
	/** Lecteur utilisé pour charger le fichier des cartes préconstruites. */
	private Scanner reader;
	/** generateur pour tirer une carte au hasard */
	private Random rdm;

	/**
	 * Crée la pioche des cartes routine.
	 *
	 * @param preconstruit true pour charger les cartes préconstruites,
	 *                     false pour les générer (pas encore implémenté)
	 * @param nombreCarte le nombre de cartes à générer (pas encore utilisé)
	 * @param graphe le graphe qui contient les lieux des cartes
	 */
	public PiocheRoutine(boolean preconstruit, int nombreCarte, Graphe graphe){
		this.cartes = new ArrayList<>();
		this.rdm = new Random();
		if(preconstruit){
			this.chargerPrecon(graphe);
		} else{
			this.creerPioche(graphe);
		}
	}

	/**
	 * Charge les cartes depuis ../preconstruit/routine.dat.
	 * Format d'une ligne : lieu1;lieu2;point
	 * Les lignes vides, les commentaires (#) et les cartes invalides (lieu inconnu,
	 * lieux identiques, aucun chemin entre les lieux, mauvais format) sont ignorés.
	 *
	 * @param graphe le graphe utilisé pour retrouver les lieux et vérifier les chemins
	 */
	private void chargerPrecon(Graphe graphe){
		String fichier = "../preconstruit/routine.dat";
		try {
			this.reader = new Scanner(new FileInputStream(fichier));
		} catch (FileNotFoundException e){
			System.err.println("N'a pas pu trouver le fichier : " + fichier);
			return;
		}

		while(this.reader.hasNextLine()){
			String ligne = this.reader.nextLine().trim(); 
			if (ligne.startsWith("#") || ligne.isEmpty()) {
                continue; 
            }

			String[] data = ligne.split(";");

			if (data.length != 3){
				continue;
			}

			CarteRoutine carte;

			try{
				String nomLieu = data[0];
				Lieu lieu1 = graphe.obtLieu(nomLieu);
				nomLieu = data[1];
				Lieu lieu2 = graphe.obtLieu(nomLieu);
				if(lieu1 == null || lieu2 == null){
					continue;
				}

				if(!graphe.cheminEntre(lieu1, lieu2, null)){
					System.err.println("pas de chemin entre " + lieu1.obtNom() + " et " + lieu2.obtNom());
					continue;
				}

				int point = Integer.parseInt(data[2]);

				try{
					carte = new CarteRoutine(lieu1, lieu2, point);
				} catch (Exception e){
					continue;
				}

				this.cartes.add(carte);
				
			} catch (NumberFormatException e){
				System.err.println("Erreur de formatage sur la ligne : " + ligne);
			}
		}
		this.reader.close();
	}

	/**
	 * Génère les cartes de la pioche (pas encore implémenté).
	 *
	 * @param graphe le graphe à partir duquel générer les cartes
	 */
	private void creerPioche(Graphe graphe){}

	/**
	 * Tire une carte au hasard et la retire de la pioche.
	 *
	 * @return la carte tirée, ou null si la pioche est vide
	 */
	private CarteRoutine prendreCarte(){
		int taille = this.cartes.size();
		if(taille == 0){
			return null;
		}

		int indice = rdm.nextInt(taille);
		CarteRoutine carte =  this.cartes.get(indice);
		this.cartes.remove(carte);
		return carte;
	}

	/**
	 * Tire plusieurs cartes au hasard et les retire de la pioche.
	 *
	 * @param nombre le nombre de cartes à tirer
	 * @return les cartes tirées, moins nombreuses que demandé si la pioche se vide
	 */
	public ArrayList<CarteRoutine> prendreNCartes(int nombre){
		ArrayList<CarteRoutine> resultat = new ArrayList<>();
		CarteRoutine carte;
		for(int i = 0; i < nombre; ++i){
			carte = this.prendreCarte();
			if(carte == null){
				return resultat;
			}
			resultat.add(carte);
		}
		return resultat;
	}

	/**
	 * Remet une carte dans la pioche.
	 *
	 * @param carte la carte à remettre
	 */
	public void mettreCarte(CarteRoutine carte) {
		this.cartes.add(carte);
	}

	/**
	 * Affiche toutes les cartes restantes dans la console.
	 */
	public void afficher(){
		for (CarteRoutine c : this.cartes) {
			c.afficher();
		}
	}
}
