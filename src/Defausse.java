import java.util.ArrayList;

/**
 * Représente la défausse des cartes moyen de locomotion.
 * La défausse est elle-même la liste ({@link ArrayList}) des cartes défaussées.
 * Elle sert à recharger la {@link PiocheMoyenLocomotion} quand celle-ci est vide.
 */
public class Defausse extends ArrayList<CarteMoyenLocomotion> {

	/**
	 * Crée une défausse vide.
	 */
	public Defausse(){
		super();
	}

	/**
	 * Ajoute une carte à la défausse.
	 *
	 * @param carte la carte à défausser
	 */
	public void mettreCarte(CarteMoyenLocomotion carte) {
		this.add(carte);
	}

	/**
	 * Retire toutes les cartes de la défausse et les renvoie.
	 * La défausse est vide après l'appel.
	 *
	 * @return les cartes qui étaient dans la défausse
	 */
	public ArrayList<CarteMoyenLocomotion> viderDefausse() {
		ArrayList<CarteMoyenLocomotion> resultat = new ArrayList<>(this); // copie
		this.clear();
		return resultat;
	}

	/**
	 * Ajoute plusieurs cartes à la défausse.
	 *
	 * @param cartes les cartes à défausser
	 */
	public void mettreNCartes(ArrayList<CarteMoyenLocomotion> cartes) {
		for (CarteMoyenLocomotion carte : cartes) {
			this.add(carte);
		}
	}
}
