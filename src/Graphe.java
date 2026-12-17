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
		System.out.println("chargerPrecon");
		this.chargerLieu();
		this.chargerRoute();
	}

	private void chargerLieu(){
		String fichier = "../preconstruit/lieu.dat";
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

	}

	private Lieu obtLieu(String nom){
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
}
