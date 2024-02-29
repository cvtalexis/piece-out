package main.modele.figures;

import java.awt.Color;

/**
 * Classe qui represente la figure Carree
 */
public class L extends Figure {

    private static int[][][] formes = {

        { { 1, 0 },
          { 2, 0 },
          { 1, 1 } },

        { { 1, 2, 1 },
          { 1, 0, 0 } },  

        { { 1, 1 },
          { 0, 2 },
          { 0, 1 } },

        { { 0, 0, 1 },
          { 1, 2, 1 } }    

    };

    private int rotation = 0;

    public L(int x, int y, boolean deplacementHorizontal, boolean deplacementVertical) {
        super(formes[0], Color.ORANGE, x, y, deplacementHorizontal, deplacementVertical);
    }

    @Override
    public void rotation(int direction) {
        // TODO : implémenter la rotation
        rotation += direction;
        if(rotation > 3) rotation = 0;
        else if(rotation < 0) rotation = 3;
        forme = formes[rotation];
        if(deplacementHorizontal == false || deplacementVertical == false){
          deplacementHorizontal = !deplacementHorizontal;
          deplacementVertical = !deplacementVertical;
        }
    }

 

    // TODO : méthodes et propriétes spécifiques à la figure L

}
