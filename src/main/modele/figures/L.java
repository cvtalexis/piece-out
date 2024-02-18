package main.modele.figures;

import java.awt.Color;

/**
 * Classe qui represente la figure Carree
 */
public class L extends Figure {

    public L(int x, int y) {
        super(new int[][] { { 1, 0 },
                            { 1, 0 },
                            { 1, 1 } }, Color.ORANGE, x, y);
    }

    @Override
    public void rotation(int direction) {
        // TODO : implémenter la rotation
    }

 

    // TODO : méthodes et propriétes spécifiques à la figure Carree

}
