package main.modele.figures;

import main.modele.figures.SymmetryDecorator.SymmetryAxis;
import main.modele.figures.TranslationDecorator.Direction;

import java.awt.Color;
import java.awt.Point;
import java.awt.image.*;

/**
 * Représente un décorateur de figure.
 * Etend {@code FigureInterface} et permet de décorer une figure
 */
public abstract class FigureDecorator extends Figure {

    protected FigureInterface decoratedFigure;

    /**
     * Construit un objet FigureDecorator avec la figure décorée spécifiée.
     *
     * @param decoratedFigure la figure à décorer
     */
    protected FigureDecorator(FigureInterface decoratedFigure) {
        super(decoratedFigure.getShape());
        this.decoratedFigure = decoratedFigure;

    }

    @Override
    public void initFiguresCoordinates(int x, int y, int rotation) {
        decoratedFigure.initFiguresCoordinates(x, y, rotation);
    }

    @Override
    public boolean checkWin(FigureInterface winShape) {
        return decoratedFigure.checkWin(winShape);
    }

    @Override
    public boolean containsPoint(int localX, int localY, int w, int h, int lx, int ly) {
        return decoratedFigure.containsPoint(localX, localY, w, h, lx, ly);
    }

    /************************************************************************** */

    @Override
    public void move(Direction direction) {
        decoratedFigure.move(direction);
    }

    @Override
    public void rotate() {
        decoratedFigure.rotate();
    }

    @Override
    public void rotateInv() {
        decoratedFigure.rotateInv();
    }

    @Override
    public void reverseRotate() {
        decoratedFigure.reverseRotate();
    }

    @Override
    public void reverseRotateInv() {
        decoratedFigure.reverseRotateInv();
    }

    public void applySymmetry() {
        decoratedFigure.applySymmetry();
    }

    /* Getters Setters */

    @Override
    public int getBottomEdge() {
        return decoratedFigure.getBottomEdge();
    }

    @Override
    public int getLeftEdge() {
        return decoratedFigure.getLeftEdge();
    }

    @Override
    public int getRightEdge() {
        return decoratedFigure.getRightEdge();
    }

    @Override
    public Point getRotationCenter() {
        return decoratedFigure.getRotationCenter();
    }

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
    public Figure getFigureCopy() {
        return decoratedFigure.getFigureCopy();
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
    public int getX() {
        return decoratedFigure.getX();
    }

    @Override
    public int getY() {
        return decoratedFigure.getY();
    }

    @Override
    public BufferedImage getImg() {
        return decoratedFigure.getImg();
    }

    @Override
    public SymmetryAxis getSymmetryAxis(){
        return decoratedFigure.getSymmetryAxis();
    }

    @Override
    public void setImg(BufferedImage type) {
        decoratedFigure.setImg(type);
    }

    @Override
    public void setShape(int[][] shape) {
        decoratedFigure.setShape(shape);
    }

    @Override
    public void setColor(Color color) {
        decoratedFigure.setColor(color);
    }

    @Override
    public void setCurrentRotation(int currentRotation) {
        decoratedFigure.setCurrentRotation(currentRotation);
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
