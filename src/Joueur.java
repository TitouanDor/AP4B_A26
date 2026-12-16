public class Joueur {

	private String nom;

	private String couleur;

	private int nombreJetons;

	private int nombrePanneauConstruit;

	private int score;

	public void jouerTour() {

	}

	private void piocher(PileDeCarte source) {

	}

	public int obtNombreJetons() {
		return 0;
	}

	public String obtNom() {
		return null;
	}

	public String obtCouleur() {
		return null;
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
