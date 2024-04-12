package main.modele.figures;

import main.modele.figures.TranslationDecorator.Direction;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

/**
 * {@code FigureInterface} représente une figure abstraite dans le jeu.
 * Elle définit les méthodes et les propriétés communes à toutes les figures du
 * jeu.
 */
public abstract class FigureInterface {

    protected FigureInterface prev;
    protected FigureInterface sui;
   

    /**
     * Génère une nouvelle figure aléatoire et la positionne sur la grille.
     * 
     * @param gridWidth la largeur de la grille
     * @param blocks    la liste des figures déjà présentes sur la grille
     */
    public abstract void spawn(int gridWidth, int gridHeigth,  ArrayList<FigureInterface> blocks);

    /**
     * Vérifie si la forme passée en paramètre est une forme gagnante.
     * 
     * @param winShape la forme à vérifier
     * @return true si la forme est une forme gagnante, sinon false
     */
    public abstract boolean checkWin(FigureInterface winShape);

    /* Méthodes de déplacement et rotation de la figure */

    /**
     * Déplace la figure dans la direction spécifiée.
     *
     * @param direction La direction dans laquelle déplacer la figure.
     */
    public abstract void move(Direction direction);

    /**
     * Fait tourner la figure.
     */
    public abstract void rotate();

    /**
     * Converti un objet de type FigureInterface en un TranslationDecorateur
     * 
     * @param figure  la figure a convertir
     * @return          le decorateur qui contient la figure
     */
    public static TranslationDecorator convertIntoTranslationDecorator(FigureInterface figure){
        if (figure instanceof TranslationDecorator) {
            TranslationDecorator td = (TranslationDecorator) figure;
            return td;
        }
        
        return null;
    }

    public static SymmetryDecorator convertIntoSymmetryDecorator(FigureInterface figure){
        if (figure instanceof SymmetryDecorator) {
            SymmetryDecorator td = (SymmetryDecorator) figure;
            return td;
        }
        return null;
    }

    /**
     * Vérifie si le point (x, y) est contenu dans la figure.
     * 
     * @param localX
     * @param localY
     * @return true si le point est contenu dans la figure, false sinon
     */
    public abstract boolean containsPoint(int localX, int localY, int w, int h, int lx, int ly);


    public abstract void reverseRotate();

    public abstract void applySymmetry();

    /* GETTERS SETTERS */

    public abstract Point getRotationCenter();

    /**
     * Retourne la position en X de la pièce.
     * 
     * @return la position en X de la pièce
     */
    public abstract int getX();

    /**
     * Retourne la position en Y de la pièce.
     * 
     * @return la position en Y de la pièce
     */
    public abstract int getY();

    /**
     * Change la coordonnée x de la figure.
     *
     * @param x nouvelle coordonnée x
     */
    public abstract void setX(int x);

    /**
     * Change la coordonnée y de la figure.
     *
     * @param y nouvelle coordonnée y
     */
    public abstract void setY(int y);

    /**
     * Retourne la forme de la pièce.
     * 
     * @return la forme de la pièce
     */
    public abstract int[][] getShape();

    /**
     * Change la forme de la pièce.
     *
     * @param shape nouvelle forme de la pièce
     */
    public abstract void setShape(int[][] shape);

    /**
     * Retourne les différentes formes de la pièce.
     * 
     * @return les différentes formes de la pièce
     */
    public abstract int[][][] getShapes();

    /**
     * Retourne la rotation actuelle de la pièce.
     * 
     * @return la rotation actuelle de la pièce
     */
    public abstract int getCurrentRotation();

    /**
     * Change la rotation actuelle de la pièce.
     *
     * @param currentRotation nouvelle rotation actuelle de la pièce
     */
    public abstract void setCurrentRotation(int currentRotation);

    /**
     * Retourne la largeur de la pièce.
     * 
     * @return la largeur de la pièce
     */
    public abstract int getWidth();

    /**
     * Retourne la hauteur de la pièce.
     * 
     * @return la hauteur de la pièce
     */
    public abstract int getHeigth();

    public FigureInterface getPrev() {
        return prev;
    }

    public void setPrev(FigureInterface prev) {
        this.prev = prev;
    }

    public FigureInterface getSui() {
        return sui;
    }

    public void setSui(FigureInterface sui) {
        this.sui = sui;
    }

    /**
     * Retourne la couleur de la pièce.
     * 
     * @return la couleur de la pièce
     */
    public abstract Color getColor();

    public abstract void setColor(Color color);

    /* Vérification des bords */

    /**
     * Retourne la position du bord inférieur de la pièce.
     * 
     * @return la position du bord inférieur de la pièce
     */
    public abstract int getBottomEdge();

    /**
     * Retourne la position du bord supérieur de la pièce.
     * 
     * @return la position du bord supérieur de la pièce
     */
    public abstract int getTopEdge();

    /**
     * Retourne la position du bord gauche de la pièce.
     * 
     * @return la position du bord gauche de la pièce
     */
    public abstract int getLeftEdge();

    /**
     * Retourne la position du bord droit de la pièce.
     * 
     * @return la position du bord droit de la pièce
     */
    public abstract int getRightEdge();

    public abstract Figure getFigureCopy();

}
