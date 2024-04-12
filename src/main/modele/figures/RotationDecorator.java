package main.modele.figures;

/**
 * Hérite de {@code FigureDecorator}, représente un décorateur de rotation pour
 * une figure.
 * Elle permet de modifier le comportement d'une figure en ajoutant de la
 * rotation.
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

    /**
     * Méthode qui effectue la rotation de la figure.
     * Elle incrémente le nombre de rotations actuelles et met à jour la forme de la
     * figure en fonction de la nouvelle rotation.
     */
    @Override
    public void rotate() {
        int nbRotation = getShapes().length; // ou 4
        setCurrentRotation(getCurrentRotation() + 1);
        int newRotation = decoratedFigure.getCurrentRotation();
        setShape(getShapes()[newRotation % nbRotation]);
        System.out.println(decoratedFigure.getX() + ", " + decoratedFigure.getY());
        System.out.println("decoratedfigure current rotation : " + decoratedFigure.getCurrentRotation() % nbRotation);
        System.out.println("current rotation : " + getCurrentRotation() % 4);
    }

    @Override
    public void reverseRotate(){
        int nbRotation = getShapes().length; // ou 4
        setCurrentRotation(getCurrentRotation() - 1);
        int newRotation = decoratedFigure.getCurrentRotation();
        setShape(getShapes()[newRotation % nbRotation]);
    }

}
