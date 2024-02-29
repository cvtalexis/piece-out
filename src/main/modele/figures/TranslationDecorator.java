package main.modele.figures;

/**
 * {@code TranslationDecorator} est une implémentation de l'interface {@code FigureInterface}.
 * Représente un décorateur pour une figure qui ajoute la fonctionnalité de translation.
 * Il permet à la figure d'être déplacée dans différentes directions: gauche, droite, haut et bas.
 */
public class TranslationDecorator extends FigureDecorator{

    /**
     * Enumération représentant les différentes directions de translation.
     * Les valeurs possibles sont : G (gauche), D (droite), H (haut), B (bas).
     */
    public enum Direction {G, D, H, B}

    public TranslationDecorator(FigureInterface decoratedFigure) {
        super(decoratedFigure);
    }

    


    @Override
    public void test(){
        super.test();
        int x = super.decoratedFigure.getX();
        System.out.println("TranslationDecorator Test : " + x);
    }





    /************************************************************************** */


    @Override
    public void move(int x, int y, Direction direction) {
        super.move(x, y, direction);
        System.out.println("TranslationDecorator: move figure to (" + x + ", " + y + ") in direction " + direction + ".");
    }

    @Override
    public void moveDown() {
        int y = decoratedFigure.getY();
        setY(y + 1);
    }

    @Override
    public void moveLeft() {
        int x = decoratedFigure.getX();
        setX(x - 1);
    }

    @Override
    public void moveRight() {
        int x = decoratedFigure.getX();
        setX(x + 1);
    }

    @Override
    public void moveUp() {
        int y = decoratedFigure.getY();
        setY(y - 1);
    }

    
}
