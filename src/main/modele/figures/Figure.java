package main.modele.figures;

import main.modele.figures.TranslationDecorator.*;

import java.awt.*;
import java.util.*;

/**
 * Classe qui represente les figures du jeu
 */
public class Figure extends FigureInterface {

    protected int[][] shape; // forme de la piece
    protected Color color; // couleur de la piece
    protected int x, y;

    protected int[][][] shapes;
    protected int currentRotation;
    protected Color[] colors = { Color.BLUE, Color.GREEN, Color.RED, Color.YELLOW };


    /**
     * Constructeur de la classe Figure.
     * 
     * @param forme   la forme de la pièce représentée par un tableau d'entiers
     * @param couleur la couleur de la pièce
     */
    public Figure(int[][] forme) {
        this.shape = forme;
        initShapes();
        System.out.println("Figure created ( " + this + " ) : " + this.sui + " - " + this.prev);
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

    public void spawn(int gridWidth) {
        Random rd = new Random();

        currentRotation = rd.nextInt(shapes.length);
        shape = shapes[currentRotation];
        y = rd.nextInt(getHeigth()); 
        x = rd.nextInt(gridWidth - getWidth());
        color = colors[rd.nextInt(colors.length)];
    }

    /************************************************************************** */

    /* Mouvements */

    @Override
    public void move(Direction direction) {
        System.out.println("Figure");
        // Version de base
    }

    @Override
    public void rotate() {
        // Implémenté dans RotationDecorator
    }

    /* Vérification des Bords */
    public int getBottomEdge() {
        return y + getHeigth();
    }

    public int getTopEdge() {
        return y;
    }

    public int getLeftEdge() {
        return x;
    }

    public int getRightEdge() {
        return x + getWidth();
    }

    /* Getters et Setters */

    public int[][] getShape() {
        return shape;
    }

    public int[][][] getShapes() {
        return shapes;
    }

    public int getCurrentRotation() {
        return currentRotation;
    }

    public Color getColor() {
        return color;
    }

    public int getHeigth() {
        return shape.length;
    }

    public int getWidth() {
        return shape[0].length;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setShape(int[][] shape) {
        this.shape = shape;
    }

    public void setCurrentRotation(int currentRotation) {
        this.currentRotation = currentRotation;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

}
