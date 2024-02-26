package main.modele.figures;

/**
 * Représente la figure en forme de J.
 * Etend la classe {@code Figure} et initialise la forme de la figure.
 */
public class J extends Figure {

    public J(){
            super(new int[][] { {0, 1 }, 
                                { 0, 1 }, 
                                { 1, 1 }});
    
        }
    
}
