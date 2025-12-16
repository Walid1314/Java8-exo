package exoCalculatrice;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


/**
 * Classe qui gère l'interface graphique Swing
 */
public class CalculatriceFrame extends JFrame implements ActionListener {


    private JTextField display;
    private Calculateur calculateur;


    public CalculatriceFrame() {
        setTitle("Calculatrice");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        calculateur = new Calculateur();


        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);


        add(display, BorderLayout.NORTH);


        JPanel panelButtons = new JPanel(new GridLayout(5, 4, 5, 5));


        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "=", "+",
                "C"
        };


        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.addActionListener(this);
            panelButtons.add(button);
        }


        add(panelButtons, BorderLayout.CENTER);
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        String cmd = e.getActionCommand();

        // Bouton C
        if (cmd.equals("C")) {
            display.setText("");
            calculateur.reset();
            return;
        }

        // Bouton =
        if (cmd.equals("=")) {
            display.setText(String.valueOf(calculateur.getResultat()));
            return;
        }

        // Si c'est un opérateur
        if (cmd.equals("+") || cmd.equals("-") || cmd.equals("*") || cmd.equals("/")) {
            calculateur.setOperateur(cmd);
            display.setText("");
            return;
        }

        // Sinon → chiffre
        display.setText(display.getText() + cmd);

        // Enregistrer le nombre
        calculateur.setNombre(Double.parseDouble(display.getText()));
    }


}

