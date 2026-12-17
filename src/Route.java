public class Route {

	private boolean disponible;

	private String type;

	private int longueur;

	private Lieu lieu1;

	private Lieu lieu2;

	private Joueur proprietaire;

	public boolean estDispo() {
		return this.disponible;
	}

	public String obtType() {
		return this.type;
	}

	public int obtLongueur() {
		return this.longueur;
	}

	public Lieu obtLieu1() {
		return this.lieu1;
	}

	public Lieu obtLieu2() {
		return this.lieu2;
	}

	public void mettreIndispo(Joueur joueur) {
		this.disponible = false;
		this.proprietaire = joueur;
	}

	public Joueur obtProprio(){
		return this.proprietaire;
	}

}
