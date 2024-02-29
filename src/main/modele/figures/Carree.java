package main.modele.figures;

import java.awt.Color;
import java.awt.Rectangle;

/**
 * Classe qui represente la figure Carree
 */
public class Carree extends Figure {

    public Carree(int x, int y, boolean deplacementHorizontal, boolean deplacementVertical) {
        super(new int[][] { { 1 } }, Color.RED, x, y, deplacementHorizontal, deplacementVertical);
    }

    @Override
    public void rotation(int direction) {
        // TODO : implémenter la rotation
    }



    // TODO : méthodes et propriétes spécifiques à la figure Carree

}
