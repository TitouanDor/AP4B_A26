import java.util.ArrayList;

public class PileDeCarte {

    protected ArrayList<Carte> cartes;

    public PileDeCarte(){
        this.cartes = new ArrayList<>();
    }


    public void afficher(){
        for (Carte carte : cartes) {
            carte.afficher();
        }
    }

}
