package ecranAccueil.UI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class EcranAccueil extends JPanel {

    private final List<JTextField> champsNoms = new ArrayList<>();
    private final List<JComboBox<CouleurJoueur>> combos = new ArrayList<>();
    private final JButton demarrer = new JButton("Démarrer la partie");
    private boolean echangeEnCours = false;
    public EcranAccueil() {

        setLayout(new BorderLayout());

        JPanel colonne = new JPanel();
        colonne.setLayout(new BoxLayout(colonne, BoxLayout.PAGE_AXIS));


        JPanel ligneNBJoueur = new JPanel();
        ligneNBJoueur.setLayout(new BoxLayout(ligneNBJoueur, BoxLayout.LINE_AXIS));

        JPanel grilleNomJoueur = new JPanel(new GridLayout(0, 3, 10, 10));

        // titre
        JLabel textParam = new JLabel("Paramètres Partie");
        textParam.setFont(new Font("Aptos", Font.BOLD, 50));
        textParam.setForeground(Color.pink);
        textParam.setAlignmentX(Component.CENTER_ALIGNMENT);
        textParam.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));


        //NB JOUEUR
        JLabel nbJoueur = new JLabel("Nombre Joueur :");
        nbJoueur.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JButton nbJoueurPlus = new JButton("+");

        JButton nbJoueurMoins = new JButton("-");

        JLabel nb = new JLabel("2");// faudra mettre le nombre de joueur minimal direct
        nb.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));


        //Choix couleur

        CouleurJoueur[] couleurs = {
                new CouleurJoueur("Rouge", Color.RED),
                new CouleurJoueur("Bleu", Color.BLUE),
                new CouleurJoueur("Vert", new Color(96, 154, 49)),
                new CouleurJoueur("Orange", new Color(182, 86, 18)),
                new CouleurJoueur("Violet", new Color(124, 52, 198)),
                new CouleurJoueur("Gris", Color.GRAY),
                new CouleurJoueur("Canard", new Color(40, 136, 142))
        };
        JComboBox<CouleurJoueur> choixCouleur = new JComboBox<>(couleurs);

        //ajout des composant a la page

        //nombre de joueur
        ligneNBJoueur.add(nbJoueur);
        ligneNBJoueur.add(nbJoueurMoins);
        ligneNBJoueur.add(nb);
        ligneNBJoueur.add(nbJoueurPlus);


        for (int i = 1; i <= 6; i++) {

            JLabel nom = new JLabel("joueur " + i + " :");
            JTextField champ = new JTextField();
            nom.setHorizontalAlignment(SwingConstants.RIGHT);
            grilleNomJoueur.add(nom);

            grilleNomJoueur.add(champ);
            champsNoms.add(champ);

            JComboBox<CouleurJoueur> combo = new JComboBox<>(couleurs);
            combo.setRenderer(new CouleurRenderer());
            combo.setFocusable(false);
            combo.setSelectedIndex(i - 1);
            combo.putClientProperty("prec", combo.getSelectedIndex());

            combo.addActionListener(e -> {
                CouleurJoueur choisie = (CouleurJoueur) combo.getSelectedItem();
                combo.setForeground(choisie.couleur);
            });
            combo.setForeground(((CouleurJoueur) combo.getSelectedItem()).couleur);

            combo.addActionListener((e->{
                if (echangeEnCours) return;
                echangeEnCours = true;

                int nouveau = combo.getSelectedIndex();
                int ancien = (int) combo.getClientProperty("prec");

                for (JComboBox<CouleurJoueur> autre : combos){
                    if (autre != combo && autre.getSelectedIndex() == nouveau){
                        autre.setSelectedIndex(ancien);
                        autre.putClientProperty("prec", ancien);
                    }
                }
                combo.putClientProperty("prec", nouveau);

                echangeEnCours= false;
            }));

            grilleNomJoueur.add(combo);
            combos.add(combo);
        }


        // alignement et taille
        grilleNomJoueur.setAlignmentX(Component.CENTER_ALIGNMENT);
        grilleNomJoueur.setMaximumSize(grilleNomJoueur.getPreferredSize());
        demarrer.setAlignmentX(Component.CENTER_ALIGNMENT);
        ligneNBJoueur.setAlignmentX(Component.CENTER_ALIGNMENT);


        colonne.add(textParam);
        colonne.add(Box.createVerticalStrut(30));
        colonne.add(ligneNBJoueur);
        colonne.add(Box.createVerticalStrut(20));
        colonne.add(grilleNomJoueur);
        colonne.add(Box.createVerticalStrut(20));
        colonne.add(demarrer);

        add(colonne, BorderLayout.NORTH);


    }

    public void addDemarrerListener(ActionListener l) {
        demarrer.addActionListener(l);
    }

    public List<String> ObtNoms() {
        List<String> noms = new ArrayList<>();
        for (JTextField c : champsNoms) {
            noms.add(c.getText().trim());
        }
        return noms;
    }

    public List<Color> getCouleur() {
        List<Color> res = new ArrayList<>();
        for (JComboBox<CouleurJoueur> c : combos) {
            res.add(((CouleurJoueur) c.getSelectedItem()).couleur);
        }
        return res;
    }

    public void afficherErreur(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

}

