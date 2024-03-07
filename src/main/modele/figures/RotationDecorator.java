package main.modele.figures;


public class RotationDecorator extends FigureDecorator{

    public RotationDecorator(FigureInterface decoratedFigure) {
        super(decoratedFigure);
    }

    @Override
    public void rotate() {
        int nbRotation = getShapes().length ; // ou 4
        setCurrentRotation(getCurrentRotation() + 1);
        int newRotation = decoratedFigure.getCurrentRotation();
        setShape(getShapes()[newRotation % nbRotation]);
    }


    
}
