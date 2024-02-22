package main.modele.figures;

import java.awt.Color;
import java.awt.Rectangle;

/**
 * Classe qui represente la figure Carree
 */
public class Ligne extends Figure {

    private static int[][][] formes = {

        { { 1, 1, 1, 1 } },

        { { 1 },
          { 1 },
          { 1 },
          { 1 } }   

    };

    private int rotation = 0;

    public Ligne(int x, int y) {
        super(new int[][] { { 1, 1, 1, 1 } }, Color.BLUE, x, y);
    }

    @Override
    public void rotation(int direction) {
        // TODO : implémenter la rotation
        rotation += direction;
        if(rotation > 1) rotation = 0;
        else if(rotation < 0) rotation = 1;
        forme = formes[rotation];
    }



    // TODO : méthodes et propriétes spécifiques à la figure Ligne

}
