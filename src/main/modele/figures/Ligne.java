package main.modele.figures;

import java.awt.Color;
import java.awt.Rectangle;

/**
 * Classe qui represente la figure Carree
 */
public class Ligne extends Figure {

    private static int[][][] formes = {

        { { 1, 2, 1, 1 } },

        { { 1 },
          { 2 },
          { 1 },
          { 1 } },
          
        { { 1, 1, 2, 1 } },

        { { 1 },
          { 1 },
          { 2 },
          { 1 } }   

    };

    private int rotation = 0;

    public Ligne(int x, int y, boolean deplacementHorizontal, boolean deplacementVertical) {
        super(formes[0], Color.BLUE, x, y, deplacementHorizontal, deplacementVertical);
    }

    @Override
    public void rotation(int direction) {
        // TODO : implémenter la rotation
        rotation += direction;
        if(rotation > 1) rotation = 0;
        else if(rotation < 0) rotation = 1;
        forme = formes[rotation];
        if(deplacementHorizontal == false || deplacementVertical == false){
            deplacementHorizontal = !deplacementHorizontal;
            deplacementVertical = !deplacementVertical;
        }
    }



    // TODO : méthodes et propriétes spécifiques à la figure Ligne

}
