package main.modele.figures;

/**
 * Hérite de {@code FigureDecorator}, décorateur de translation.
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
