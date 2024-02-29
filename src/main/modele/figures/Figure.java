package main.modele.figures;

import java.awt.*;
import java.util.*;

import main.modele.figures.TranslationDecorator.*;

/**
 * Classe qui represente les figures du jeu
 */
public class Figure implements FigureInterface {

    protected int[][] shape; // forme de la piece
    protected Color color; // couleur de la piece
    protected int x, y;

    protected Color[] colors = { Color.BLUE, Color.GREEN, Color.RED, Color.YELLOW };

    protected int[][][] shapes;
    protected int currentRotation;

    /**
     * Constructeur de la classe Figure.
     * 
     * @param forme   la forme de la pièce représentée par un tableau d'entiers
     * @param couleur la couleur de la pièce
     */
    public Figure(int[][] forme) {
        this.shape = forme;
        initShapes();
    }

    /**
     * Initialise les différentes formes de la rotation pièce,
     * dans le tableau shapes.
     */
    private void initShapes() {
        shapes = new int[4][][];

        for (int i = 0; i < 4; i++) {
            int r = shape[0].length;
            int c = shape.length;
            shapes[i] = new int[r][c];
            for (int j = 0; j < r; j++) {
                for (int k = 0; k < c; k++) {
                    shapes[i][j][k] = shape[c - k - 1][j];
                }
            }
            shape = shapes[i];
        }

    }

    // A SUPPRIMER
    @Override
    public void spawn(int gridWidth) {
        Random rd = new Random();

        currentRotation = rd.nextInt(shapes.length);
        shape = shapes[currentRotation];
        y = getHeigth(); // -getHeigth();
        x = gridWidth - getWidth(); // rd.nextInt(gridWidth - getWidth());
        color = colors[rd.nextInt(colors.length)];
    }

    @Override
    public void test() {
        // System.out.println("Test");
    }

    /************************************************************************** */

    /* Mouvements */

    @Override
    public void move(int x, int y, Direction direction) {
        System.out.println("Figure");
        // Version de base
    }

    @Override
    public void moveDown() {
        // Implémenté dans TranslationDecorator
    }

    @Override
    public void moveLeft() {
        //
    }

    @Override
    public void moveRight() {
        //
    }

    @Override
    public void moveUp() {
        //
    }

    @Override
    public void rotate() {
        // Implémenté dans RotationDecorator
    }

    /* Vérification des Bords */
    @Override
    public int getBottomEdge() {
        return y + getHeigth();
    }

    @Override
    public int getTopEdge() {
        return y;
    }

    @Override
    public int getLeftEdge() {
        return x;
    }

    @Override
    public int getRightEdge() {
        return x + getWidth();
    }

    /* Getters et Setters */

    @Override
    public int[][] getShape() {
        return shape;
    }

    @Override
    public int[][][] getShapes() {
        return shapes;
    }

    @Override
    public int getCurrentRotation() {
        return currentRotation;
    }

    @Override
    public Color getColor() {
        return color;
    }

    @Override
    public int getHeigth() {
        return shape.length;
    }

    @Override
    public int getWidth() {
        return shape[0].length;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public void setShape(int[][] shape) {
        this.shape = shape;
    }

    @Override
    public void setCurrentRotation(int currentRotation) {
        this.currentRotation = currentRotation;
    }

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }

}
