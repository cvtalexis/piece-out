package main.modele.figures;

import java.awt.Color;

/**
 * {@code FigureDecorator} est une implémentation de l'interface
 * {@code FigureInterface}
 * qui agit comme un décorateur pour d'autres figures.
 * Il fournit des fonctionnalités supplémentaires à la figure décorée
 * en transmettant les appels de méthode à la figure décorée.
 */
public abstract class FigureDecorator implements FigureInterface {

    protected FigureInterface decoratedFigure;

    /**
     * Constructeur de {@code FigureDecorator} .
     * Constructs a FigureDecorator object with the specified decorated figure.
     *
     * @param decoratedFigure figure à décorer
     */
    protected FigureDecorator(FigureInterface decoratedFigure) {
        this.decoratedFigure = decoratedFigure;
    }


    
    @Override
    public void spawn(int gridWidth) {
        decoratedFigure.spawn(gridWidth);
    }

    @Override
    public void test() {
        decoratedFigure.test();
    }




    /************************************************************************** */

    @Override
    public void move(int x, int y, TranslationDecorator.Direction direction) {
        decoratedFigure.move(x, y, direction);
    }

    @Override
    public void moveUp() {
        decoratedFigure.moveUp();
    }

    @Override
    public void moveDown() {
        decoratedFigure.moveDown();
    }

    @Override
    public void moveRight() {
        decoratedFigure.moveRight();
    }

    @Override
    public void moveLeft() {
        decoratedFigure.moveLeft();
    }

    @Override
    public void rotate() {
        decoratedFigure.rotate();
    }

    /* Vérification des Bords */

    @Override
    public int getBottomEdge() {
        return decoratedFigure.getBottomEdge();
    }

    @Override
    public int getTopEdge() {
        return decoratedFigure.getTopEdge();
    }

    @Override
    public int getLeftEdge() {
        return decoratedFigure.getLeftEdge();
    }

    @Override
    public int getRightEdge() {
        return decoratedFigure.getRightEdge();
    }

    /* Getters Setters */

    @Override
    public Color getColor() {
        return decoratedFigure.getColor();
    }

    @Override
    public int getHeigth() {
        return decoratedFigure.getHeigth();
    }

    @Override
    public int[][] getShape() {
        return decoratedFigure.getShape();
    }

    @Override
    public int getCurrentRotation() {
        return decoratedFigure.getCurrentRotation();
    }

    @Override
    public void setCurrentRotation(int currentRotation) {
        decoratedFigure.setCurrentRotation(currentRotation); 
    }

    @Override
    public int[][][] getShapes() {
        return decoratedFigure.getShapes();
    }

    @Override
    public int getWidth() {
        return decoratedFigure.getWidth();
    }

    @Override
    public void setShape(int[][] shape) {
        decoratedFigure.setShape(shape);
        
    }
    

    @Override
    public int getX() {
        return decoratedFigure.getX();
    }

    @Override
    public int getY() {
        return decoratedFigure.getY();
    }

    @Override
    public void setX(int x) {
        decoratedFigure.setX(x);
    }

    @Override
    public void setY(int y) {
        decoratedFigure.setY(y);
    }

    

    

    

}
