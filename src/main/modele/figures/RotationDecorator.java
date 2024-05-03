package main.modele.figures;

/**
 * Hérite de {@code FigureDecorator}, décorateur de rotation pour une figure.
 */
public class RotationDecorator extends FigureDecorator {

    /**
     * Constructeur de la classe {@code RotationDecorator}.
     * 
     * @param decoratedFigure la figure décorée à laquelle ajouter la rotation.
     */
    public RotationDecorator(FigureInterface decoratedFigure) {
        super(decoratedFigure);
        decoratedFigure.prev = this;
        this.sui = decoratedFigure;
    }

    @Override
    public void rotate() {

        int nbRotation = getShapes().length; // ou 4
        setCurrentRotation(getCurrentRotation() + 1);
        int newRotation = decoratedFigure.getCurrentRotation();
        setShape(getShapes()[newRotation % nbRotation]);

    }

    @Override
    public void rotateInv() {
        int nbRotation = getShapes().length; // ou 4
        int newRotation = decoratedFigure.getCurrentRotation();
        if (newRotation - 1 < 0)
            newRotation = nbRotation - 1;
        else
            newRotation--;
        setCurrentRotation(newRotation);
        setShape(getShapes()[newRotation % nbRotation]);
    }

    @Override
    public void reverseRotate() {
        int nbRotation = getShapes().length; // ou 4
        setCurrentRotation(getCurrentRotation() - 1);
        int newRotation = decoratedFigure.getCurrentRotation();
        setShape(getShapes()[newRotation % nbRotation]);

    }

    @Override
    public void reverseRotateInv() {
        int nbRotation = getShapes().length; // ou 4
        int newRotation = decoratedFigure.getCurrentRotation();
        if (newRotation + 1 == nbRotation)
            newRotation = 0;
        else
            newRotation++;
        setCurrentRotation(newRotation);
        setShape(getShapes()[newRotation % nbRotation]);

    }

}
