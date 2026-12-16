import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class PiocheMoyenLocomotion {

    private Scanner reader;
	private ArrayList<CarteMoyenLocomotion> cartes;
	private Defausse defausse;

    public PiocheMoyenLocomotion(Defausse defausse){
		this.defausse = defausse;
		this.cartes = new ArrayList<>();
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

    public CarteMoyenLocomotion prendreCarte() {
		int taillePioche = this.cartes.size();
		if(taillePioche == 0){
			this.creerPiocheViaDefausse();
		}

		taillePioche = this.cartes.size();
		if(taillePioche == 0){
			return null;
		}

		Random rdm = new Random();
		int indice = rdm.nextInt(taillePioche);
		CarteMoyenLocomotion carte = this.cartes.get(indice);
		this.cartes.remove(carte);
		return carte;
	}

    public void afficher(){
        for (CarteMoyenLocomotion carte : this.cartes) {
            carte.afficher();
        }
    }

	private void creerPiocheViaDefausse() {
		ArrayList<CarteMoyenLocomotion> tmp = this.defausse.obtToutesCartes();
		for (CarteMoyenLocomotion carte : tmp) {
			this.cartes.add(carte);
		}

	}

	public ArrayList<CarteMoyenLocomotion> prendreNCartes(int nombre) {
		ArrayList<CarteMoyenLocomotion> resultat = new ArrayList<>();
        CarteMoyenLocomotion carte;
		for(int i = 0; i < nombre; ++i){
			carte = this.prendreCarte();
			if(carte == null){
				return resultat;
			}
			resultat.add(carte);
		}
		return resultat;
	}

    public int obtTaille(){
        return this.cartes.size();
    }

}
