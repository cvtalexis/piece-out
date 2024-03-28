package main.vue;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;



public class Game extends JFrame implements Runnable {

    public static  JFrame window = new JFrame();
    public GameScreen gameScreen = new GameScreen(this);
    private Thread gameThread;

    private final double fps = 120.0; // Frame per second
    private final double ups = 60.0; // Update per second

    /**
     * Constructeur de la classe {@code Game}.
     */
    public Game() {

        window.setDefaultCloseOperation(EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.setResizable(false);
        window.setTitle("Piece Out");
        window.add(gameScreen);
        window.setVisible(true);
        window.pack();
    }



 public void start() {
        gameThread = new Thread(this);
        gameThread.start();
    }


    @Override
    public void run() {
        double timePerFrame = 1_000_000_000 / fps; // temps en nanosecondes entre chaque frame
        double timePerUpdate = 1_000_000_000 / ups; // temps en nanosecondes entre chaque update

        long lastFrame = System.nanoTime(); // Temps de la dernière frame
        long lastUpdate = lastFrame; // Temps de la dernière update
        long lastTimeCheck = System.currentTimeMillis(); // Temps de la dernière vérification du temps

        int frame = 0;
        int update = 0;

        long now;

        while (true) {

            now = System.nanoTime();

            // Affichage
            if (now - lastFrame >= timePerFrame) {
                repaint(); // On met à jour l'affichage
                lastFrame = now;
                frame++;
            }




















































            // Mise à jour
            if (now - lastUpdate > timePerUpdate) {
                // TODO : Faire une méthode updateGame
                lastUpdate = now;
                update++;
            }
            // Vérification des temps
            if (System.currentTimeMillis() - lastTimeCheck > 1_000) {
                lastTimeCheck = System.currentTimeMillis();
                System.out.println("FPS: " + frame + " UPS: " + update);
                frame = 0;
                update = 0;
            }
        }
    }

    public static void main(String[] args) {

        Game game = new Game();
        game.start();
    }


}