package main.vue;

import javax.swing.*;
import java.awt.*;

public class GameScreen extends JPanel {

    private Game game;
    private Dimension size;

    /**
     * Constructeur de la classe {@code GameScreen}.
     */
    public GameScreen(Game game) {
        this.game = game;

        setPanelSize();
    }

    /**
     * Initialise la taille du panel.
     */
    private void setPanelSize() {
        size = new Dimension(640, 800);

        setPreferredSize(size);
        setMinimumSize(size);
        setMaximumSize(size);

    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, 100, 200);
    }

}