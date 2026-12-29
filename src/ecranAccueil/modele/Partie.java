package ecranAccueil.modele;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Partie {
    public record Joueur(String nom, Color couleur){}

    private final List<Joueur> joueurs = new ArrayList<>();

    public void ajouterJoueur(String nom, Color couleur){
        joueurs.add(new Joueur(nom, couleur));
    }

    public List<Joueur> getJoueurs(){
        return joueurs;
    }

}
