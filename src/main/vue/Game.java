package main.vue;

import javax.swing.*;

import main.vue.scenes.*;

public class Game extends JFrame implements Runnable {
    private Thread gameThread;

    private final double fps = 120.0; // Frame per second
    private final double ups = 60.0; // Update per second

    // classes
    private Menu menu;
    private Render render;
    private Account account;
    private GameScreen gameScreen;
    private PuzzlesCollection puzzlesCollection;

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
        puzzlesCollection = new PuzzlesCollection(this);
        render = new Render(this);
    }

    /**
     * Commence le jeu en créant un nouveau thread et en le démarrant.
     */
    public void start() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void updateGame() {
        switch (GameState.getCurrentState()) {
            case MENU:
                break;
            case ACCOUNT:
                break;
            case PUZZLE:
                    puzzlesCollection.update();
                break;
            case CHOOSE:
                break;
            default:
                break;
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
        while (true) {
            now = System.nanoTime();

            // Affichage
            if (now - lastFrame >= timePerFrame) {
                gameScreen.repaint();
                repaint(); // On met à jour l'affichage
                lastFrame = now;
                frame++;
            }

            // Mise à jour
            if (now - lastUpdate > timePerUpdate) {
                updateGame();
                lastUpdate = now;
                update++;
            }
            // Vérification des temps
            if (System.currentTimeMillis() - lastTimeCheck > 1_000) {
                lastTimeCheck = System.currentTimeMillis();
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



    public Menu getMenu() {
        return menu;
    }

    public Render getRender() {
        return render;
    }


    public GameScreen getGameScreen() {
        return gameScreen;
    }

    public Account getAccount() {
        return account;
    }

    public PuzzlesCollection getPuzzlesCollection() {
        return puzzlesCollection;
    }

}