/**
 * Représente une carte routine : un objectif qui demande de relier deux {@link Lieu}
 * pour gagner des points.
 */
public class CarteRoutine{

	/** Premier lieu à relier. */
	private Lieu lieu1;

	/** Second lieu à relier. */
	private Lieu lieu2;

	/** Nombre de points de la carte (5 au minimum). */
	private int point;

	/** Courte description mettant l'objectif en contexte */
	private String description; 

	/**
	 * Crée une carte routine SANS DESCRIPTION.
	 *
	 * @param lieu1 le premier lieu à relier
	 * @param lieu2 le second lieu à relier
	 * @param point le nombre de points de la carte, ramené à 5 s'il est inférieur
	 * @throws Exception si un des lieux est null ou si les deux lieux sont identiques
	 */
	public CarteRoutine(Lieu lieu1, Lieu lieu2, int point) throws Exception {
		this(lieu1, lieu2, point, "");
	}

	/**
	 * Crée une carte routine AVEC DESCRIPTION.
	 *
	 * @param lieu1 le premier lieu à relier
	 * @param lieu2 le second lieu à relier
	 * @param point le nombre de points de la carte, ramené à 5 s'il est inférieur
	 * @param description courte description de l'objectif (convertie en chaîne vide si null)
	 * @throws Exception si un des lieux est null ou si les deux lieux sont identiques
	 */
	public CarteRoutine(Lieu lieu1, Lieu lieu2, int point, String description) throws Exception {
		if (lieu1 == lieu2 || lieu1 == null || lieu2 == null) {
			throw new Exception("Lieux invalides");
		}
		this.lieu1 = lieu1;
		this.lieu2 = lieu2;
		if (point < 5) {
			point = 5;
		}
		this.point = point;
		if (description == null) {
			this.description = "";
		} else {
			this.description = description.trim();
		}
	}

	/**
	 * @return le premier lieu à relier
	 */
	public Lieu obtLieu1() {
		return this.lieu1;
	}

	/**
	 * @return le second lieu à relier
	 */
	public Lieu obtLieu2() {
		return this.lieu2;
	}

	/**
	 * Indique si l'objectif est rempli (pas encore implémenté).
	 *
	 * @return toujours false pour le moment
	 */
	public boolean estCompletee() {
		return false;
	}

	/**
	 * @return le nombre de points de la carte
	 */
	public int obtPoint() {
		return this.point;
	}

	/**
	 * @return la description de la carte ou une chaîne vide s'il n'y en a pas
	 */
	public String obtDescription() {
		return this.description;
	}

	/**
	 * Affiche les deux lieux et le nombre de points et si elle existe la description dans la console.
	 */
	public void afficher(){
		System.out.println(this.lieu1.obtNom() + " -> " + this.lieu2.obtNom() + " " + this.point);
		if (!this.description.isEmpty()){
			System.out.println(" " + this.description);
		}
	}

}
