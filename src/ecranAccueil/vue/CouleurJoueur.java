package ecranAccueil.vue;

import java.awt.*;

public class CouleurJoueur {

    final String nom;
    final Color couleur;

    CouleurJoueur(String nom, Color couleur) {
        this.nom = nom;
        this.couleur = couleur;
    }

    @Override
    public String toString() {
        return nom;
    }
}

