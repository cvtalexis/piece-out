package main.modele.figures;

/**
 * {@code TranslationDecorator} est une implémentation de l'interface
 * {@code FigureInterface}.
 * Représente un décorateur pour une figure qui ajoute la fonctionnalité de
 * translation.
 * Il permet à la figure d'être déplacée dans différentes directions: gauche,
 * droite, haut et bas.
 */
public class TranslationDecorator extends FigureDecorator {

    /**
     * Enumération représentant les différentes directions de translation.
     * Les valeurs possibles sont : G (gauche), D (droite), H (haut), B (bas).
     */
    public enum Direction {
        LEFT, RIGHT, UP, DOWN
    }




    private Direction dir1;
    private Direction dir2;

    public TranslationDecorator(FigureInterface decoratedFigure, Direction dir1, Direction dir2, int x, int y) {
        super(decoratedFigure, x, y);
        this.dir1 = dir1;
        this.dir2 = dir2;

    }

    /*
     * public void action(int x, int y) {
     * if ((x==posx) && (y==posy))
     * switch(dir) {
     * case D -> moveRight();
     * case G -> moveLeft();
     * default -> moveDown();
     * }
     * else decoratedFigure.action(x,y);
     * }
     */
    @Override
    public void action(int x, int y) {
        switch(dir1){
            case RIGHT -> moveRight();
            case LEFT -> moveLeft();
            case UP -> moveUp();
            case DOWN -> moveDown();
        }
        switch(dir2){
            case RIGHT -> moveRight();
            case LEFT -> moveLeft();
            case UP -> moveUp();
            case DOWN -> moveDown();
        }
    }




    @Override
    public void test() {
        super.test();
        int x = super.decoratedFigure.getX();
        System.out.println("TranslationDecorator Test : " + x);
    }

    /************************************************************************** */

    @Override
    public void move(int x, int y, Direction direction) {
        super.move(x, y, direction);
        System.out
                .println("TranslationDecorator: move figure to (" + x + ", " + y + ") in direction " + direction + ".");
    }

    private void moveDown() {
        int y = decoratedFigure.getY();
        setY(y + 1);
    }

    private void moveLeft() {
        int x = decoratedFigure.getX();
        setX(x - 1);
    }

    private void moveRight() {
        int x = decoratedFigure.getX();
        setX(x + 1);
    }

    private void moveUp() {
        int y = decoratedFigure.getY();
        setY(y - 1);
    }

}
