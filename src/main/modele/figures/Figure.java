package main.modele.figures;

import java.awt.*;
import java.util.ArrayList;

/**
 * Classe abstraite qui represente les figures du jeu
 */
public abstract class Figure {

    protected int[][] forme; // forme de la piece
    protected Color couleur; // couleur de la piece
    protected int x, y; // position de la piece dans la grille
    protected boolean deplacementHorizontal;
    protected boolean deplacementVertical;
    // protected ArrayList<Rectangle> rectangles;

    protected Figure(int[][] forme, Color couleur, int x, int y, boolean deplacementHorizontal, boolean deplacementVertical) {
        this.forme = forme;
        this.couleur = couleur;
        this.x = x;
        this.y = y;
        this.deplacementHorizontal = deplacementHorizontal;
        this.deplacementVertical = deplacementVertical;

    }


    // TODO : méthodes et propriétes communes à toutes les figures

    /**
     * Permet de tourner la pièce
     * 
     * @param direction -1 gauche, 1 droite
     */
    public abstract void rotation(int direction);

    /**
     * Permet de déplacer la pièce
     * 
     * @param x - déplacement en x
     * @param y - déplacement en y
     */
    public void deplacement(int x, int y){
        this.x = x;
        this.y = y;
    }


    public Point getCentreDeRotation() {
        for (int j = 0; j < forme.length; j++) {
            for (int i = 0; i < forme[j].length; i++) {
                if (forme[j][i] == 2) {
                    return new Point(i, j);
                }
            }
        }
        return null; 
    }

    // Getteurs

    public int[][] getForme() {
        return forme;
    }

    public Color getCouleur() {
        return couleur;
    }


    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean getDeplacementHorizontal(){
        return deplacementHorizontal;
    }

    public boolean getDeplacementVertical(){
        return deplacementVertical;
    }

}
