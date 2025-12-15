package exoSwing;

import javax.swing.*;
import java.awt.*;

public class FormulaireExo2 extends JFrame {

    private JTextField txtNom;
    private JTextField txtPrenom;

    public FormulaireExo2() {
        setTitle("Exo 2 - JOptionPane");
        setSize(300, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2));

        panel.add(new JLabel("Nom :"));
        txtNom = new JTextField();
        panel.add(txtNom);

        panel.add(new JLabel("Prénom :"));
        txtPrenom = new JTextField();
        panel.add(txtPrenom);

        JButton btnValider = new JButton("Valider");
        panel.add(btnValider);

        btnValider.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    this,
                    "Nom : " + txtNom.getText() + "\nPrénom : " + txtPrenom.getText()
            );
        });

        add(panel);
    }
}

