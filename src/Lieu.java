public class Lieu {

	private String nom;

	private boolean disponible;

	private Joueur proprietaire;

	public boolean estDispo() {
		return this.disponible;
	}

	public String obtNom() {
		return this.nom;
	}

	public void mettreIndispo(Joueur joueur) {
		this.proprietaire = joueur;
		this.disponible = false;
	}

}
