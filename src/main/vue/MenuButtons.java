package main.vue;

import javax.swing.*;
import java.awt.*;

public class MenuButtons extends JPanel {
    private JButton startButton;
    private JButton exitButton;

    public MenuButtons() {
        startButton = new JButton("Start");
        startButton.setBounds(45, 45, 75, 25);
        startButton.setBackground(Color.ORANGE);
        exitButton = new JButton("Exit");
        exitButton.setBounds(45, 45, 75, 25);
        exitButton.setBackground(Color.ORANGE);

        startButton.addActionListener(e -> {
            // Actions à exécuter lorsque le bouton "Start" est cliqué
        });

        exitButton.addActionListener(e -> {
            // Actions à exécuter lorsque le bouton "Exit" est cliqué
            System.exit(0);
        });

        // Ajout des boutons au panneau
        //this.setLayout(new FlowLayout());
        this.add(startButton);
        this.add(exitButton);
    }
}
