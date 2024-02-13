package main.modele.figures;

import java.awt.Color;

/**
 * Classe qui represente la figure Carree
 */
public class Carree extends Figure {

    public Carree(int x, int y) {
        super(new int[][] { { 1, 1 }, { 1, 1 } }, Color.BLUE, x, y);
    }

    @Override
    public void rotation(int direction) {
        // TODO : implémenter la rotation
    }

    @Override
    public void deplacement(int x, int y) {
        this.x += x;
        this.y += y;
    }

    // TODO : méthodes et propriétes spécifiques à la figure Carree

}
