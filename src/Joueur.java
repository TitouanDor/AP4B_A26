import java.util.ArrayList;

public class Joueur {

	private String nom;

	private String couleur;

	private int nombreJetons;

	private int nombrePanneauConstruit;

	private int score;

	private ArrayList<CarteMoyenLocomotion> mainLocomotion;

	private ArrayList<CarteRoutine> mainRoutine;

	public void jouerTour() {

	}

	/*private void piocher("PileDeCarte" source) {

	}*/

	public int obtNombreJetons() {
		return this.nombreJetons;
	}

	public String obtNom() {
		return this.nom;
	}

	public String obtCouleur() {
		return this.couleur;
	}

	private boolean construirePanneauCovoit(Lieu lieu) {
		return false;
	}

	private boolean prendreRoute(Route route) {
		return false;
	}

	public boolean defausserCarteLocomotion(int nombre, String type) {
		return false;
	}

	public int demandePourCarteIdMagasin(int id) {
		return 0;
	}

}
