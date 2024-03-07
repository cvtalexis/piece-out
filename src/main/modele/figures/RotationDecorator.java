package main.modele.figures;

public class RotationDecorator extends FigureDecorator {

    public RotationDecorator(FigureInterface decoratedFigure) {
        super(decoratedFigure);

        decoratedFigure.prev = this;
        this.sui = decoratedFigure;
        
        System.out.println("RotationDecorator created ( " + this + " ) : " + this.sui + " - " + this.prev);
    }

    @Override
    public void rotate() {
        int nbRotation = getShapes().length; // ou 4
        setCurrentRotation(getCurrentRotation() + 1);
        int newRotation = decoratedFigure.getCurrentRotation();
        setShape(getShapes()[newRotation % nbRotation]);
    }

}
