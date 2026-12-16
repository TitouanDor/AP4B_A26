public class Jeu {

	private int nombreJoueur;

	private boolean estEnCours;

	private boolean tourFinal;

	public static void main(String[] args){
        System.out.println("Hello World !");
		Defausse d = new Defausse();
		PiocheMoyenLocomotion p = new PiocheMoyenLocomotion(d);
		CarteMoyenLocomotion carte;
		for(int i = 0; p.obtTaille() >= 0; ++i){
			carte = p.prendreCarte();
			carte.afficher();
			d.mettreCarte(carte);
		}
		
    }

	public void defNbJoueur(int nombre) {

	}

	public void defCouleurJoueur(Joueur joueur, String couleur) {

	}

	public void commencerPartie() {

	}

	public boolean enCours() {
		return this.estEnCours;
	}

}
