package main.modele.figures;

import java.awt.Color;

/**
 * Classe qui represente la figure Carree
 */
public class T extends Figure {

    private static int[][][] formes = {

        { { 1, 1, 1 },
          { 0, 1, 0 },
          { 0, 1, 0 } },

        { { 0, 0, 1 },
          { 1, 1, 1 },
          { 0, 0, 1 } },  

        { { 0, 1, 0 },
          { 0, 1, 0 },
          { 1, 1, 1 } },

        { { 1, 0, 0 },
          { 1, 1, 1 },
          { 1, 0, 0 } }    

    };

    private int rotation = 0;

    public T(int x, int y) {
        super(formes[0], Color.BLACK, x, y);
    }

    @Override
    public void rotation(int direction) {
        // TODO : implémenter la rotation
        rotation += direction;
        if(rotation > 3) rotation = 0;
        else if(rotation < 0) rotation = 3;
        forme = formes[rotation];
    }



    // TODO : méthodes et propriétes spécifiques à la figure T

}
