public class Jeu {

	private int nombreJoueur;

	private boolean estEnCours;

	private boolean tourFinal;

	public static void main(String[] args){
        System.out.println("Hello World !");
		Defausse d = new Defausse();
		PiocheMoyenLocomotion p = new PiocheMoyenLocomotion(d);
		Graphe g = new Graphe(true);
		g.afficher();
		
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
