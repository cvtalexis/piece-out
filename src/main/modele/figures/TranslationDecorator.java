package main.modele.figures;

/**
 * Hérite de {@code FigureDecorator}, représente un décorateur de translation
 * pour une figure.
 * Elle permet de modifier le comportement d'une figure en ajoutant de la
 * translation.
 */
public class TranslationDecorator extends FigureDecorator {

    /**
     * Enumération représentant les différentes directions de translation.
     */
    public enum Direction {
        LEFT, RIGHT, UP, DOWN
    }

    private Direction direction;

    /**
     * Constructeur de la classe {@code TranslationDecorator}.
     * 
     * @param decoratedFigure La figure à décorer.
     * @param dir             La direction de la translation.
     */
    public TranslationDecorator(FigureInterface decoratedFigure, Direction dir) {
        super(decoratedFigure);
        this.direction = dir;

        decoratedFigure.prev = this;
        this.sui = decoratedFigure;
    }

    /************************************************************************** */

    /**
     * Déplace la figure dans la direction spécifiée.
     * Si la direction spécifiée correspond à la direction de la translation,
     * la figure est déplacée dans cette direction.
     * Sinon, la méthode délègue le déplacement à la figure décorée.
     * 
     * @param direction La direction du déplacement.
     */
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

    /**
     * Déplace la figure décorée d'une unité vers le bas.
     */
    private void moveDown() {
        int y = decoratedFigure.getY();
        setY(y + 1);
    }

    /**
     * Déplace la figure décorée d'une unité vers la gauche.
     */
    private void moveLeft() {
        int x = decoratedFigure.getX();
        setX(x - 1);
    }

    /**
     * Déplace la figure décorée d'une unité vers la droite.
     */
    private void moveRight() {
        int x = decoratedFigure.getX();
        setX(x + 1);
    }

    /**
     * Déplace la figure décorée d'une unité vers le haut.
     */
    private void moveUp() {
        int y = decoratedFigure.getY();
        setY(y - 1);
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

   

}
