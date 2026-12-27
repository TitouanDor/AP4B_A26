import ecranAccueil.UI.EcranAccueil;
import ecranAccueil.UI.EcranJeu;
import ecranAccueil.controller.ControleurAccueil;

import javax.swing.*;
import java.awt.*;

public class Jeu {

	private int nombreJoueur;

	private boolean estEnCours;

	private boolean tourFinal;

	public static void main(String[] args){
		/*boolean precon = true;
        System.out.println("Hello World !");
		Defausse d = new Defausse();
		PiocheMoyenLocomotion p = new PiocheMoyenLocomotion(d);
		Graphe g = new Graphe(precon);
		PiocheRoutine pr = new PiocheRoutine(precon, 0, g);
		Magasin m = new Magasin(p, d);*/

		SwingUtilities.invokeLater(Jeu::createAndShowGUI);






		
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

	private static void createAndShowGUI() {
		JFrame frame = new JFrame("L'aventure de l'utbm");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

		CardLayout cartes = new CardLayout();
		JPanel conteneur = new JPanel(cartes);


		EcranAccueil accueil = new EcranAccueil();
		EcranJeu jeu = new EcranJeu();


		conteneur.add(accueil, "accueil");
		conteneur.add(jeu, "jeu");

		new ControleurAccueil(accueil, () -> cartes.show(conteneur, "jeu"));

		frame.add(conteneur);
		frame.setVisible(true);
	}

}


