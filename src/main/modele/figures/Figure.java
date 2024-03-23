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
    }

    public static Figure createFigure(String figureName) {
        switch (figureName) {
            case "L":
                int[][] l = { { 1, 0 },
                        { 1, 0 },
                        { 1, 1 } };
                return new Figure(l);
            case "I":
                int[][] i = { { 1, 1, 1, 1 } };
                return new Figure(i);
            case "O":
                int[][] o = { { 1, 1 },
                        { 1, 1 } };
                return new Figure(o);
            case "T":
                int[][] t = { { 1, 1, 1 },
                        { 0, 1, 0 } };
                return new Figure(t);
            case "S":
                int[][] s = { { 0, 1, 1 },
                        { 1, 1, 0 } };
                return new Figure(s);
            case "Z":
                int[][] z = { { 1, 1, 0 },
                        { 0, 1, 1 } };
                return new Figure(z);
            case "J":
                int[][] j = { { 0, 1 },
                        { 0, 1 },
                        { 1, 1 } };
                return new Figure(j);
            default:
                return null;
        }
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

    @Override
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

    @Override
    public void reverseRotate(){
        // Implémenté dans RotationDecorator
    }

    @Override
    public void applySymmetry(){
        // Implémenté dans SymmetryDecorator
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

    @Override
    public boolean containsPoint(int localX, int localY, int gridCellSize) {
        // Vérifie si les coordonnées locales se trouvent à l'intérieur des dimensions
        // de la figure
        int w = getWidth() * gridCellSize;
        int h = getHeigth() * gridCellSize;
        int ly = localY / gridCellSize;
        int lx = localX / gridCellSize;
        return localX >= 0 && localX < w &&
                localY >= 0 && localY < h &&
                shape[ly][lx] != 0;
    }

    @Override
    public Figure getFigureCopy(){
        Figure figureCopy = new Figure(this.shape);
        figureCopy.setX(this.x);
        figureCopy.setY(this.y);
        return figureCopy;
    }

}
