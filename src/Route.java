public class Route {

	private boolean disponible;

	private String type;

	private int longueur;

	private Lieu lieu1;

	private Lieu lieu2;

	private Joueur proprietaire;

	public Route(Lieu lieu1, Lieu lieu2, int longueur, String type) throws Exception{
		if(lieu1 == lieu2){
			throw new Exception("meme lieu pour la route");
		}
		this.lieu1 = lieu1;
		this.lieu2 = lieu2;
		this.longueur = longueur;
		this.type = type;
		this.proprietaire = null;
		this.disponible = false;
	}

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

	public void afficher(){
		System.out.println("Route : " + this.lieu1.obtNom() + " " + this.lieu2.obtNom() + " " + this.longueur + " " + this.type);
	}

}
