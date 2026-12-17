import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Graphe {

	private ArrayList<Lieu> lieux;
	private ArrayList<Route> routes;
	private Scanner reader;

	public Graphe(boolean contruirePreconstruit){
		this.lieux = new ArrayList<>();
		this.routes = new ArrayList<>();
		if(contruirePreconstruit){
			chargerPrecon();
		} else {
			creerGraphe();
		}
	}

	private void chargerPrecon(){
		this.chargerLieu("../preconstruit/lieu.dat");
		this.chargerRoute();
	}

	private void chargerLieu(String fichier){
		try {
			this.reader = new Scanner(new FileInputStream(fichier));
		} catch (FileNotFoundException e){
			System.err.println("N'a pas pu trouver le fichier : " + fichier);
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
	}

	private void chargerRoute(){
		String fichier = "../preconstruit/route.dat";
		try {
			this.reader = new Scanner(new FileInputStream(fichier));
		} catch (FileNotFoundException e){
			System.err.println("N'a pas pu trouver le fichier : " + fichier);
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
				String nomLieu = data[0];
				Lieu lieu1 = this.obtLieu(nomLieu);
				nomLieu = data[1];
				Lieu lieu2 = this.obtLieu(nomLieu);
				if(lieu1 == null || lieu2 == null){
					continue;
				}
				int longueur = Integer.parseInt(data[2]);
				String type = data[3];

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
	}

	public void creerGraphe() {
		//creer un graphe aléatoirement
	}

	public Lieu obtLieu(String nom){
		for (Lieu l : this.lieux) {
			if(l.obtNom().equals(nom)){
				return l;
			}
		}
		return null;
	}

	public void afficher(){
		System.out.println("Graphe");
		for (Route r : this.routes) {
			r.afficher();
		}

		for (Lieu l : this.lieux) {
			
			l.afficher();
		}
	}

	public boolean chemainEntre(Lieu l1, Lieu l2, Joueur joueur){
		//Cherche un chemain si joueur = null regarde qu'importe le proprio des chemains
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
