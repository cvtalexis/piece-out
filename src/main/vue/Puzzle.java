package main.vue;

import main.controleur.*;
import main.modele.Model;
import main.modele.figures.*;
import main.modele.figures.SymmetryDecorator.SymmetryAxis;
import main.modele.figures.TranslationDecorator.*;
import main.modele.outils.ImgEdit;

import java.awt.*;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.image.*;

public class Puzzle extends JPanel {

    private static final String PATH = "src/res/puzzles/"; // ! METTRE build/res/puzzles si on utilise exe.sh
    private String puzzleConfig;
    private static final int WIDTH = 300; // largeur de la fenêtre

    private Game game;
    private Model model;
    private Controleur controleur;

    // attributs concernant le puzzle
    private int[][] puzzleTab;

    private int gridRows;
    private int gridColumns;
    private int gridCellSize;

    // attributs concernant les figures
    private FigureInterface block;
    private Figure[] figures;
    private ArrayList<FigureInterface> blocks;
    private FigureInterface winShape; // Peut être à supprimer et utiliser celui de model

    private Color[][] arrierePlan;

    private boolean isCompleted = false;

    private ImageManager tileManager;
    private BufferedImage[] figuresImgTab;

    private boolean flag = true;

    /**
     * Constructeur de la classe Puzzle.
     * Initialise un puzzle avec le jeu spécifié et le numéro de puzzle donné.
     * 
     * @param game         Le jeu auquel appartient le puzzle.
     * @param puzzleNumber Le numéro du puzzle à initialiser.
     */
    public Puzzle(Game game, int puzzleNumber) {
        this.game = game;
        puzzleConfig = PATH + "puzzle" + puzzleNumber + ".txt";
       // puzzleConfig = PATH + "puzzle3.txt";
        // puzzleConfig = PATH + "puzzleTest2.txt";
        init(puzzleConfig);
    }

    private void init(String config) {
        model = new Model(config);
        tileManager = new ImageManager(model);

        figuresImgTab = tileManager.getImgInPuzzleTab();
        puzzleTab = model.puzzleReader(puzzleConfig);

        int[] dimensions = model.getDimensions();
        gridColumns = dimensions[0];
        gridRows = dimensions[1];
        gridCellSize = WIDTH / gridColumns; // ! CELLULES DE 50px

        controleur = new Controleur(this);

        initPanel();

        // initialisation des attributs concernants les figures
        arrierePlan = new Color[gridRows][gridColumns];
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
                int mouseX = e.getX();
                int mouseY = e.getY();

                for (int i = blocks.size() - 1; i >= 0; i--) {
                    FigureInterface fig = blocks.get(i);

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
                            controleur.rotateFigure(1);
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
            System.out.println("Image de block : " + block.getImg());
        }
    }

    /**
     * Initialise les figures du puzzle avec leurs décorateurs correspondants.
     * Chaque figure est décorée, puis ajoutée à la liste des figures du puzzle.
     * Ensuite, les coordonnées initiales de chaque bloc sont déterminées et
     * initialisées.
     * Ces coordonnées sont utilisées pour positionner chaque bloc dans le puzzle.
     */
    public void initFiguresDecorators() { // ! PEUT ETRE A DEPLACER DANS MODEL ?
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

    public boolean update() {
        int puzzleNumber = game.getPuzzleNumber();
        if (isCompleted && puzzleNumber != 10) {
            isCompleted = false;
            repaint();
            System.out.println("complet");
            return true;
        }
        return false;
    }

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
                if (puzzleTab[r][c] == 0) {
                    drawGridSquare(g, Color.DARK_GRAY, x, y);
                }
                if (puzzleTab[r][c] >= 1 && puzzleTab[r][c] <= 9) {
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
     * Dessine toutes les figures dans le puzzle.
     *
     * @param g
     */
    private void drawFigures(Graphics g) {
        int i = 0;
        for (FigureInterface block2 : blocks) {
            drawFigure(g, block2);
            if (flag) {
                initFiguresImg(g, block2, i);

            } else {
                drawFigureImg(g, block2);
            }

            i++;
        }
        flag = false;
    }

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
                    int x = (block.getX() + col) * gridCellSize;
                    int y = (block.getY() + row) * gridCellSize;
                    drawGridSquare(g, c, x, y);
                }
            }
        }
    }

    private void initFiguresImg(Graphics g, FigureInterface block, int i) {
        int x = block.getX() * gridCellSize, y = block.getY() * gridCellSize;
        BufferedImage img = figuresImgTab[i];
        block.setImg(img);
        g.drawImage(img, x, y, null);
        repaint();
    }

    private void drawFigureImg(Graphics g, FigureInterface f) {
        BufferedImage img = f.getImg();
        int x = f.getX() * gridCellSize;
        int y = f.getY() * gridCellSize;
        g.drawImage(img, x, y, null);
        repaint();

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
        drawPuzzle(g);
        drawFigures(g);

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
    
    public ImageManager getTileManager() {
        return tileManager;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

}
