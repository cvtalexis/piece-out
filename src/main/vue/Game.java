package main.vue;

import java.awt.Color;
import java.awt.event.*;

import javax.swing.*;

public class Game extends JFrame implements Runnable {

    private GameScreen gameScreen;
    private Thread gameThread;

    private GameArea gameArea;
    private int score; // a supprimer
    private int level = 1; // a supprimer
    private int scrorePerLevel = 3 ;// a supprimer
    private int pause = 1000;   // a supprimer
    private int speed = 100;   // a supprimer

    private final JPanel gameAreaPlaceHolder = new JPanel();

    private final double fps = 120.0; // Frame per second
    private final double ups = 60.0; // Update per second

    /**
     * Constructeur de la classe {@code Game}.
     */
    public Game() {

        init();
        initControls();
    }

    /**
     * Initialise la fenêtre de jeux.
     */
    private void init() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        // setResizable(false);
        setTitle("Piece Out");
        gameScreen = new GameScreen(this);
        // add(gameScreen);

        initPlaceholder();
        gameArea = new GameArea(gameAreaPlaceHolder, 10);
        add(gameArea);
        pack();
        setVisible(true);
        
    }

    /**
     * Initialise une zone pour game area.
     */
    void initPlaceholder() {
        gameAreaPlaceHolder.setVisible(true);
        gameAreaPlaceHolder.setBounds(100, 100, 200, 300);
        gameAreaPlaceHolder.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    /**
     * Initialise les controls pour le jeu.
     */
    private void initControls() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        gameArea.moveFigureLeft();
                        System.out.println("left");
                        break;
                    case KeyEvent.VK_RIGHT:
                        gameArea.moveFigureRight();
                        System.out.println("right");
                        break;
                    case KeyEvent.VK_DOWN:
                        //gameArea.moveFigureDown();
                        gameArea.dropFigure();
                        System.out.println("down");
                        break;
                    case KeyEvent.VK_UP:
                        gameArea.moveFigureUP();
                        System.out.println("up");
                        break;
                    case KeyEvent.VK_R:
                        System.out.println("rotation");
                        gameArea.rotateFigure();
                        break;
                    default:
                        break;
                }
            }
        });
    }

    public void updateScore(int score, int level){
        System.out.println("Score: " + score);
        System.out.println("Level: " + level);
    }

    /**
     * Commence le jeu en créant un nouveau thread et en le démarrant.
     */
    public void start() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    /**
     * Fait tourner la boucle de jeu, qui met à jour continuellement le jeu.
     * La boucle de jeu calcule le temps entre les frames et met à jour la logique du jeu en conséquence.
     * Elle gère également le rendu de la zone de jeu et suit les frames par seconde (FPS) et les mises à jour par seconde (UPS).
     */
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

            gameArea.spawnBlock();
            while (gameArea.moveFigureDown()) {
                try {
                    Thread.sleep(pause);

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
            if (gameArea.isFigureOutOfBounds()) {
                System.out.println("Game Over");
                break;
            }

            gameArea.moveToBackground();
            score += gameArea.clearLines();
            int lvl = score / scrorePerLevel + 1;
            if (lvl > level) {
                level = lvl;
                pause -= speed;
            }
            updateScore(score, level);


            /************************************** */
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