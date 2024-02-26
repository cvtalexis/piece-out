package main.modele.figures;

import java.awt.*;
import java.util.*;
import javax.swing.*;

/**
 * Classe qui represente les figures du jeu
 */
public class Figure {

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
    public void spawn(int gridWidth) {
        Random rd = new Random();

        currentRotation = rd.nextInt(shapes.length);
        shape = shapes[currentRotation];
        y = -getHeigth();
        x = rd.nextInt(gridWidth - getWidth());
        color = colors[rd.nextInt(colors.length)];
    }

    /* Mouvements */

    public void moveDown() {
        y++;
    }

    public void moveLeft() {
        x--;
    }

    public void moveRight() {
        x++;
    }

    public void moveUp() {
        y--;
    }

    public void rotate() {
        currentRotation++;
        shape = shapes[currentRotation % 4];

    }

    public void rotateBack() {
        currentRotation--;
        shape = shapes[currentRotation % 4];
    }

    public boolean overlapsBackground(Color[][] background){
        for (int row = 0; row < shape.length; row++) {
            for (int col = 0; col < shape[row].length; col++) {
                if (shape[row][col] != 0 && background[y + row][x + col] != null){
                    return true;
                    
                }
            }
        }
        return false;
    }

    /* Bords */
    /**
     * Retourne la position du bord inférieur de la pièce.
     * 
     * @return la position du bord inférieur de la pièce
     */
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

    /* Getters */

    /**
     * Retourne la forme de la pièce.
     * 
     * @return la forme de la pièce représentée par un tableau d'entiers
     */
    public int[][] getShape() {
        return shape;
    }

    /**
     * Retourne la couleur de la pièce.
     * 
     * @return la couleur de la pièce
     */
    public Color getColor() {
        return color;
    }

    /**
     * Retourne la hauteur de la pièce.
     * 
     * @return la hauteur de la pièce
     */
    public int getHeigth() {
        return shape.length;
    }

    /**
     * Retourne la largeur de la pièce.
     * 
     * @return la largeur de la pièce
     */
    public int getWidth() {
        return shape[0].length;
    }

    /**
     * Retourne la position en X de la pièce.
     * 
     * @return la position en X de la pièce
     */
    public int getX() {
        return x;
    }

    /**
     * Retourne la position en Y de la pièce.
     * 
     * @return la position en Y de la pièce
     */
    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

}
