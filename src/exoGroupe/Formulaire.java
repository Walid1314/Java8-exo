package exoGroupe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Formulaire extends JFrame {

    private JTextField txtNom;
    private JTextField txtPrenom;
    private JTextField txtAge;

    public Formulaire() {
        setTitle("Formulaire");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        addstudent();
    }

    private void addstudent() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Labels
        panel.add(new JLabel("Nom :"));
        txtNom = new JTextField();
        panel.add(txtNom);

        panel.add(new JLabel("Prénom :"));
        txtPrenom = new JTextField();
        panel.add(txtPrenom);

        panel.add(new JLabel("Âge :"));
        txtAge = new JTextField();
        panel.add(txtAge);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(new SubmitAction());

        panel.add(new JLabel()); // vide
        panel.add(btnSubmit);

        add(panel);
    }

    // Action du bouton
    private class SubmitAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String nom = txtNom.getText();
            String prenom = txtPrenom.getText();
            String age = txtAge.getText();
            System.out.println(nom+" "+prenom+" "+age);
        }
    }
}

