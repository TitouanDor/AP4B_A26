import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class PiocheRoutine {

	private ArrayList<CarteRoutine> cartes;
	private Scanner reader;

	public PiocheRoutine(boolean preconstruit, int nombreCarte, Graphe graphe){
		this.cartes = new ArrayList<>();
		if(preconstruit){
			this.chargerPrecon(graphe);
		} else{
			this.creerPioche(graphe);
		}
	}

	private void chargerPrecon(Graphe graphe){
		String fichier = "../preconstruit/routine.dat";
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

				if(!graphe.chemainEntre(lieu1, lieu2, null)){
					System.err.println("pas de chemain entre " + lieu1.obtNom() + " et " + lieu2.obtNom());
					continue;
				}

				int longueur = Integer.parseInt(data[2]);

				try{
					carte = new CarteRoutine(lieu1, lieu2, longueur);
				} catch (Exception e){
					continue;
				}

				this.cartes.add(carte);
				
			} catch (NumberFormatException e){
				System.err.println("Erreur de formatage sur la ligne : " + ligne);
			}
		}
	}

	//IL FAUT METTRE EN PLACE LA GENERATION DES CARTES
	private void creerPioche(Graphe graphe){}

	private CarteRoutine prendreCarte(){
		int taille = this.cartes.size();
		if(taille == 0){
			return null;
		}

		Random rdm = new Random();
		int indice = rdm.nextInt(taille);
		CarteRoutine carte =  this.cartes.get(indice);
		this.cartes.remove(carte);
		return carte;
	}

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

	public void mettreCarte(CarteRoutine carte) {
		this.cartes.add(carte);
	}

	public void afficher(){
		for (CarteRoutine c : this.cartes) {
			c.afficher();
		}
	}
}
