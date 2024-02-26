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
    // protected ArrayList<Rectangle> rectangles;

    protected Figure(int[][] forme, Color couleur, int x, int y) {
        this.forme = forme;
        this.couleur = couleur;
        this.x = x;
        this.y = y;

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

    public boolean equals(Figure figure){
        return (this.forme == figure.getForme()) && (this.couleur.equals(figure.getCouleur())) && (this.x == figure.getX()) && (this.y == figure.getY());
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

}
