package main.modele.figures;

import java.awt.Color;
import java.awt.Rectangle;

/**
 * Classe qui represente la figure Carree
 */
public class Ligne extends Figure {

    public Ligne(int x, int y) {
        super(new int[][] { { 1, 1, 1, 1 } }, Color.BLUE, x, y);
    }

    @Override
    public void rotation(int direction) {
        // TODO : implémenter la rotation
    }

    @Override
    public void deplacement(int x, int y) {
        this.x = x;
        this.y = y;
        rectangles.clear();
        addRectangles();
        /*for(Rectangle rectangle : rectangles){
            rectangle.setBounds((int) rectangle.getX() + x, (int) rectangle.getY() + y, 60, 60);
        }*/
    }

    // TODO : méthodes et propriétes spécifiques à la figure Carree

}
