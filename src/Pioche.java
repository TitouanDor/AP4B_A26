import java.util.Random;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Pioche extends PileDeCarte {

	private Scanner reader;


	public Pioche(){
		String fichier = "../locomotion.dat";
		try {
			this.reader = new Scanner(new FileInputStream(fichier));
		} catch (FileNotFoundException e){
			System.err.println("N'a pas pu trouver le fichier : " + fichier);
		}

		this.chargerCarte();

	}

	private void chargerCarte(){
		while(this.reader.hasNextLine()){
			String ligne = this.reader.nextLine().trim(); 
			if (ligne.startsWith("#") || ligne.isEmpty()) {
                continue; 
            }

			String[] data = ligne.split(";");

			if (data.length != 2){
				continue;
			}

			try{
				int nombre = Integer.parseInt(data[0]);
				String type = data[1]; 

				for(int i = 0; i < nombre; ++i){
					this.cartes.add(new CarteMoyenLocomotion(type));
				}
			} catch (NumberFormatException e){
				System.err.println("Erreur de formatage sur la ligne : " + ligne);
			}
		}

		this.reader.close();
	}

	public Carte prendreCarte() {
		return null;
	}

	private void creerPiocheViaDefausse() {

	}

	public PileDeCarte prendreNCartes(int nombre) {
		return null;
	}

}
