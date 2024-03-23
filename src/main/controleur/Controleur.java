package main.controleur;

import main.vue.*;

import javax.swing.undo.AbstractUndoableEdit;
import javax.swing.undo.UndoManager;

import main.modele.figures.*;
import main.modele.figures.SymmetryDecorator.SymmetryAxis;
import main.modele.figures.TranslationDecorator.Direction;

/**
 * La classe {@code Controleur} représente le contrôleur du jeu.
 * 
 * Elle est responsable de la gestion des interactions entre la vue et le
 * modèle.
 */
public class Controleur {
    private GameScreen gameScreen;
    private GameArea gameArea;
    private UndoManager undoManager = new UndoManager();

    private class StateEdit extends AbstractUndoableEdit{
        private FigureInterface figure;
        private FigureInterface oldFigure;
        private FigureInterface newFigure;

        public StateEdit(FigureInterface figure, FigureInterface oldFigure){
            this.figure = figure;
            this.oldFigure = oldFigure;
            this.newFigure = figure.getFigureCopy();
        }

        @Override
        public void undo(){
            super.undo();
            setFigure(figure, oldFigure);
        }

        @Override
        public void redo(){
            super.redo();
            setFigure(figure, newFigure);
        }

        private void setFigure(FigureInterface figure1, FigureInterface figure2){
            figure1.setShape(figure2.getShape());
            figure1.setX(figure2.getX());
            figure1.setY(figure2.getY());
            gameArea.repaint();
        }

    }

    /**
     * Crée une nouvelle instance de la classe {@code Controleur}.
     * 
     * @param gameArea l'objet GameArea associé au contrôleur
     */
    public Controleur(GameArea gameArea) {
        this.gameArea = gameArea;
        this.gameScreen = null;
    }

    /**
     * Déplace le bloc actuel dans la direction spécifiée.
     * 
     * @param direction la direction dans laquelle déplacer le bloc
     */
    public void move(Direction direction) {
        FigureInterface figure = gameArea.getBlock();
        if (figure == null) {
            return;
        }
        FigureInterface figureBeforeMove = figure.getFigureCopy();
        int dx = 0, dy = 0;
        switch (direction) {
            case LEFT:
                dx = -1;
                break;
            case RIGHT:
                dx = 1;
                break;
            case DOWN:
                dy = 1;
                break;
            case UP:
                dy = -1;
                break;
        }

        if (!checkCollision(figure, dx, dy)) {
            figure.move(direction);
            undoManager.addEdit(new StateEdit(figure, figureBeforeMove));
            gameArea.repaint();
        }
    }

    private boolean checkCollision(FigureInterface figure, int dx, int dy) {
        int[][] shape = figure.getShape();
        int h = figure.getHeigth();
        int w = figure.getWidth();
        int x, y;

        // Parcourir chaque cellule de la figure
        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                // Vérifier seulement les cellules occupées par la figure
                if (shape[row][col] != 0) {
                    // Calculer les nouvelles coordonnées x et y de la cellule
                    x = figure.getX() + col + dx;
                    y = figure.getY() + row + dy;

                    // Vérifier si la nouvelle position dépasse les bords de la zone de jeu
                    if (x < 0 || x >= gameArea.getGridColumns() || y < 0 || y >= gameArea.getGridRows()) {
                        return true; // Collision avec les bords de la zone de jeu
                    }

                    // Vérifier s'il y a collision avec d'autres figures dans la zone de jeu
                    if (collisionDetected(figure, x, y)) {
                        return true; // Collision détectée
                    }
                }
            }
        }
        return false; // Aucune collision détectée
    }


    public void undo(){
        if(undoManager.canUndo()) undoManager.undo();
    }

    public void redo(){
        if(undoManager.canRedo()) undoManager.redo();
    }

    public void symmetryFigure() {
        FigureInterface block = gameArea.getBlock();
        if (block == null) {
            return;
        }
        FigureInterface blockBeforeSymmetry = block.getFigureCopy();
        if(checkSymmetry(block)){
            block.applySymmetry();
            undoManager.addEdit(new StateEdit(block, blockBeforeSymmetry));
            gameArea.repaint();
        }
    }

    /**
     * Fait tourner la figure actuelle si possible.
     */
    public void rotateFigure() {
        FigureInterface block = gameArea.getBlock();
        if (block == null) {
            return;
        }
        FigureInterface blockBeforeRotation = block.getFigureCopy();
        if(checkRotation(block)){
            block.rotate();
            undoManager.addEdit(new StateEdit(block, blockBeforeRotation));
            gameArea.repaint();
        }
        // traiter toute la décoration, en remontant au block de base
        // ensuite changer l'argument direction (LEFT -> UP et RIGHT -> DOWN)
        if (block.getLeftEdge() < 0) {
            block.setX(0);
        }
        if (block.getRightEdge() >= gameArea.getGridColumns()) {
            block.setX(gameArea.getGridColumns() - block.getWidth());
        }
        if (block.getBottomEdge() >= gameArea.getGridRows()) {
            block.setY(gameArea.getGridRows() - block.getHeigth());
        }
    }

    private boolean checkSymmetry(FigureInterface figure) {
        figure.applySymmetry();
    
        for (int row = 0; row < figure.getShape().length; row++) {
            for (int col = 0; col < figure.getShape()[row].length; col++) {
                if (figure.getShape()[row][col] == 1) {
                    int x = figure.getX() + col;
                    int y = figure.getY() + row;
    
                    if(collisionDetected(figure, x, y)){
                        figure.applySymmetry();
                        return false;
                    }
                }
            }
        }
    
        figure.applySymmetry();
        return true;
    }

    private boolean checkRotation(FigureInterface figure) {
        figure.rotate();
    
        for (int row = 0; row < figure.getShape().length; row++) {
            for (int col = 0; col < figure.getShape()[row].length; col++) {
                if (figure.getShape()[row][col] == 1) {
                    int x = figure.getX() + col;
                    int y = figure.getY() + row;
    
                    if(collisionDetected(figure, x, y)){
                        figure.reverseRotate();
                        return false;
                    }
                }
            }
        }
    
        figure.reverseRotate();
        return true;
    }
    
    private boolean collisionDetected(FigureInterface figure, int x, int y) {
        for (FigureInterface figure2 : gameArea.getBlocks()) {
            if (figure != figure2) {

                int[][] shape2 = figure2.getShape();
                int h2 = figure2.getHeigth();
                int w2 = figure2.getWidth();

                for (int row2 = 0; row2 < h2; row2++) {
                    for (int col2 = 0; col2 < w2; col2++) {
                        if (shape2[row2][col2] != 0) {
                            int x2 = figure2.getX() + col2;
                            int y2 = figure2.getY() + row2;
                            if ((x2 == x && y2 == y)) {
                                return true;
                            }
                        }

                    }

                }
            }
        }
        return false;

    }



}