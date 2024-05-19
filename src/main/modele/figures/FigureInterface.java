package main.modele.figures;

import main.modele.figures.SymmetryDecorator.SymmetryAxis;
import main.modele.figures.TranslationDecorator.Direction;

import java.awt.Color;
import java.awt.Point;
import java.awt.image.BufferedImage;

/**
 * Elle définit les méthodes et les propriétés communes à toutes les figures du
 * jeu.
 */
public abstract class FigureInterface {

    protected FigureInterface prev;
    protected FigureInterface sui;

    private double scale = 1.0;

    /**
     * Initialise les coordonnées d'une figure à x et y
     * 
     * @param x
     * @param y
     */
    public abstract void initFiguresCoordinates(int x, int y, int rotation);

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
     * Fait tourner la figure dans le sens inverse.
     */
    public abstract void rotateInv();

    public abstract void reverseRotate();

    public abstract void reverseRotateInv();

    /**
     * Convertie un objet de type FigureInterface en un TranslationDecorateur
     * 
     * @param figure la figure a convertir
     * @return le decorateur qui contient la figure
     */
    public static TranslationDecorator convertIntoTranslationDecorator(FigureInterface figure) {
        if (figure instanceof TranslationDecorator) {
            TranslationDecorator td = (TranslationDecorator) figure;
            return td;
        }
        return null;
    }

    /**
     * Convertie un objet de type FigureInterface en un SymmetryDecorator
     * 
     * @param figure la figure a convertir
     * @return le decorateur qui contient la figure
     */
    public static SymmetryDecorator convertIntoSymmetryDecorator(FigureInterface figure) {
        if (figure instanceof SymmetryDecorator) {
            SymmetryDecorator td = (SymmetryDecorator) figure;
            return td;
        }
        return null;
    }

    public static RotationDecorator convertIntoRotationDecorator(FigureInterface figure) {
        if (figure instanceof RotationDecorator) {
            RotationDecorator td = (RotationDecorator) figure;
            return td;
        }
        return null;
    }

    /**
     * 
     * Vérifie si le point spécifié (localX, localY) est contenu à l'intérieur des
     * dimensions (w, h) de la figure,
     * en utilisant les coordonnées locales (lx, ly) dans la forme de la figure.
     * 
     * @param localX La coordonnée x locale du point.
     * @param localY La coordonnée y locale du point.
     * @param w      La largeur de la figure.
     * @param h      La hauteur de la figure.
     * @param lx     La coordonnée x locale dans la forme de la figure.
     * @param ly     La coordonnée y locale dans la forme de la figure.
     * @return true si le point est contenu à l'intérieur de la figure, sinon false.
     */
    public abstract boolean containsPoint(int localX, int localY, int w, int h, int lx, int ly);

    public abstract void applySymmetry();

    /* GETTERS SETTERS */

    public abstract Point getRotationCenter();

    public abstract int getX();

    public abstract int getY();

    public abstract int[][] getShape();

    public abstract int[][][] getShapes();

    public abstract int getCurrentRotation();

    public abstract int getWidth();

    public abstract int getHeigth();

    public abstract Color getColor();

    public FigureInterface getPrev() {
        return prev;
    }

    public FigureInterface getSui() {
        return sui;
    }

    public abstract BufferedImage getImg();

    public abstract SymmetryAxis getSymmetryAxis();

    public double getScale() {
        return scale;
    }

    public void setScale(double scale) {
        this.scale = scale;
    }

    public abstract void setImg(BufferedImage type);

    public abstract void setX(int x);

    public abstract void setY(int y);

    public abstract void setShape(int[][] shape);

    public abstract void setCurrentRotation(int currentRotation);

    public void setPrev(FigureInterface prev) {
        this.prev = prev;
    }

    public void setSui(FigureInterface sui) {
        this.sui = sui;
    }

    public abstract void setColor(Color color);

    /* Vérification des bords */

    /**
     * Retourne la position du bord inférieur de la pièce.
     * 
     * @return la position du bord inférieur de la pièce
     */
    public abstract int getBottomEdge();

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
