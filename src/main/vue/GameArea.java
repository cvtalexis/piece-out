package main.vue;

import main.modele.figures.*;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class GameArea extends JPanel {

    private int gridRows;
    private int gridColumns;
    private int gridCellSize;
    private Color[][] background; // A SUPPRIMER

    private Figure block;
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
        block = figures[rd.nextInt(figures.length)];
        block.spawn(gridColumns);
    }

    /* Déplacement figures */

    // A SUPPRIMER
    public boolean isFigureOutOfBounds() {
        if (block.getY() < 0) {
            block = null;
            return true;
        }
        return false;
    }

    // A SUPPRIMER
    public boolean moveFigureDown() {
        if (!checkBottom()) {

            return false;
        }

        block.moveDown();
        repaint();
        return true;
    }

    public void moveFigureLeft() {
        if (block == null)
            return;

        if (!checkLeft()) {
            return;
        }
        block.moveLeft();
        repaint();
    }

    public void moveFigureRight() {
        if (block == null)
            return;

        if (!checkRight()) {
            return;
        }
        block.moveRight();
        repaint();
    }

    public void moveFigureUP() {
        if (block == null)
            return;

        if (!checkTop()) {
            return;
        }
        block.moveUp();
        repaint();
    }

    public void dropFigure() {
        if (block == null)
            return;

        while (checkBottom()) {
            block.moveDown();
        }
        repaint();
    }

    public void rotateFigure() {
        if (block == null)
            return;
        block.rotate();
        if (!block.overlapsBackground(background)) {
            block.rotateBack();
        }

        if (block.getLeftEdge() < 0) {
            block.setX(0);
        }
        if (block.getRightEdge() >= gridColumns) {
            block.setX(gridColumns - block.getWidth());
        }
        if (block.getBottomEdge() >= gridRows) {
            block.setY(gridRows - block.getHeigth());
        }
        repaint();
    }

    /* Collision avec les bords */

    private boolean checkLeft() {
        if (block.getLeftEdge() == 0) {
            return false;
        }

        int[][] shape = block.getShape();
        int h = block.getHeigth();
        int w = block.getWidth();

        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                if (shape[row][col] != 0) {
                    int x = block.getX() + col - 1;
                    int y = block.getY() + row;
                    if (y < 0) {
                        break;
                    }
                    if (background[y][x] != null) {
                        return false;
                    }
                    break;
                }

            }
        }
        return true;
    }

    private boolean checkRight() {
        if (block.getRightEdge() == gridColumns) {
            return false;
        }

        int[][] shape = block.getShape();
        int h = block.getHeigth();
        int w = block.getWidth();

        for (int row = 0; row < h; row++) {
            for (int col = w - 1; col >= 0; col--) {
                if (shape[row][col] != 0) {
                    int x = block.getX() + col + 1;
                    int y = block.getY() + row;
                    if (y < 0) {
                        break;
                    }
                    if (background[y][x] != null) {
                        return false;
                    }
                    break;
                }

            }
        }
        return true;
    }

    private boolean checkTop() {
        if (block.getTopEdge() == 0) {
            return false;
        }
        int[][] shape = block.getShape();
        int h = block.getHeigth();
        int w = block.getWidth();

        for (int col = 0; col < w; col++) {
            for (int row = 0; row < h; row++) {
                if (shape[row][col] != 0) {
                    int x = block.getX() + col;
                    int y = block.getY() + row - 1;
                    if (y < 0) {
                        break;
                    }
                    if (background[y][x] != null) {
                        return false;
                    }
                    break;
                }

            }
        }
        return true;
    }

    private boolean checkBottom() {
        if (block.getBottomEdge() == gridRows) {
            return false;
        }

        int[][] shape = block.getShape();
        int h = block.getHeigth();
        int w = block.getWidth();

        for (int col = 0; col < w; col++) {
            for (int row = h - 1; row >= 0; row--) {
                if (shape[row][col] != 0) {
                    int x = block.getX() + col;
                    int y = block.getY() + row + 1;
                    if (y < 0) {
                        break;
                    }
                    if (background[y][x] != null) {
                        return false;
                    }
                    break;
                }

            }
        }
        return true;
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBlock(g);

    }

}
