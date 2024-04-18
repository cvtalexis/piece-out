package main.vue;

import main.controleur.Controleur;
import main.modele.Model;
import main.modele.figures.*;
import main.modele.figures.SymmetryDecorator.SymmetryAxis;
import main.modele.figures.TranslationDecorator.*;

import java.awt.*;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;

public class GameArea extends JPanel {

    private static final String PATH = "src/res/puzzles/";
    private String puzzleConfig;
    private static final int WIDTH = 300; // largeur de la fenêtre

    private Game game;
    private Model model;
    private Controleur controleur;

    // attributs concernant le puzzle
    private int[][] puzzle;

    private int gridRows;
    private int gridColumns;
    private int gridCellSize;

    // attributs concernant les figures
    private FigureInterface block;
    private Figure[] figures;
    private ArrayList<FigureInterface> blocks;
    private FigureInterface winShape; // Peut être à supprimer et utiliser celui de model

    private Color[][] background;

    private boolean isCompleted = false;

    public GameArea(Game game, int puzzleNumber) {
        this.game = game;
        puzzleConfig = PATH + "puzzle" + puzzleNumber + ".txt";
        //puzzleConfig = PATH + "puzzleTest.txt";
        init(puzzleConfig);
    }

    private void init(String config) {
        model = new Model(config);
        puzzle = model.puzzleReader(puzzleConfig);

        int[] dimensions = model.getDimensions();
        gridColumns = dimensions[0];
        gridRows = dimensions[1];
        gridCellSize = WIDTH / gridColumns;

        controleur = new Controleur(this);

        initPanel();

        // initialisation des attributs concernants les figures
        background = new Color[gridRows][gridColumns];
        figures = model.getFigures();
        blocks = new ArrayList<>();
        winShape = model.getWinShape();

        initControls();

    }

    private void initPanel() {
        int height = gridRows * gridCellSize;
        setBounds(100, 100, WIDTH, height);
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
        Dimension size = new Dimension(WIDTH, height);
        setPreferredSize(size);
    }

    private void initControls() {
        initKeyboardListener();
        initMouseListener();
        setFocusable(true);
        requestFocusInWindow();
    }

    private void initMouseListener() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("Mouse clicked");
                int mouseX = e.getX();
                int mouseY = e.getY();

