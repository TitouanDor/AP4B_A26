/**
 * Représente une carte moyen de locomotion (vélo, train, etc.).
 * Son type correspond à celui des {@link Route}.
 */
public class CarteMoyenLocomotion {

	/** Moyen de locomotion de la carte (par exemple "velo" ou "train"). */
	private String type;

	/**
	 * Crée une carte de type "DEFAULT".
	 */
	public CarteMoyenLocomotion(){
		this.type = "DEFAULT";
	}

	/**
	 * Crée une carte du type donné.
	 *
	 * @param type le moyen de locomotion de la carte
	 */
	public CarteMoyenLocomotion(String type){
		this.type = type;
	}

	/**
	 * Affiche le type de la carte dans la console.
	 */
	public void afficher(){
		System.out.println(type);
	}

	/**
	 * @return le moyen de locomotion de la carte
	 */
	public String obtType() {
		return this.type;
	}

}
