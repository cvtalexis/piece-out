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

    /**
     * Méthode statique pour créer une instance de la classe Figure en fonction du
     * nom de la figure.
     * 
     * @param figureName Le nom de la figure.
     * @return Une instance de la classe Figure correspondant à la figure spécifiée.
     */
    public static Figure createFigure(String figureName) {
        switch (figureName) {
            case "L":
                int[][] l = { { 1, 0 },
                        { 2, 0 },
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
                int[][] t = { { 1, 2, 1 },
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
                        { 0, 2 },
                        { 1, 1 } };
                return new Figure(j);
            default:
                return null;
        }
    }

    @Override
    public void spawn(int gridWidth, int gridHeigth, ArrayList<FigureInterface> blocks) {
        Random rd = new Random();

        currentRotation = rd.nextInt(shapes.length);
        shape = shapes[currentRotation];

        // générer de nouvelles coord jusqu'à ce qu'elles ne se chevaussent pas
        /*
         * do {
         * y = rd.nextInt(getHeigth());
         * x = rd.nextInt(gridWidth - getWidth());
         * } while (checkSuperposition(blocks));
         */
        y = rd.nextInt(gridHeigth - getHeigth());
        x = rd.nextInt(gridWidth - getWidth());
        color = colors[rd.nextInt(colors.length)];
    }

    /**
     * Vérifie s'il y a une superposition avec d'autres figures.
     * 
     * @param blocks la liste des figures à vérifier
     * @return true s'il y a une superposition, sinon false
     */
    private boolean checkSuperposition(ArrayList<FigureInterface> blocks) {
        if (blocks != null) {
            for (FigureInterface figure : blocks) {
                int fx = figure.getX(), fy = figure.getY();
                int fw = figure.getWidth(), fh = figure.getHeigth();

                if (figure != this && fx < x + getWidth() && fx + fw > x && fy < y + getHeigth() && fy + fh > y) {
                    return true; // superposition
                }
            }
        }
        return false;
    }

    @Override
    public boolean checkWin(FigureInterface winShape) {
        int fx = getX(), wx = winShape.getX();
        int fy = getY(), wy = winShape.getY();
        int fw = getWidth(), ww = winShape.getWidth();
        int fh = getHeigth(), wh = winShape.getHeigth();

        int[][] fs = getShape();
        int[][] ws = winShape.getShape();
        if (fx == wx && fx + fw == wx + ww && fy == wy && fy + fh == wy + wh) {
            for (int i = 0; i < fh; i++) {
                for (int j = 0; j < fw; j++) {
                    if (fs[i][j] != ws[i][j]) {
                        return false;
                    }
                }
            }
            System.out.println("fx : " + fx + " fy : " + fy + " wx : " + wx + " wy : " + wy);
            return true;

        }
        return false;
    }

    @Override
    public boolean containsPoint(int localX, int localY, int w, int h, int lx, int ly) {
        // Vérifie si les coordonnées locales se trouvent à l'intérieur des dimensions
        // de la figure
        return localX >= 0 && localX < w &&
                localY >= 0 && localY < h &&
                shape[ly][lx] != 0;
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
    public void reverseRotate() {
        // Implémenté dans RotationDecorator
    }

    @Override
    public void applySymmetry() {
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
    public Point getRotationCenter() {
        for (int j = 0; j < shape.length; j++) {
            for (int i = 0; i < shape[j].length; i++) {
                if (shape[j][i] == 2) {
                    return new Point(i, j);
                }
            }
        }
        return null; 
    }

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
    public void setColor(Color color) {
        this.color = color;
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
    public Figure getFigureCopy() {
        Figure figureCopy = new Figure(this.shape);
        figureCopy.setX(this.x);
        figureCopy.setY(this.y);
        return figureCopy;
    }

}
