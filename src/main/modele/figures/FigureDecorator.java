package main.modele.figures;

import main.modele.figures.TranslationDecorator.Direction;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

/**
 * Classe abstraite représentant un décorateur de figure.
 * Cette classe étend {@code FigureInterface} et permet de décorer une figure en
 * ajoutant des fonctionnalités supplémentaires.
 */
public abstract class FigureDecorator extends FigureInterface {

    protected FigureInterface decoratedFigure;

    /**
     * Constructeur de {@code FigureDecorator}.
     * Construit un objet FigureDecorator avec la figure décorée spécifiée.
     *
     * @param decoratedFigure la figure à décorer
     */
    protected FigureDecorator(FigureInterface decoratedFigure) {
        this.decoratedFigure = decoratedFigure;

    }

    @Override
    public void spawn(int gridWidth,int gridHeigth,  ArrayList<FigureInterface> blocks) {
        decoratedFigure.spawn(gridWidth,gridHeigth, blocks);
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
    public void reverseRotate(){
        decoratedFigure.reverseRotate();
    }

    public void applySymmetry(){
        decoratedFigure.applySymmetry();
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
    public Point getRotationCenter(){
        return decoratedFigure.getRotationCenter();
    }

    @Override
    public Color getColor() {
        return decoratedFigure.getColor();
    }

    @Override
    public void setColor(Color color) {
        decoratedFigure.setColor(color);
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

    @Override
    public Figure getFigureCopy(){
        return decoratedFigure.getFigureCopy();
    }

}
