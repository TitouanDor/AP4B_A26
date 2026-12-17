public class Lieu {

	private String nom;

	private boolean disponible;

	private Joueur proprietaire;

	public Lieu(){
		this.nom = "DEFAULT";
		this.disponible = false;
		this.proprietaire = null;
	}

	public Lieu(String nom){
		this.nom = nom;
		this.disponible = false;
		this.proprietaire = null;
	}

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

	public Joueur obtProprio(){
		return this.proprietaire;
	}

	public void afficher(){
		System.out.println("Lieu : " + this.nom);
	}

}
