import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * Représente la pioche des cartes moyen de locomotion ({@link CarteMoyenLocomotion}).
 * Les cartes ne sont pas mélangées : chaque tirage se fait au hasard.
 * Quand la pioche est vide, elle est rechargée avec la {@link Defausse}.
 */
public class PiocheMoyenLocomotion {

    /** Lecteur utilisé pour charger le fichier des cartes. */
    private Scanner reader;
	/** Cartes restantes dans la pioche. */
	private ArrayList<CarteMoyenLocomotion> cartes;
	/** Défausse utilisée pour recharger la pioche. */
	private Defausse defausse;

    /**
     * Crée la pioche et charge ses cartes depuis ../locomotion.dat.
     *
     * @param defausse la défausse utilisée pour recharger la pioche quand elle est vide
     */
    public PiocheMoyenLocomotion(Defausse defausse){
		this.defausse = defausse;
		this.cartes = new ArrayList<>();
		String fichier = "../locomotion.dat";
		try {
			this.reader = new Scanner(new FileInputStream(fichier));
		} catch (FileNotFoundException e){
			System.err.println("N'a pas pu trouver le fichier : " + fichier);
			return;
		}

		this.chargerCarte();

	}

    /**
     * Charge les cartes depuis le fichier ouvert par le constructeur, puis le ferme.
     * Format d'une ligne : nombreDeCarte;TypeDeCarte
     * Les lignes vides, les commentaires (#) et les lignes mal formatées sont ignorés.
     */
    private void chargerCarte(){
		while(this.reader.hasNextLine()){
			String ligne = this.reader.nextLine().trim(); 
			if (ligne.startsWith("#") || ligne.isEmpty()) {
                continue; 
            }

			String[] data = ligne.split(";");

			if (data.length != 2){
				continue;
			}

			try{
				int nombre = Integer.parseInt(data[0]);
				String type = data[1]; 

				for(int i = 0; i < nombre; ++i){
					this.cartes.add(new CarteMoyenLocomotion(type));
				}
			} catch (NumberFormatException e){
				System.err.println("Erreur de formatage sur la ligne : " + ligne);
				return; 
			}
		}

		this.reader.close();
	}

    /**
     * Tire une carte au hasard et la retire de la pioche.
     * Si la pioche est vide, elle est d'abord rechargée avec la défausse.
     *
     * @return la carte tirée, ou null si la pioche et la défausse sont vides
     */
    public CarteMoyenLocomotion prendreCarte() {
		int taillePioche = this.cartes.size();
		if(taillePioche == 0){
			this.creerPiocheViaDefausse();
		}

		taillePioche = this.cartes.size();
		if(taillePioche == 0){
			return null;
		}

		Random rdm = new Random();
		int indice = rdm.nextInt(taillePioche);
		CarteMoyenLocomotion carte = this.cartes.get(indice);
		this.cartes.remove(carte);
		return carte;
	}

    /**
     * Affiche toutes les cartes restantes dans la console.
     */
    public void afficher(){
        for (CarteMoyenLocomotion carte : this.cartes) {
            carte.afficher();
        }
    }

	/** Transfère toutes les cartes de la défausse dans la pioche. */
	private void creerPiocheViaDefausse() {
		ArrayList<CarteMoyenLocomotion> tmp = this.defausse.viderDefausse();
		for (CarteMoyenLocomotion carte : tmp) {
			this.cartes.add(carte);
		}

	}

	/**
	 * Tire plusieurs cartes au hasard et les retire de la pioche.
	 *
	 * @param nombre le nombre de cartes à tirer
	 * @return les cartes tirées, moins nombreuses que demandé si la pioche
	 *         et la défausse se vident
	 */
	public ArrayList<CarteMoyenLocomotion> prendreNCartes(int nombre) {
		ArrayList<CarteMoyenLocomotion> resultat = new ArrayList<>();
        CarteMoyenLocomotion carte;
		for(int i = 0; i < nombre; ++i){
			carte = this.prendreCarte();
			if(carte == null){
				return resultat;
			}
			resultat.add(carte);
		}
		return resultat;
	}

    /**
     * @return le nombre de cartes restantes dans la pioche, sans compter la défausse
     */
    public int obtTaille(){
        return this.cartes.size();
    }

}