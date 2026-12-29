package ecranAccueil.controleur;

import ecranAccueil.vue.EcranAccueil;
import ecranAccueil.modele.Partie;

import java.awt.*;
import java.util.List;

public class ControleurAccueil {
    private final EcranAccueil vue;
    private final Runnable versJeu;
    private Partie partie;

    public ControleurAccueil(EcranAccueil vue, Runnable versJeu){
        this.vue= vue;
        this.versJeu = versJeu;
        vue.addDemarrerListener(e-> demarrer());
    }

    public void demarrer(){
        List<String> noms = vue.ObtNoms();
        List<Color> couleurs = vue.getCouleur();

        //peut êtr moyen de mettre une exeption
        if (noms.stream().anyMatch(String::isEmpty)){
            vue.afficherErreur("Tous les joueurs doivent avoir un nom");
            return;
        }

        partie = new Partie();
        for(int i = 0; i< noms.size(); i++){
            partie.ajouterJoueur(noms.get(i),couleurs.get(i) );
        }
        versJeu.run();
    }

    public Partie getPartie(){
        return partie;
    }

}
