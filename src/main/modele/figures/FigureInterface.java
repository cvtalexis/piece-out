package main.modele.figures;

import java.awt.Color;

import main.modele.figures.TranslationDecorator.Direction;

/**
 * Cette interface représente une figure.
 */
public interface FigureInterface {

    public void spawn(int gridWidth);

    public void test();

    /************************************************************************** */

    /* Méthodes de déplacement et rotation de la figure */

    public void move(int x, int y, Direction direction);

    /**
     * Déplace la figure vers le haut.
     */
    public void moveUp();

    /**
     * Déplace la figure vers le bas.
     */
    public void moveDown();

    /**
     * Déplace la figure vers la droite.
     */
    public void moveRight();

    /**
     * Déplace la figure vers la gauche.
     */
    public void moveLeft();

    /**
     * Fait tourner la figure.
     */
    public void rotate();

    /* GETTERS SETTERS */

    /**
     * Retourne la position en X de la pièce.
     * 
     * @return la position en X de la pièce
     */
    public int getX();

    /**
     * Retourne la position en Y de la pièce.
     * 
     * @return la position en Y de la pièce
     */
    public int getY();

    /**
     * Change la coordonnée x de la figure.
     *
     * @param x nouvelle coordonnée x
     */
    public void setX(int x);

    /**
     * Change la coordonnée y de la figure.
     *
     * @param y nouvelle coordonnée y
     */
    public void setY(int y);

    /**
     * Retourne la forme de la pièce.
     * 
     * @return la forme de la pièce
     */
    public int[][] getShape();

    /**
     * Change la forme de la pièce.
     *
     * @param shape nouvelle forme de la pièce
     */
    public void setShape(int[][] shape);

    /**
     * Retourne les différentes formes de la pièce.
     * 
     * @return les différentes formes de la pièce
     */
    public int[][][] getShapes();

    /**
     * Retourne la rotation actuelle de la pièce.
     * 
     * @return la rotation actuelle de la pièce
     */
    public int getCurrentRotation();

    /**
     * Change la rotation actuelle de la pièce.
     *
     * @param currentRotation nouvelle rotation actuelle de la pièce
     */
    public void setCurrentRotation(int currentRotation);

    /**
     * Retourne la largeur de la pièce.
     * 
     * @return la largeur de la pièce
     */
    public int getWidth();

    /**
     * Retourne la hauteur de la pièce.
     * 
     * @return la hauteur de la pièce
     */
    public int getHeigth();

    /**
     * Retourne la couleur de la pièce.
     * 
     * @return la couleur de la pièce
     */
    public Color getColor();

    /* Vérification des bords */

    /**
     * Retourne la position du bord inférieur de la pièce.
     * 
     * @return la position du bord inférieur de la pièce
     */
    public int getBottomEdge();

    /**
     * Retourne la position du bord supérieur de la pièce.
     * 
     * @return la position du bord supérieur de la pièce
     */
    public int getTopEdge();

    /**
     * Retourne la position du bord gauche de la pièce.
     * 
     * @return la position du bord gauche de la pièce
     */
    public int getLeftEdge();

    /**
     * Retourne la position du bord droit de la pièce.
     * 
     * @return la position du bord droit de la pièce
     */
    public int getRightEdge();

}