                for (int i = blocks.size() - 1; i >= 0; i--) {
                    FigureInterface fig = blocks.get(i);
                    System.out.println("fig : " + fig.toString());

                    int x = fig.getX() * gridCellSize;
                    int y = fig.getY() * gridCellSize;

                    // Convertir les coordonnées du clic en coordonnées locales de la figure
                    int localX = mouseX - x;
                    int localY = mouseY - y;

                    int w = fig.getWidth() * gridCellSize;
                    int h = fig.getHeigth() * gridCellSize;
                    int ly = localY / gridCellSize;
                    int lx = localX / gridCellSize;

                    if (fig.containsPoint(localX, localY, w, h, lx, ly)) {
                        selectFigure(i);
                        if (fig.getShape()[ly][lx] == 2) {
                            controleur.rotateFigure();
                            repaint();
                        }
                        break;
                    }
                }
            }
        });
    }

    private void initKeyboardListener() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        controleur.move(Direction.LEFT);
                        break;
                    case KeyEvent.VK_RIGHT:
                        controleur.move(Direction.RIGHT);
                        break;
                    case KeyEvent.VK_DOWN:
                        controleur.move(Direction.DOWN);
                        break;
                    case KeyEvent.VK_UP:
                        controleur.move(Direction.UP);
                        break;
                    case KeyEvent.VK_R:
                        controleur.rotateFigure();
                        break;
                    case KeyEvent.VK_D:
                        controleur.redo();
                        break;
                    case KeyEvent.VK_U:
                        controleur.undo();
                        break;
                    case KeyEvent.VK_S:
                        controleur.symmetryFigure();
                        break;
                    default:
                        break;
                }
            }
        });
    }

    /**
     * Sélectionne une figure à partir de son index.
     *
     * @param i l'index de la figure à sélectionner
     */
    private void selectFigure(int i) {
        if (i >= 0 && i < blocks.size()) {
            block = blocks.get(i);
            System.out.println("Selected block : " + block.toString());
        }
    }

    /**
     * Assigne les décorateurs aux figures,
     * les ajoute dans la liste des figures du puzzle 
     * et assigne les coordonnées des figures.
     */
    public void spawnBlock() { // ! PEUT ETRE A DEPLACER DANS MODEL OU FIGURE
        ArrayList<String> decorators = model.getDecorators();
        for (Figure fig : figures) {
            FigureDecorator decoratedFigure = addDecoratorsToFigure(fig, decorators);
            blocks.add(decoratedFigure);
        }

        for (FigureInterface fig : blocks) {
            int[] blockPosition = findBlockPosition();
            int x = blockPosition[0];
            int y = blockPosition[1];
            fig.spawn(x, y);
        }
    }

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
                    return new SymmetryDecorator(fig, SymmetryAxis.HORIZONTAL);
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
                return new SymmetryDecorator(decoratedFigure, SymmetryAxis.HORIZONTAL);
            default:
                return null;
        }
    }

    private int[] findBlockPosition() {
        int[] pos = new int[2];
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridColumns; c++) {

                if (puzzle[r][c] > 1 && puzzle[r][c] <= 9) {
                    pos[0] = c; // colonne pour x
                    pos[1] = r; // ligne pour y
                    puzzle[r][c] = 1;
                    return pos;
                }
            }
        }
        return pos;
    }

    public boolean update() {
        int puzzleNumber = game.getPuzzleNumber();
        if (isCompleted && puzzleNumber != 6) {
            isCompleted = false;
            repaint();
            System.out.println("complet");
            return true;
        }
        return false;
    }

    /**
     * Dessine l'arrière-plan du jeu.
     * 
     * @param g
     */
    private void drawBackground(Graphics g) {
        Color color;
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridColumns; c++) {
                color = background[r][c];
                /*
                 * Ne pas dessiner les cases vides
                 * if (color != null) {
                 * int x = c * gridCellSize;
                 * int y = r * gridCellSize;
                 * drawGridSquare(g, color, x, y);
                 * }
                 */

                int x = c * gridCellSize;
                int y = r * gridCellSize;
                if (puzzle[r][c] == 0) {
                    drawGridSquare(g, Color.DARK_GRAY, x, y);
                }
                if (puzzle[r][c] >= 1 && puzzle[r][c] <= 9) {
                    drawGridSquare(g, color, x, y);
                }
                if (puzzle[r][c] == -1) {
                    drawWinZone(g, c, r);
                }
            }
        }
    }

    /**
     * Dessine tous les blocs de la zone de jeu.
     *
     * @param g L'objet Graphics utilisé pour dessiner les blocs.
     */
    private void drawBlocks(Graphics g) {
        for (FigureInterface block2 : blocks) {
            drawBlock(g, block2);
        }
    }

    /**
     * Dessine les figures dans game area.
     * 
     * @param g
     */
    private void drawBlock(Graphics g, FigureInterface block) {
        int h = block.getHeigth();
        int w = block.getWidth();
        Color c = block.getColor();
        int[][] shape = block.getShape();

        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                if (shape[row][col] != 0) {
                    int x = (block.getX() + col) * gridCellSize;
                    int y = (block.getY() + row) * gridCellSize;
                    drawGridSquare(g, c, x, y);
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
    private void drawWinZone(Graphics g, int x, int y) { // A CORRIGER la forme est là mais pas complètement dessinée
        int w = winShape.getWidth();
        int h = winShape.getHeigth();
        winShape.setX(x);
        winShape.setY(y);
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                if (winShape.getShape()[r][c] != 0) {
                    int x2 = (x + c) * gridCellSize;
                    int y2 = (y + r) * gridCellSize;
                    g.setColor(Color.red);
                    g.fillRect(x2, y2, gridCellSize, gridCellSize);
                    g.drawRect(x2, y2, gridCellSize, gridCellSize);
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBlocks(g);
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

    public Color[][] getBack() {
        return background;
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

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public Controleur getControleur() {
        return controleur;
    }

    public int[][] getPuzzle() {
        return puzzle;
    }
}
