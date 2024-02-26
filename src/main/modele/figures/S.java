package main.modele.figures;

/**
 * Représente la figure en forme de S.
 * Etend la classe {@code Figure} et initialise la forme de la figure.
 */
public class S extends Figure{
    public S(){
        super(new int[][] { { 0, 1, 1 }, 
                            { 1, 1, 0 }});
    }
    
}
