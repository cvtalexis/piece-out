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



    // TODO : méthodes et propriétes spécifiques à la figure Carree

}
