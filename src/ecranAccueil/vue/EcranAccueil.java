package ecranAccueil.vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class EcranAccueil extends JPanel {

    private static final int MIN_JOUEUR = 2;
    private static final int MAX_JOUEUR = 6;
    private int nbJoueurs = MIN_JOUEUR;

    private final List<JLabel> labelsNoms = new ArrayList<>();
    private final JPanel grilleNomJoueur = new JPanel(new GridLayout(0, 3, 10, 10));
    private final JLabel nb = new JLabel(String.valueOf(MIN_JOUEUR));
    private final JButton nbJoueurPlus = new JButton("+");
    private final JButton nbJoueurMoins = new JButton("-");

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


        // titre
        JLabel textParam = new JLabel("Paramètres Partie");
        textParam.setFont(new Font("Aptos", Font.BOLD, 50));
        textParam.setForeground(Color.pink);
        textParam.setAlignmentX(Component.CENTER_ALIGNMENT);
        textParam.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));


        //NB JOUEUR
        JLabel nbJoueur = new JLabel("Nombre jeu.modele.Joueur :");
        nbJoueur.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));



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


        for (int i = 1; i <= MAX_JOUEUR ; i++) {

            JLabel nom = new JLabel("joueur " + i + " :");
            nom.setHorizontalAlignment(SwingConstants.RIGHT);
            labelsNoms.add(nom);

            JTextField champ = new JTextField();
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


            combos.add(combo);
        }

        nbJoueurPlus.addActionListener(e->{
            if(nbJoueurs < MAX_JOUEUR){
                nbJoueurs++;
                mettreAJourLigne();
            }
        });
        nbJoueurMoins.addActionListener(e->{
            if (nbJoueurs > MIN_JOUEUR){
                nbJoueurs--;
                mettreAJourLigne();
            }
        });

        // alignement et taille
        grilleNomJoueur.setAlignmentX(Component.CENTER_ALIGNMENT);
        demarrer.setAlignmentX(Component.CENTER_ALIGNMENT);
        ligneNBJoueur.setAlignmentX(Component.CENTER_ALIGNMENT);

        mettreAJourLigne();


        colonne.add(textParam);
        colonne.add(Box.createVerticalStrut(30));
        colonne.add(ligneNBJoueur);
        colonne.add(Box.createVerticalStrut(20));
        colonne.add(grilleNomJoueur);
        colonne.add(Box.createVerticalStrut(20));
        colonne.add(demarrer);

        add(colonne, BorderLayout.NORTH);


    }

    private void mettreAJourLigne(){
        nb.setText(String.valueOf(nbJoueurs));

        grilleNomJoueur.removeAll();
        for (int i = 0; i < nbJoueurs; i++) {
            grilleNomJoueur.add(labelsNoms.get(i));
            grilleNomJoueur.add(champsNoms.get(i));
            grilleNomJoueur.add(combos.get(i));
        }

        nbJoueurMoins.setEnabled(nbJoueurs > MIN_JOUEUR);
        nbJoueurPlus.setEnabled(nbJoueurs < MAX_JOUEUR);

        grilleNomJoueur.setMaximumSize(grilleNomJoueur.getPreferredSize());
        grilleNomJoueur.revalidate();
        grilleNomJoueur.repaint();
    }

    public void addDemarrerListener(ActionListener l) {
        demarrer.addActionListener(l);
    }

    public List<String> ObtNoms() {
        List<String> noms = new ArrayList<>();
        for (int i = 0; i < nbJoueurs; i++) {
            noms.add(champsNoms.get(i).getText().trim());
        }
        return noms;
    }

    public List<Color> getCouleur() {
        List<Color> res = new ArrayList<>();
        for (int i = 0; i < nbJoueurs; i++) {
            res.add(((CouleurJoueur) combos.get(i).getSelectedItem()).couleur);
        }
        return res;
    }

    public void afficherErreur(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

}

