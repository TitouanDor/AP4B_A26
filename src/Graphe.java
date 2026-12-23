import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * Représente le réseau du plateau sous forme de graphe non orienté :
 * les {@link Lieu} sont les sommets et les {@link Route} sont les arêtes.
 */
public class Graphe {

	/** Lieux du graphe. */
	private ArrayList<Lieu> lieux;
	/** Routes du graphe. */
	private ArrayList<Route> routes;
	/** Lecteur utilisé pour charger les fichiers du plateau préconstruit. */
	private Scanner reader;

	/**
	 * Crée le graphe du plateau.
	 *
	 * @param construirePreconstruit true pour charger le plateau préconstruit,
	 *                              false pour en générer un aléatoirement (pas encore implémenté)
	 */
	public Graphe(boolean construirePreconstruit){
		this.lieux = new ArrayList<>();
		this.routes = new ArrayList<>();
		if(construirePreconstruit){
			chargerPrecon();
		} else {
			creerGraphe();
		}
	}

	/**
	 * Charge le plateau préconstruit.
	 * Les lieux sont chargés en premier, car les routes y font référence.
	 */
	private void chargerPrecon(){
		this.chargerLieu("../preconstruit/lieu.dat");
		this.chargerRoute();
	}

	/**
	 * Charge les lieux depuis un fichier contenant un nom par ligne.
	 * Les lignes vides et celles qui commencent par # sont ignorées.
	 *
	 * @param fichier le chemin du fichier, relatif au dossier d'exécution
	 */
	private void chargerLieu(String fichier){
		try {
			this.reader = new Scanner(new FileInputStream(fichier), "UTF-8");
		} catch (FileNotFoundException e){
			System.err.println("N'a pas pu trouver le fichier : " + fichier);
			return;
		}

		while(this.reader.hasNextLine()){
			String ligne = this.reader.nextLine().trim(); 
			if (ligne.startsWith("#") || ligne.isEmpty()) {
                continue; 
            }

			try{
				String nom = ligne;
				this.lieux.add(new Lieu(nom));
				
			} catch (NumberFormatException e){
				System.err.println("Erreur de formatage sur la ligne : " + ligne);
			}
		}

		this.reader.close();
	}

	/**
	 * Charge les routes depuis ../preconstruit/route.dat.
	 * Format d'une ligne : lieu1;lieu2;longueur;type
	 * Les lignes vides, les commentaires (#) et les routes invalides
	 * (lieu inconnu, extrémités identiques, mauvais format) sont ignorés.
	 */
	private void chargerRoute(){
		String fichier = "../preconstruit/route.dat";
		try {
			this.reader = new Scanner(new FileInputStream(fichier), "UTF-8");
		} catch (FileNotFoundException e){
			System.err.println("N'a pas pu trouver le fichier : " + fichier);
			return;
		}

		Route route;

		while(this.reader.hasNextLine()){
			String ligne = this.reader.nextLine().trim(); 
			if (ligne.startsWith("#") || ligne.isEmpty()) {
                continue; 
            }

			String[] data = ligne.split(";");

			if (data.length != 4){
				continue;
			}

			try{
				String nomLieu = data[0].trim();
				Lieu lieu1 = this.obtLieu(nomLieu);
				nomLieu = data[1].trim();
				Lieu lieu2 = this.obtLieu(nomLieu);
				if(lieu1 == null || lieu2 == null){
					continue;
				}
				int longueur = Integer.parseInt(data[2].trim());
				String type = data[3].trim();

				try{
					route = new Route(lieu1, lieu2, longueur, type);
				} catch (Exception e){
					continue;
				}

				this.routes.add(route);
				
			} catch (NumberFormatException e){
				System.err.println("Erreur de formatage sur la ligne : " + ligne);
			}
		}

		this.reader.close();
	}

	/**
	 * Génère un graphe aléatoirement (pas encore implémenté).
	 */
	public void creerGraphe() {
		//creer un graphe aléatoirement
	}

	/**
	 * Cherche un lieu par son nom.
	 *
	 * @param nom le nom exact du lieu
	 * @return le lieu correspondant, ou null s'il n'existe pas
	 */
	public Lieu obtLieu(String nom){
		for (Lieu l : this.lieux) {
			if(l.obtNom().equals(nom)){
				return l;
			}
		}
		return null;
	}

	/**
	 * Affiche toutes les routes puis tous les lieux dans la console.
	 */
	public void afficher(){
		System.out.println("Graphe");
		for (Route r : this.routes) {
			r.afficher();
		}

		for (Lieu l : this.lieux) {
			
			l.afficher();
		}
	}

	/**
	 * Indique s'il existe un chemin entre deux lieux, avec un parcours en largeur.
	 *
	 * @param l1 le lieu de départ
	 * @param l2 le lieu d'arrivée
	 * @param joueur le joueur dont on utilise uniquement les routes,
	 *               ou null pour utiliser toutes les routes
	 * @return true si un chemin existe, false sinon
	 */
	public boolean cheminEntre(Lieu l1, Lieu l2, Joueur joueur){
		if (l1 == null || l2 == null){
			return false;
		}
		//Cherche un chemin si joueur = null regarde qu'importe le proprio des chemins
		ArrayList<Lieu> aVisiter = new ArrayList<>();
		ArrayList<Lieu> visiter = new ArrayList<>();
		aVisiter.add(l1);
		Lieu lieuActuel;

		while (!aVisiter.isEmpty()){
			lieuActuel = aVisiter.get(0);
			aVisiter.remove(0);
			if(lieuActuel.equals(l2)){
				return true;
			} else if (visiter.contains(lieuActuel)){
				continue;
			}
			visiter.add(lieuActuel);
			aVisiter.addAll(this.obtLieuVoisin(lieuActuel, joueur));
		}

		return false;
	}

	/**
	 * Donne les lieux directement reliés à un lieu, sans doublon.
	 *
	 * @param l le lieu dont on cherche les voisins
	 * @param joueur le joueur dont on utilise uniquement les routes,
	 *               ou null pour utiliser toutes les routes
	 * @return la liste des lieux voisins
	 */
	private ArrayList<Lieu> obtLieuVoisin(Lieu l, Joueur joueur){
		ArrayList<Lieu> resultat = new ArrayList<>();
		Lieu lieu;
		for (Route r : this.routes) {
			if(joueur != null && r.obtProprio()!=joueur){
				continue;
			}
			if(r.obtLieu1().equals(l)){
				lieu = r.obtLieu2();
				if(!resultat.contains(lieu)){
					resultat.add(lieu);
				}
			} else if (r.obtLieu2().equals(l)){
				lieu = r.obtLieu1();
				if(!resultat.contains(lieu)){
					resultat.add(lieu);
				}
			}
		}

		return resultat;
	}
}
