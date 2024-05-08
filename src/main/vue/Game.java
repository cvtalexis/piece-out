package main.vue;

import javax.swing.*;
import java.awt.*;

public class Game extends JFrame {
    public JFrame window = new JFrame();
    private JPanel cardPanel;
    private CardLayout cardLayout;

    private PuzzlesScreen puzzlesScreen;

    public static String actuel = "Game";
    public static String precedent = "";
    public Game() {
        window.setTitle("PIECE-OUT");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setPreferredSize(new Dimension(1060,600));
        window.setResizable(false);
        window.setLocationRelativeTo(null);

        // Création du conteneur principal avec CardLayout
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Création du conteneur principal
        JPanel container = new JPanel(new BorderLayout());

        // Création du menu et de l'écran de jeu
        Menu menu = new Menu(this);
        GameScreen gameScreen = new GameScreen();
        puzzlesScreen = PuzzlesScreen.getInstance();

        // Ajout du menu à gauche et de l'écran de jeu à droite
        container.add(menu, BorderLayout.WEST);
        container.add(cardPanel, BorderLayout.CENTER);

        // Ajout des panneaux au conteneur principal avec des noms uniques
        cardPanel.add(gameScreen, "Game");
        cardPanel.add(puzzlesScreen, "Puzzles");

        // Ajout du conteneur principal à la fenêtre
        window.getContentPane().add(container);

        window.pack();
        window.setVisible(true);
    }

    // Méthode pour passer du GameScreen au PuzzlesScreen
    public void showPuzzlesScreen() {
        precedent = actuel;
        cardLayout.show(cardPanel, "Puzzles");
        actuel = "Puzzles";
    }

    public void showGrid(JPanel g) {
        cardPanel.add(g,"g");
        precedent = actuel;
        cardLayout.show(cardPanel,"g");
        actuel = "g";
    }

    // Méthode pour revenir au panneau précédent
    public void showPreviousPanel() {
        String tmp = precedent;
        precedent = actuel;
        cardLayout.show(cardPanel, tmp);
        actuel = tmp;
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(Game::new);
    }


}