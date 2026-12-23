/**
 * Représente le magasin : les cartes moyen de locomotion visibles que les joueurs
 * peuvent choisir. Chaque carte prise est remplacée par une carte de la
 * {@link PiocheMoyenLocomotion}.
 */
public class Magasin {

	/** Cartes visibles dans le magasin. */
	private CarteMoyenLocomotion[] cartes;
	/** Pioche utilisée pour remplir le magasin. */
	private PiocheMoyenLocomotion pioche;
	/** Défausse qui reçoit les cartes quand le magasin est refait. */
	private Defausse defausse;
	/** Nombre d'emplacements du magasin. */
	private int taille;


	/**
	 * Crée un magasin de 5 cartes tirées dans la pioche.
	 * Le magasin est refait tant qu'il n'est pas valide (voir {@link #magasinOK()}).
	 *
	 * @param pioche la pioche utilisée pour remplir le magasin
	 * @param defausse la défausse qui reçoit les cartes quand le magasin est refait
	 */
	public Magasin(PiocheMoyenLocomotion pioche, Defausse defausse){
		this.taille = 5;
		this.pioche = pioche;
		this.defausse = defausse;
		this.cartes = new CarteMoyenLocomotion[this.taille];
		for(int i = 0; i < this.taille; ++i){
			this.cartes[i] = this.pioche.prendreCarte();
		}
		this.check();
	}

	/**
	 * Prend une carte du magasin et la remplace par une carte de la pioche.
	 * Le magasin est ensuite refait tant qu'il n'est pas valide (voir {@link #magasinOK()}).
	 *
	 * @param numero l'indice de la carte à prendre, à partir de 0
	 * @return la carte prise
	 */
	public CarteMoyenLocomotion prendreCarteId(int numero) {
		if (numero < 0 || numero >= this.taille){
			return null;
		}
		CarteMoyenLocomotion carte = this.cartes[numero];
		this.cartes[numero] = this.pioche.prendreCarte();
		this.check();
		return carte;
	}

	/**
	 * Met toutes les cartes du magasin dans la défausse, puis en tire de nouvelles.
	 * Le remplissage s'arrête si la pioche ne renvoie plus de carte.
	 */
	private void refaireMagasin() {
		for (CarteMoyenLocomotion carte : this.cartes) {
			if (carte != null){
				this.defausse.mettreCarte(carte);
			}
		}

		for(int i = 0; i < this.taille; ++i){
			this.cartes[i] = this.pioche.prendreCarte();
			if(this.cartes[i] == null){
				break;
			}
		}
	}

	/**
	 * Vérifie que le magasin ne contient pas trop de cartes du même type.
	 * Les emplacements vides (null) sont ignorés.
	 *
	 * @return false si au moins 4 cartes sont du même type, true sinon
	 */
	private boolean magasinOK(){
		String type;
		int cpt = 0;
		for (CarteMoyenLocomotion carteTest : this.cartes) {
			if(carteTest == null){
				continue;
			}
			type = carteTest.obtType();
			cpt = 1;
			for (CarteMoyenLocomotion carte : this.cartes) {
				if(carte == carteTest || carte == null){
					continue;
				}
				if(!type.equals(carte.obtType())){
					continue;
				}
				++cpt;

				if(cpt >= 4){
					return false;
				}
			}
		}
		
		return true;
	}

	/** Refait le magasin tant qu'il n'est pas valide (voir {@link #magasinOK()}). */
	private void check(){
		int essais = 0;
		while(!this.magasinOK() && essais < 20){
			this.refaireMagasin();
			essais += 1; 
		}
	}

}
