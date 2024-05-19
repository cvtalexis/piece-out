package main.vue.scenes;

import main.vue.*;
import main.modele.*;
import main.vue.utils.*;
import main.controleur.*;
import main.modele.figures.*;
import main.modele.figures.SymmetryDecorator.*;
import main.modele.figures.TranslationDecorator.*;

import java.awt.*;
import java.util.*;
import java.util.List;
import java.nio.file.*;
import java.awt.event.*;
import java.awt.image.*;
import javax.swing.Timer;

public class Puzzle implements ScenesMethods {
    private static final String PATH = "../src/res/puzzles/";
    private static final int WIDTH = 300; // largeur de la fenêtre

    private Game game;
    private Model model;
    private ActionBar actionBar;
    private Controleur controleur;

    // attributs concernant le puzzle
    private int[][] puzzleTab;
    private int gridRows;
    private int gridColumns;
    private int gridCellSize;
    private Color[][] arrierePlan;
    private boolean isCompleted = false;

    // attributs concernant les figures
    private Figure[] figures;
    private FigureInterface block;
    private FigureInterface winShape; // Peut être à supprimer et utiliser celui de model
    private BufferedImage[] figuresImgTab;
    private ArrayList<FigureInterface> blocks;

    // data
    private long time;
    private int moveCount;

    // flags
    private boolean flag = true;
    private boolean isKeyboardBlocked = false;
    private int puzzleX, puzzleY; // decalage pour centrer

    /**
     * Constructeur de la classe Puzzle.
     * Initialise un puzzle avec le jeu spécifié et le numéro de puzzle donné.
     * 
     * @param game         Le jeu auquel appartient le puzzle.
     * @param puzzleNumber Le numéro du puzzle à initialiser.
     */
    public Puzzle(Game game, int id) {
        this.game = game;

        String puzzleConfig = PATH + "puzzle" + id + ".txt";
        // String puzzleConfig = PATH + "puzzle12.txt";
        init(puzzleConfig);
        time = System.currentTimeMillis();
    }

    private void init(String config) {
        actionBar = new ActionBar(0, 650, 650, 150, this);
        model = new Model(config);
        ImageManager imgManager = new ImageManager(model);
        figuresImgTab = imgManager.getImgInPuzzleTab();
        puzzleTab = model.puzzleReader(config);

        int[] dimensions = model.getDimensions();
        gridColumns = dimensions[0];
        gridRows = dimensions[1];
        gridCellSize = WIDTH / gridColumns; // ! CELLULES DE 50px

        controleur = new Controleur(this);

        // initialisation des attributs concernants les figures
        arrierePlan = new Color[gridRows][gridColumns];
        figures = model.getFigures();
        blocks = new ArrayList<>();
        winShape = model.getWinShape();

        int puzzleHeight = gridRows * gridCellSize; // Hauteur totale du puzzle
        puzzleX = (650 - WIDTH) / 2; // Coordonnée x pour le puzzle
        puzzleY = (650 - puzzleHeight) / 2; // Coordonnée y pour le puzzle
    }

    @Override
    public void render(Graphics g) {
        drawPuzzle(g);
        drawFigures(g);
        actionBar.draw(g);
    }

    /** AFFICHAGE DU PUZZLE **/

