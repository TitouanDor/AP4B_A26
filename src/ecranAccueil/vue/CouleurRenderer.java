package ecranAccueil.vue;

import javax.swing.*;
import java.awt.*;

public class CouleurRenderer extends DefaultListCellRenderer{
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        if (value instanceof CouleurJoueur c) {
            label.setText(c.nom);
            label.setForeground(c.couleur);
        }
        return label;
    }
}
