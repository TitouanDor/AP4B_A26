import java.util.ArrayList;

public class Defausse extends PileDeCarte {

	private ArrayList<CarteMoyenLocomotion> cartes;

	public Defausse(){
		this.cartes = new ArrayList<>();
	}

	public void mettreCarte(CarteMoyenLocomotion carte) {
		this.cartes.add(carte);
	}

	public ArrayList<CarteMoyenLocomotion> obtToutesCartes() {
		ArrayList<CarteMoyenLocomotion> resultat = new ArrayList<>(cartes); // copie
		cartes.clear();
		return resultat;
	}

	public void mettreNCarte(ArrayList<CarteMoyenLocomotion> cartes) {
		for (CarteMoyenLocomotion carte : cartes) {
			this.cartes.add(carte);
		}
	}
}