    /**
     * Dessine le puzzle du jeu.
     * 
     * @param g
     */
    private void drawPuzzle(Graphics g) {
        Color color;
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridColumns; c++) {
                color = arrierePlan[r][c];
                int x = c * gridCellSize + puzzleX;
                int y = r * gridCellSize + puzzleY;
                if (puzzleTab[r][c] == 1) {
                    // drawGridSquare(g, null, x, y);
                    g.setColor(Color.white);
                    g.fillRect(x, y, gridCellSize, gridCellSize);

                }

                if (color != null && puzzleTab[r][c] > 1 && puzzleTab[r][c] <= 9) {
                    drawGridSquare(g, color, x, y);
                }
            }
        }
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridColumns; c++) {
                if (puzzleTab[r][c] == -1) {
                    // WinZone dessinée en dernier pour éviter d'être recouverte
                    color = arrierePlan[r][c];
                    drawWinZone(g, c, r);
                }

            }
        }
    }

    /**
     * Dessine la zone de victoire .
     * La zone de victoire est représentée par une forme définie par winShape.
     * 
     * @param g
     */
    private void drawWinZone(Graphics g, int x, int y) {
        int w = winShape.getWidth();
        int h = winShape.getHeigth();
        winShape.setX(x);
        winShape.setY(y);
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                if (winShape.getShape()[r][c] != 0) {
                    int x2 = (x + c) * gridCellSize + puzzleX;
                    int y2 = (y + r) * gridCellSize + puzzleY;
                    g.setColor(new Color(255, 194, 209));
                    g.fillRect(x2, y2, gridCellSize, gridCellSize);
                    g.drawRect(x2, y2, gridCellSize, gridCellSize);
                }
            }
        }
    }

    /** AFFICHAGE DES FIGURES **/

    /**
     * Dessine toutes les figures dans le puzzle.
     *
     * @param g
     */
    private void drawFigures(Graphics g) {
        int theme = game.getAccount().getTheme();
        switch (theme) {
            case 1:
                int i = 0;
                for (FigureInterface fig : blocks) {
                    // drawFigure(g, fig);
                    if (flag) {
                        fig.setColor(null); // si le thème est le thème original alors les figures n'ont plus de couleur (car elles sont affichées par des images)
                        initFiguresImg(g, fig, i);
                    } else {
                        drawFigureImg(g, fig);
                    }
                    i++;
                }
                flag = false;

                break;
            case 2:
                for (FigureInterface fig : blocks) {
                    drawFigure(g, fig);
                }
                break;
            default:
                break;
        }
    }

    /** MISE A JOUR DU PUZZLE **/

    public boolean update() {
        int puzzleId = game.getPuzzlesCollection().getSelectedButton().getId();
        if (isCompleted && puzzleId < 12) {
            SoundPlayer.playAudio("win.wav");
            saveData(puzzleId);
            isKeyboardBlocked = true;
            try {
                Thread.sleep(3000); // Pause de 3 secondes
            } catch (Exception e) {
                e.printStackTrace();
            }
            isCompleted = false;
            isKeyboardBlocked = false;
            return true;
        }
        return false;
    }

    private void saveData(int puzzleId) {
        long end = System.currentTimeMillis();
        long duree = end - time;
        long min = duree / 60000;
        long sec = (duree / 1000) % 60;
        String formatTime = String.format("%02d:%02d", min, sec);

        try {
            List<String> lines = Files.readAllLines(Paths.get("../src/res/data/data.txt"));
            boolean found = false;
            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).contains("Puzzle N°" + puzzleId)) {
                    found = true;
                    String oldTime = lines.get(i + 1).substring(6);
                    if (compareTimes(oldTime, formatTime) > 0) {
                        lines.set(i + 1, "Time: " + formatTime);
                        lines.set(i + 2, "Moves: " + moveCount);
                    }
                    break;
                }
            }
            if (!found) {
                lines.add("Puzzle N°" + puzzleId);
                lines.add("Time: " + formatTime);
                lines.add("Moves: " + moveCount);
                lines.add("");
            }
            Files.write(Paths.get("../src/res/data/data.txt"), lines);

        } catch (Exception e) {
            System.out.println("Erreur dans la sauvegarde de données");
            e.printStackTrace();
        }

    }

    private int compareTimes(String t1, String t2) {
        String[] parts1 = t1.split(":");
        String[] parts2 = t2.split(":");
        int min1 = Integer.parseInt(parts1[0]);
        int min2 = Integer.parseInt(parts2[0]);
        if (min1 != min2) {
            return Integer.compare(min1, min2);
        }
        int sec1 = Integer.parseInt(parts1[1]);
        int sec2 = Integer.parseInt(parts2[1]);
        return Integer.compare(sec1, sec2);
    }

    public void addMove() {
        moveCount++;
    }

    public void removeMove() {
        moveCount--;
    }

    /** INITIALISATIONS DES CARACTERISTIQUES DES FIGURES **/

    /**
     * Initialise les figures du puzzle avec leurs décorateurs correspondants.
     * Chaque figure est décorée, puis ajoutée à la liste des figures du puzzle.
     * Ensuite, les coordonnées initiales de chaque bloc sont déterminées et
     * initialisées.
     * Ces coordonnées sont utilisées pour positionner chaque bloc dans le puzzle.
     */
    public void initFiguresDecorators() {
        ArrayList<String> decorators = model.getDecorators();
        int[] rotations = model.getRotations();
        int i = 0;
        for (Figure fig : figures) {
            FigureDecorator decoratedFigure = addDecoratorsToFigure(fig, decorators);
            blocks.add(decoratedFigure);
        }

        for (FigureInterface fig : blocks) {
            int rotation = rotations[i];
            int[] blockPosition = findBlockPosition(fig, rotation);
            int x = blockPosition[0];
            int y = blockPosition[1];
            fig.initFiguresCoordinates(x, y, rotation);
            i++;
        }
    }

    /**
     * Ajoute les décorateurs spécifiés à la figure donnée.
     * Chaque décorateur est retiré de la liste et appliqué à la figure, en
     * utilisant la méthode addDecorator.
     * Cette opération est répétée jusqu'à ce que tous les décorateurs soient
     * ajoutés à la figure.
     * 
     * @param fig        La figure à décorer.
     * @param decorators La liste des décorateurs à ajouter à la figure.
     * @return La figure décorée avec les décorateurs spécifiés.
     */
    private FigureDecorator addDecoratorsToFigure(Figure fig, ArrayList<String> decorators) {
        String deco = decorators.remove(0);
        FigureDecorator decoratedFigure = addDecorator(null, fig, deco);

        while (!decorators.isEmpty()) {
            deco = decorators.remove(0);
            if (!deco.equals(" ")) {
                decoratedFigure = addDecorator(decoratedFigure, null, deco);
            } else {
                break;
            }
        }
        return decoratedFigure;
    }

    private FigureDecorator addDecorator(FigureDecorator decoratedFigure, Figure fig, String deco) {
        if (decoratedFigure == null) {
            switch (deco) {
                case "LEFT":
                    return new TranslationDecorator(fig, Direction.LEFT);
                case "RIGHT":
                    return new TranslationDecorator(fig, Direction.RIGHT);
                case "UP":
                    return new TranslationDecorator(fig, Direction.UP);
                case "DOWN":
                    return new TranslationDecorator(fig, Direction.DOWN);
                case "rotation":
                    return new RotationDecorator(fig);
                case "HORIZONTALE":
                    return new SymmetryDecorator(fig, SymmetryAxis.HORIZONTAL);
                case "VERTICAL":
                    return new SymmetryDecorator(fig, SymmetryAxis.VERTICAL);
                default:
                    return null;
            }
        }
        switch (deco) {
            case "LEFT":
                return new TranslationDecorator(decoratedFigure, Direction.LEFT);
            case "RIGHT":
                return new TranslationDecorator(decoratedFigure, Direction.RIGHT);
            case "UP":
                return new TranslationDecorator(decoratedFigure, Direction.UP);
            case "DOWN":
                return new TranslationDecorator(decoratedFigure, Direction.DOWN);
            case "rotation":
                return new RotationDecorator(decoratedFigure);
            case "HORIZONTALE":
                return new SymmetryDecorator(decoratedFigure, SymmetryAxis.HORIZONTAL);
            case "VERTICAL":
                return new SymmetryDecorator(decoratedFigure, SymmetryAxis.VERTICAL);
            default:
                return null;
        }
    }

    /**
     * Recherche une position valide pour placer une nouvelle figure dans le puzzle.
     * La position de la cellule trouvée est stockée dans un tableau d'entiers
     * 
     * @return Un tableau d'entiers contenant les coordonnées de la position trouvée
     *         [colonne, ligne].
     */
    private int[] findBlockPosition(FigureInterface fig, int rotation) {
        int[] pos = new int[2];
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridColumns; c++) {

                if (puzzleTab[r][c] > 1 && puzzleTab[r][c] <= 9) {
                    // Ajuster la position de la figure pour qu'elle se positionne en fonction du
                    // premier bloc supérieur gauche non vide de la figure
                    int realC = c;
                    if (fig.getShapes()[rotation][0][0] == 0) {
                        for (int i = 0; i < fig.getShapes()[rotation][0].length; i++) {
                            if (fig.getShapes()[rotation][0][i] == 0)
                                realC -= 1;
                            else
                                break;
                        }
                    }
                    pos[0] = realC; // colonne pour x
                    pos[1] = r; // ligne pour y
                    puzzleTab[r][c] = 1;
                    return pos;
                }
            }
        }
        return pos;
    }

    /*** Fonctions auxilières pour l'affichage des figures ****/
    /**
     * Dessine une figure dans le puzzle.
     * 
     * @param g
     */
    private void drawFigure(Graphics g, FigureInterface block) {
        int h = block.getHeigth();
        int w = block.getWidth();
        Color c = block.getColor();
        int[][] shape = block.getShape();

        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                if (shape[row][col] != 0) {
                    int x = (block.getX() + col) * gridCellSize + puzzleX;
                    int y = (block.getY() + row) * gridCellSize + puzzleY;
                    drawGridSquare(g, c, x, y);
                }
            }
        }
    }

    private void initFiguresImg(Graphics g, FigureInterface block, int i) {
        int x = block.getX() * gridCellSize + puzzleX, y = block.getY() * gridCellSize + puzzleY;
        BufferedImage img = figuresImgTab[i];
        block.setImg(img);
        g.drawImage(img, x, y, null);
    }

    private void drawFigureImg(Graphics g, FigureInterface f) {
        if (f.getImg() == null) {
            return;
        }
        BufferedImage img = f.getImg();
        int x = (int) (f.getX() * gridCellSize + puzzleX - (f.getScale() - 1) * img.getWidth() / 2);
        int y = (int) (f.getY() * gridCellSize + puzzleY - (f.getScale() - 1) * img.getHeight() / 2);
        int width = (int) (img.getWidth() * f.getScale());
        int height = (int) (img.getHeight() * f.getScale());

        Color color = f.getColor();
        if (color != null) {
            drawFigureAnimation(g, f);
        } else {
            g.drawImage(img, x, y, width, height, null);
        }

    }

    private void drawFigureAnimation(Graphics g, FigureInterface block) {
        int h = block.getHeigth();
        int w = block.getWidth();
        Color c = block.getColor();
        int[][] shape = block.getShape();

        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                if (shape[row][col] != 0) {
                    int x = (block.getX() + col) * gridCellSize + puzzleX;
                    int y = (block.getY() + row) * gridCellSize + puzzleY;
                    g.setColor(c);
                    g.fillRect(x, y, gridCellSize, gridCellSize);
                }
            }
        }
    }

    private void drawGridSquare(Graphics g, Color color, int x, int y) {
        if (color == null) {
            g.setColor(Color.white);
        } else {
            g.setColor(color);
        }
        g.fillRect(x, y, gridCellSize, gridCellSize);
        g.setColor(Color.black);
        g.drawRect(x, y, gridCellSize, gridCellSize);
    }

    /** IMPLEMENTATIONS DES METHODES DE SCENES **/

    @Override
    public void keyPressed(int keyCode) {
        if (!isKeyboardBlocked) {
            switch (keyCode) {
                case KeyEvent.VK_LEFT:
                    controleur.move(Direction.LEFT);
                    break;
                case KeyEvent.VK_Q:
                    controleur.move(Direction.LEFT);
                    break;

                case KeyEvent.VK_RIGHT:
                    controleur.move(Direction.RIGHT);
                    break;
                case KeyEvent.VK_D:
                    controleur.move(Direction.RIGHT);
                    break;

                case KeyEvent.VK_DOWN:
                    controleur.move(Direction.DOWN);
                    break;
                case KeyEvent.VK_X:
                    controleur.move(Direction.DOWN);
                    break;

                case KeyEvent.VK_UP:
                    controleur.move(Direction.UP);
                    break;
                case KeyEvent.VK_Z:
                    controleur.move(Direction.UP);
                    break;

                case KeyEvent.VK_R:
                    controleur.rotateFigure(1);
                    break;
                case KeyEvent.VK_L:
                    controleur.rotateFigure(2);
                    break;
                case KeyEvent.VK_S:
                    controleur.symmetryFigure();
                    break;
                case KeyEvent.VK_E:
                    controleur.redo();
                    break;
                case KeyEvent.VK_A:
                    controleur.undo();
                    break;

                default:
                    break;
            }

        }
    }

    @Override
    public void mouseClicked(int x, int y) {
        if (y >= 650) {
            actionBar.mouseClicked(x, y);
        } else {
            int mouseX = x;
            int mouseY = y;
            for (int i = blocks.size() - 1; i >= 0; i--) {
                FigureInterface fig = blocks.get(i);

                int x2 = fig.getX() * gridCellSize + puzzleX;
                int y2 = fig.getY() * gridCellSize + puzzleY;

                // Convertir les coordonnées du clic en coordonnées locales de la figure
                int localX = mouseX - x2;
                int localY = mouseY - y2;

                int w = fig.getWidth() * gridCellSize;
                int h = fig.getHeigth() * gridCellSize;
                int ly = localY / gridCellSize;
                int lx = localX / gridCellSize;

                if (fig.containsPoint(localX, localY, w, h, lx, ly)) {
                    selectFigure(i);
                    if (fig.getShape()[ly][lx] == 2) { // si on clique sur le centre
                        if (fig.getSymmetryAxis() == null) {
                            controleur.rotateFigure(1); // tourner la figure
                        } else {
                            controleur.symmetryFigure(); // effectuer symetrie
                        }
                    } else {
                        controleur.animateFigureSelection(fig);
                        SoundPlayer.playAudio("select.wav");

                    }
                    break;
                }

            }

        }
    }

    /**
     * Sélectionne une figure à partir de son index.
     *
     * @param i l'index de la figure à sélectionner
     */
    private void selectFigure(int i) {
        if (i >= 0 && i < blocks.size()) {
            block = blocks.get(i);
        }
    }

    @Override
    public void mouseMoved(int x, int y) {
        if (y >= 650) {
            actionBar.mouseMoved(x, y);
        } else {
            // NE FAIS RIEN
        }
    }

    @Override
    public void mousePressed(int x, int y) {
        if (y >= 650) {
            actionBar.mousePressed(x, y);
        } else {
            // NE FAIS RIEN
        }
    }

    @Override
    public void mouseReleased(int x, int y) {
        actionBar.mouseReleased(x, y);
    }

    /* GETTERS SETTERS */

    public FigureInterface getBlock() {
        return block;
    }

    public int getGridRows() {
        return gridRows;
    }

    public int getGridColumns() {
        return gridColumns;
    }

    public int getGridCellSize() {
        return gridCellSize;
    }

    public Color[][] getArrierePlan() {
        return arrierePlan;
    }

    public Figure[] getFigures() {
        return figures;
    }

    public ArrayList<FigureInterface> getBlocks() {
        return blocks;
    }

    public FigureInterface getWinShape() {
        return winShape;
    }

    public Controleur getControleur() {
        return controleur;
    }

    public int[][] getPuzzleTab() {
        return puzzleTab;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public Game getGame() {
        return game;
    }

    public long getTime() {
        return System.currentTimeMillis() - time;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public void setTime(long time) {
        this.time = time;
    }

}
