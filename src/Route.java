/**
 * Représente une route du plateau, qui relie deux {@link Lieu}.
 * Les routes sont les arêtes du {@link Graphe} et se parcourent dans les deux sens.
 */
public class Route {

	/** Indique si un joueur peut encore prendre cette route. */
	private boolean disponible;

	/** Moyen de locomotion de la route (par exemple "velo" ou "train"). */
	private String type;

	/** Longueur de la route. */
	private int longueur;

	/** Première extrémité de la route. */
	private Lieu lieu1;

	/** Seconde extrémité de la route. */
	private Lieu lieu2;

	/** Joueur qui possède la route, ou null si personne ne l'a prise. */
	private Joueur proprietaire;

	/**
	 * Crée une route disponible et sans propriétaire.
	 *
	 * @param lieu1 la première extrémité
	 * @param lieu2 la seconde extrémité
	 * @param longueur la longueur de la route
	 * @param type le moyen de locomotion de la route
	 * @throws Exception si les deux extrémités sont le même lieu ou si l'une des deux vaut null
	 */
	public Route(Lieu lieu1, Lieu lieu2, int longueur, String type) throws Exception{
		if(lieu1 == lieu2 || lieu1 == null || lieu2 == null){
			throw new Exception("Lieux invalides pour la route");
		}
		if(longueur <= 0){
			throw new Exception("La longueur de la route doit être strictement positive");
		}
		if(type == null || type.trim().isEmpty()){
			throw new Exception("Le type de la route est invalide");
		}
		this.lieu1 = lieu1;
		this.lieu2 = lieu2;
		this.longueur = longueur;
		this.type = type.trim();
		this.proprietaire = null;
		this.disponible = true;
	}

	/**
	 * @return true si la route peut être prise par un joueur, false sinon
	 */
	public boolean estDispo() {
		return this.disponible;
	}

	/**
	 * @return le moyen de locomotion de la route
	 */
	public String obtType() {
		return this.type;
	}

	/**
	 * @return la longueur de la route
	 */
	public int obtLongueur() {
		return this.longueur;
	}

	/**
	 * @return la première extrémité de la route
	 */
	public Lieu obtLieu1() {
		return this.lieu1;
	}

	/**
	 * @return la seconde extrémité de la route
	 */
	public Lieu obtLieu2() {
		return this.lieu2;
	}

	/**
	 * Attribue la route à un joueur et la rend indisponible.
	 * Ne vérifie pas si la route était déjà prise.
	 *
	 * @param joueur le nouveau propriétaire de la route
	 */
	public void mettreIndispo(Joueur joueur) {
		this.disponible = false;
		this.proprietaire = joueur;
	}

	/**
	 * @return le propriétaire de la route, ou null s'il n'y en a pas
	 */
	public Joueur obtProprio(){
		return this.proprietaire;
	}

	/**
	 * Affiche les extrémités, la longueur et le type de la route dans la console.
	 */
	public void afficher(){
		System.out.println("Route : " + this.lieu1.obtNom() + " " + this.lieu2.obtNom() + " " + this.longueur + " " + this.type);
	}

}
