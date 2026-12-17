/**
 * Représente un lieu du plateau (une salle de l'UTBM, par exemple "T306").
 * Les lieux sont les sommets du {@link Graphe} et sont reliés par des {@link Route}.
 */
public class Lieu {

	/** Nom du lieu, utilisé pour le retrouver dans le graphe. */
	private String nom;

	/** Indique si un joueur peut encore prendre ce lieu. */
	private boolean disponible;

	/** Joueur qui possède le lieu, ou null si personne ne l'a pris. */
	private Joueur proprietaire;

	/**
	 * Crée un lieu sans propriétaire.
	 *
	 * @param nom le nom du lieu
	 */
	public Lieu(String nom){
		this.nom = nom;
		this.disponible = true;
		this.proprietaire = null;
	}

	/**
	 * @return true si le lieu peut être pris par un joueur, false sinon
	 */
	public boolean estDispo() {
		return this.disponible;
	}

	/**
	 * @return le nom du lieu
	 */
	public String obtNom() {
		return this.nom;
	}

	/**
	 * Attribue le lieu à un joueur et le rend indisponible.
	 * Ne vérifie pas si le lieu était déjà pris.
	 *
	 * @param joueur le nouveau propriétaire du lieu
	 */
	public void mettreIndispo(Joueur joueur) {
		this.proprietaire = joueur;
		this.disponible = false;
	}

	/**
	 * @return le propriétaire du lieu, ou null s'il n'y en a pas
	 */
	public Joueur obtProprio(){
		return this.proprietaire;
	}

	/**
	 * Affiche le nom du lieu dans la console.
	 */
	public void afficher(){
		System.out.println("Lieu : " + this.nom);
	}
}
