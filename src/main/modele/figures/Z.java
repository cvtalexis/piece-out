package main.modele.figures;

/**
 * Représente la figure en forme de Z.
 * Etend la classe {@code Figure} et initialise la forme de la figure.
 */
public class Z extends Figure{
    public Z(){
        super(new int[][] { { 1, 1, 0 }, 
                            { 0, 1, 1 }});
    }
}
