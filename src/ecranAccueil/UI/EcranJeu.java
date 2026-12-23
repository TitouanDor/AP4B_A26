package ecranAccueil.UI;

import javax.swing.*;
import java.awt.*;

public class EcranJeu extends JPanel {
    public EcranJeu(){
        setLayout(new BorderLayout());
        JLabel titre = new JLabel("la partie commence");
        add(titre, BorderLayout.CENTER);
    }

}
