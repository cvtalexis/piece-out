package main.vue;

import main.modele.figures.*;
import main.modele.figures.SymmetryDecorator.SymmetryAxis;
import main.modele.figures.TranslationDecorator.*;

import java.awt.*;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;

public class GameArea extends JPanel {

    private int gridRows;
    private int gridColumns;
    private int gridCellSize;

    private FigureInterface block;
    private Figure[] figures;
    private ArrayList<FigureInterface> blocks;

    private Color[][] background; // A SUPPRIMER

    public GameArea(JPanel placeHolder, int columns) {
        initControl();
        initPanel(placeHolder);

        gridColumns = columns;
        gridCellSize = getBounds().width / gridColumns;
        gridRows = getBounds().height / gridCellSize;
        background = new Color[gridRows][gridColumns];
        figures = new Figure[] { Figure.createFigure("I"), Figure.createFigure("J"), Figure.createFigure("L"),
                Figure.createFigure("O"), Figure.createFigure("S"), Figure.createFigure("T"),
                Figure.createFigure("Z") };
        blocks = new ArrayList<>();

    }

    private void initPanel(JPanel placeHolder) {
        placeHolder.setVisible(false);
        setBounds(placeHolder.getBounds());
        setBackground(placeHolder.getBackground());
        setBorder(placeHolder.getBorder());
    }

    private void initControl() {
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

                    if(fig.containsPoint(localX, localY, gridCellSize)) {
                        selectFigure(i);
                        repaint();
                        break;
                    }
                }
            }
        });
    }

    private void selectFigure(int i) {
        if (i >= 0 && i < blocks.size()) {
            block = blocks.get(i);
            System.out.println("Selected block : " + block.toString());
        }
    }

    /**
     * Spawns une nouvelle figure dans game area.
     */
    public void spawnBlock() {
        Random rd = new Random();
        for (int j = 0; j < 2; j++) {
            Figure figure = figures[rd.nextInt(figures.length)];
            TranslationDecorator left = new TranslationDecorator(figure, Direction.LEFT);
            TranslationDecorator right = new TranslationDecorator(left, Direction.RIGHT);
            TranslationDecorator up = new TranslationDecorator(figure, Direction.UP);
            TranslationDecorator down = new TranslationDecorator(up, Direction.DOWN);
            FigureDecorator rotate = new RotationDecorator(down);
            FigureDecorator symmetry = new SymmetryDecorator(rotate, SymmetryAxis.HORIZONTAL);
            // Ajouter une méthode addDecorator pour ajouter des décorateurs aléatoirement
            blocks.add(symmetry);

        }
        for (FigureInterface fig : blocks) {
            fig.spawn(gridColumns);
        }
    }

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
                if (shape[row][col] == 1) {
                    int x = (block.getX() + col) * gridCellSize;
                    int y = (block.getY() + row) * gridCellSize;
                    drawGridSquare(g, c, x, y);
                }
            }
        }
    }

    // A SUPPRIMER
    private void drawBackground(Graphics g) {
        Color color;
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridColumns; c++) {
                color = background[r][c];
                if (color != null) {

                    int x = c * gridCellSize;
                    int y = r * gridCellSize;
                    drawGridSquare(g, color, x, y);
                }
            }
        }
    }

    private void drawGridSquare(Graphics g, Color color, int x, int y) {
        g.setColor(color);
        g.fillRect(x, y, gridCellSize, gridCellSize);
        g.setColor(Color.black);
        g.drawRect(x, y, gridCellSize, gridCellSize);
    }

    // A SUPPRIMER
    public int clearLines() {
        boolean lineFilled;
        int linesCleared = 0;
        for (int r = gridRows - 1; r >= 0; r--) {
            lineFilled = true;
            for (int c = 0; c < gridColumns; c++) {
                if (background[r][c] == null) {
                    lineFilled = false;
                    break;
                }
            }

            if (lineFilled) {
                linesCleared++;
                clearLine(r);
                shiftDown(r);
                clearLine(0);
                repaint();
                r++;
            }
        }
        return linesCleared;

    }

    // A SUPPRIMER
    private void shiftDown(int r) {
        for (int row = r; row > 0; row--) {
            for (int col = 0; col < gridColumns; col++) {
                background[row][col] = background[row - 1][col];
            }

        }
    }

    // A SUPPRIMER
    private void clearLine(int r) {
        for (int i = 0; i < gridColumns; i++) {
            background[r][i] = null;
        }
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
}
