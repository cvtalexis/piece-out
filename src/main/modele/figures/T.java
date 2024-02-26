package main.modele.figures;

/**
 * Représente la figure en forme de T.
 * Etend la classe {@code Figure} et initialise la forme de la figure.
 */
public class T extends Figure {

    public T(){
        super(new int[][] { { 1, 1, 1 }, 
                            { 0, 1, 0 }});
    }
    
}
