package main.vue;

import main.modele.figures.*;
import main.modele.figures.TranslationDecorator.*;




import javax.swing.*;
import java.awt.*;
import java.util.*;

public class GameArea extends JPanel {

    private int gridRows;
    private int gridColumns;
    private int gridCellSize;
    private Color[][] background; // A SUPPRIMER

    private FigureInterface block;

    private Figure[] figures;

    public GameArea(JPanel placeHolder, int columns) {

        placeHolder.setVisible(false);
        setBounds(placeHolder.getBounds());
        setBackground(placeHolder.getBackground());
        setBorder(placeHolder.getBorder());

        gridColumns = columns;
        gridCellSize = getBounds().width / gridColumns;
        gridRows = getBounds().height / gridCellSize;

        background = new Color[gridRows][gridColumns];
        figures = new Figure[] { new I(), new J(), new L(), new O(), new S(), new T(), new Z() };

    }

    /**
     * Spawns une nouvelle figure dans game area.
     */
    public void spawnBlock() {
        Random rd = new Random();

        Figure figure = figures[rd.nextInt(figures.length)];
        // Décorateurs translation vertical et horizontal
       // FigureDecorator translationH = new TranslationDecorator(figure,Direction.RIGHT, Direction.LEFT, 0, 0);
       FigureDecorator translationV = new TranslationDecorator(figure,Direction.UP, Direction.DOWN, 0, 0);

        //FigureDecorator rotationEtTranslation = new RotationDecorator(translationH, 0, 0);
        
        block = translationV;
        block.spawn(gridColumns);
    }

    public void testDecorator() {
        //FigureInterface block2 = new TranslationDecorator(block);
        //block2.move(1, 1, Direction.D);
        //block2.test();

    }

    /**
     * Dessine les figures dans game area.
     * 
     * @param g
     */
    private void drawBlock(Graphics g) {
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
                } else if (shape[row][col] == 2) {
                    int x = (block.getX() + col) * gridCellSize;
                    int y = (block.getY() + row) * gridCellSize;
                    drawGridSquareBottom(g, x, y);
                }

            }
        }

    }

    private void drawGridSquareBottom(Graphics g, int x, int y) {
        g.setColor(Color.black);
        g.fillRect(x, y, gridCellSize, gridCellSize);
        g.setColor(Color.black);
        g.drawRect(x, y, gridCellSize, gridCellSize);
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
    public void moveToBackground() {
        int[][] shape = block.getShape();
        int h = block.getHeigth();
        int w = block.getWidth();

        int xPos = block.getX();
        int yPos = block.getY();

        Color color = block.getColor();

        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                if (shape[r][c] == 1) {
                    background[yPos + r][xPos + c] = color;

                }
            }
        }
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

    /*
     * public void addFigureToBackground() {
     * int[][] shape = block.getShape();
     * int h = block.getHeigth();
     * int w = block.getWidth();
     * 
     * int xPos = block.getX();
     * int yPos = block.getY();
     * 
     * Color color = block.getColor();
     * 
     * for (int r = 0; r < h; r++) {
     * for (int c = 0; c < w; c++) {
     * if (shape[r][c] == 1) {
     * backgroundFigures[yPos + r][xPos + c] = block;
     * 
     * }
     * }
     * }
     * }
     */

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBlock(g);

    }


    /* GETTERS SETTERS  */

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
}
