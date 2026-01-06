package vista;

import java.awt.GridLayout;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelBienvenida extends JPanel {
  public PanelBienvenida() {
    setLayout(new GridLayout(1, 1));

    JLabel lbl = new JLabel("CAR-RENT", SwingConstants.CENTER);
    lbl.setFont(new Font("Roboto", Font.BOLD, 40));

    ImageIcon icon = new ImageIcon(getClass().getResource("/resources/img/logo.jpg"));
    lbl.setIcon(icon);

    lbl.setHorizontalTextPosition(SwingConstants.CENTER);
    lbl.setVerticalTextPosition(SwingConstants.TOP);

    add(lbl);
  }
}
