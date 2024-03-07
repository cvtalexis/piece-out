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

    private Direction direction;

    public TranslationDecorator(FigureInterface decoratedFigure, Direction dir) {
        super(decoratedFigure);
        this.direction = dir;

        decoratedFigure.prev = this;
        this.sui = decoratedFigure;

        System.out.println("TranslationDecorator created ( " + this + " ) : " + this.sui + " - " + this.prev);

    }

    /************************************************************************** */

    @Override
    public void move(Direction direction) {
        if (this.direction == direction) {
            switch (direction) {
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
            }
        } else
            decoratedFigure.move(direction);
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
