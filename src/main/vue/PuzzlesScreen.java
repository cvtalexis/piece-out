package main.vue;

import javax.swing.*;
import java.awt.*;

public class PuzzlesScreen extends JPanel{
    private static PuzzlesScreen instance;

    public PuzzlesScreen() {
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(880,600));
    }
    public static PuzzlesScreen getInstance() {
        if (instance == null) {
            instance = new PuzzlesScreen();
        }
        return instance;
    }

    public void addPuzzleLists(PuzzleList p) {
        add(p);

        revalidate(); // Rafraîchit le container pour refléter les changements
        repaint(); // Redessine le container
    }
}
