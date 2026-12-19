public class Jeu {

	private int nombreJoueur;

	private boolean estEnCours;

	private boolean tourFinal;

	public static void main(String[] args){
		boolean precon = true;
        System.out.println("Hello World !");
		Defausse d = new Defausse();
		PiocheMoyenLocomotion p = new PiocheMoyenLocomotion(d);
		Graphe g = new Graphe(precon);
		g.afficher();
		PiocheRoutine pr = new PiocheRoutine(precon, 0, g);
		pr.afficher();
		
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
