package main.modele.figures;

/**
 * Représente la figure en forme de L.
 * Etend la classe {@code Figure} et initialise la forme de la figure.
 */
public class L extends Figure{
    public L(){
        super(new int[][] { { 1, 0 }, 
                            { 1, 0 }, 
                            { 1, 1 }});
    }
    
}
