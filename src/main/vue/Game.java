package main.vue;

import javax.swing.*;

import main.vue.scenes.*;
import main.vue.utils.SoundPlayer;

public class Game extends JFrame implements Runnable {
    private Thread gameThread;
    
    private final double fps = 120.0; // Frame per second
    private final double ups = 60.0; // Update per second

    // classes
    private Menu menu;
    private Puzzle puzzle;
    private Render render;
    private Account account;
    private Settings settings;
    private Creating creating;
    private GameScreen gameScreen;

    private int puzzleNumber = 1;


    /**
     * Constructeur de la classe {@code Game}.
     */
    public Game() {
        initClasses();

        setTitle("Piece Out");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        

        add(gameScreen);
        pack();
        setVisible(true);
        setLocationRelativeTo(null);
    }

    private void initClasses() {
        menu = new Menu();
        account = new Account();
        gameScreen = new GameScreen(this);
        puzzle = new Puzzle(this, puzzleNumber);
        render = new Render(this);
        creating = new Creating();
        settings = new Settings();
    }

    /**
     * Commence le jeu en créant un nouveau thread et en le démarrant.
     */
    public void start() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void updateGame(){
        switch (GameState.getCurrentState()) {
            case MENU:
                break;
            case ACCOUNT:
                break;
            case PUZZLE:
                update();
                puzzle.update();
                break;
            case CREATE:
                creating.update();
                break;
            case SETTINGS:
                break;
            default:
                break;
        }
    }

    /**
     * Met à jour le puzzle en vérifiant s'il y a des mises à jour disponibles.
     */
    public void update() {
        if (puzzle.update()) {
            puzzleNumber++;
            puzzle = new Puzzle(this, puzzleNumber);
            puzzle.initFiguresDecorators();
            repaint();
        }
    }

    /**
     * Fait tourner la boucle de jeu, qui met à jour continuellement le jeu.
     * La boucle de jeu calcule le temps entre les frames et met à jour la logique
     * du jeu en conséquence.
     * Elle gère également le rendu de la zone de jeu et suit les frames par seconde
     * (FPS) et les mises à jour par seconde (UPS).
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
        puzzle.initFiguresDecorators();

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
                updateGame();
                repaint();
                lastUpdate = now;
                update++;
            }
            // Vérification des temps
            if (System.currentTimeMillis() - lastTimeCheck > 1_000) {
                lastTimeCheck = System.currentTimeMillis();
                // System.out.println("FPS: " + frame + " UPS: " + update);
                frame = 0;
                update = 0;
            }
        }
    }

    public static void main(String[] args) {
        Game game = new Game(); // test
        game.gameScreen.initInputs();
        game.start();
    }

    public int getPuzzleNumber() {
        return puzzleNumber;
    }

    public Puzzle getPuzzle() {
        return puzzle;
    }

    public Menu getMenu() {
        return menu;
    }

    public Render getRender() {
        return render;
    }

    public Creating getCreating() {
        return creating;
    }

    public GameScreen getGameScreen() {
        return gameScreen;
    }

    public Account getAccount() {
        return account;
    }

    public Settings getSettings() {
        return settings;
    }


}