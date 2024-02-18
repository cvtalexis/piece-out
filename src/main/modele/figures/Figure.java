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
        // this.rectangles = new ArrayList<>();
        // addRectangles();

    }

    // protected void addRectangles(){
    //     for(int j=0; j<forme.length; j++){
    //         for(int i=0; i<forme[j].length; i++){
    //             if(forme[j][i] == 1) rectangles.add(new Rectangle(x + i*60, y + j*60, 60, 60));
    //         }
    //     }
    // }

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
        // rectangles.clear();
        // addRectangles();
    }

    // Getteurs

    public int[][] getForme() {
        return forme;
    }

    public Color getCouleur() {
        return couleur;
    }

    // public ArrayList<Rectangle> getRectangles(){
    //     return rectangles;
    // }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

}
