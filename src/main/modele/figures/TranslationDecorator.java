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
        LEFT, RIGHT, UP, DOWN;

        /**
         * Change l'atribut direction de figure après sa rotation
         * 
         * @param dir    Direction avant la rotation
         * @param figure figure qui effectue la rotation
         */
        public static void directionAfterRotation(Direction dir, TranslationDecorator figure) {
            switch (dir) {
                case LEFT:
                    figure.direction = UP;
                    break;
                case RIGHT:
                    figure.direction = DOWN;
                    break;
                case UP:
                    figure.direction = RIGHT;
                    break;
                case DOWN:
                    figure.direction = LEFT;
            }
        }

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
            int x, y;
            switch (direction) {
                case LEFT:
                    x = decoratedFigure.getX();
                    setX(x - 1);
                    break;

                case RIGHT:
                    x = decoratedFigure.getX();
                    setX(x + 1);
                    break;

                case UP:
                    y = decoratedFigure.getY();
                    setY(y - 1);

                    break;
                case DOWN:
                    y = decoratedFigure.getY();
                    setY(y + 1);
                    break;
            }
        } else
            decoratedFigure.move(direction);
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

}
