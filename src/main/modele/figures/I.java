package main.modele.figures;

/**
 * Représente la figure en forme de I.
 * Etend la classe {@code Figure} et initialise la forme de la figure.
 */
public class I extends Figure{

    public I(){
        super(new int[][] { { 1, 1, 1, 1 } });

    }

    @Override
    public void rotate(){
        super.rotate();
        if (getWidth() == 1) {
            setX(getX() + 1);
            setY(getY() - 1);
        }else{
            setX(getX() - 1);
            setY(getY() + 1);}

    }
    
}
