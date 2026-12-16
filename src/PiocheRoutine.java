import java.util.ArrayList;
import java.util.Random;

public class PiocheRoutine extends Pioche {

	private ArrayList<CarteRoutine> cartes;

	public PiocheRoutine(){
		this.cartes = new ArrayList<>();
	}

	public PiocheRoutine(int nombre){
		this.cartes = new ArrayList<>();
		for(int i = 0; i < nombre; ++i){
			this.cartes.add(new CarteRoutine());
		}
	}

	//IL FAUT METTRE EN PLACE LA GENERATION DES CARTES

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
}
