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

    private class MoveEdit extends AbstractUndoableEdit{
        private FigureInterface figure;
        private Direction direction;
        private SymmetryAxis axis;

        public MoveEdit(FigureInterface figure, Direction direction, SymmetryAxis axis){
            this.figure = figure;
            this.direction = direction;
            this.axis = axis;
        }

        @Override
        public void undo(){
            super.undo();
            if(axis != null){
                figure.applySymmetry();
                return;
            }
            switch(direction){
                case LEFT:
                    figure.move(Direction.RIGHT);
                    gameArea.repaint();
                    break;
                case RIGHT:
                    figure.move(Direction.LEFT);
                    gameArea.repaint();
                    break;
                case UP:
                    figure.move(Direction.DOWN);
                    gameArea.repaint();
                    break;
                case DOWN:
                    figure.move(Direction.UP);
                    gameArea.repaint();
                    break;
                case null:
                    // pour la rotation
                    figure.reverseRotate();
                    gameArea.repaint();
                    break;
            }
        }

        @Override
        public void redo(){
            super.redo();
            if(axis != null){
                figure.applySymmetry();
                return;
            }
            switch(direction){
                case LEFT:
                    figure.move(Direction.LEFT);
                    gameArea.repaint();
                    break;
                case RIGHT:
                    figure.move(Direction.RIGHT);
                    gameArea.repaint();
                    break;
                case UP:
                    figure.move(Direction.UP);
                    gameArea.repaint();
                    break;
                case DOWN:
                    figure.move(Direction.DOWN);
                    gameArea.repaint();
                    break;
                case null:
                    // pour la rotation
                    figure.rotate();
                    gameArea.repaint();
                    break;
            }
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
        FigureInterface block = gameArea.getBlock();
        if (block == null) {
            return;
        }
        switch (direction) {
            case LEFT:
                if (checkLeft(block)) {
                    block.move(Direction.LEFT);
                    undoManager.addEdit(new MoveEdit(block, Direction.LEFT, null));
                    gameArea.repaint();
                }
                break;

            case RIGHT:
                if (checkRight(block)) {
                    block.move(Direction.RIGHT);
                    undoManager.addEdit(new MoveEdit(block, Direction.RIGHT, null));
                    gameArea.repaint();
                }
                break;
            case UP:
                if (checkUp(block)) {
                    block.move(Direction.UP);
                    undoManager.addEdit(new MoveEdit(block, Direction.UP, null));
                    gameArea.repaint();
                }
                break;
            case DOWN:
                if (checkDown(block)) {
                    block.move(Direction.DOWN);
                    undoManager.addEdit(new MoveEdit(block, Direction.DOWN, null));
                    gameArea.repaint();
                }
                break;
        }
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
        if(checkSymmetry(block)){
            block.applySymmetry();
            undoManager.addEdit(new MoveEdit(block, null, SymmetryAxis.VERTICAL));
            gameArea.repaint();
        }
    }

    private boolean checkSymmetry(FigureInterface figure) {
        figure.applySymmetry();
    
        for (int row = 0; row < figure.getShape().length; row++) {
            for (int col = 0; col < figure.getShape()[row].length; col++) {
                if (figure.getShape()[row][col] == 1) {
                    int x = figure.getX() + col;
                    int y = figure.getY() + row;
    
                    for (FigureInterface figure2 : gameArea.getBlocks()) {
                        if (figure != figure2 && figureIntersects(figure, figure2, x, y)) {
                            figure.applySymmetry();
                            return false;
                        }
                    }
                }
            }
        }
    
        figure.applySymmetry();
        return true;
    }

    /**
     * Fait tourner la figure actuelle si possible.
     */
    public void rotateFigure() {
        FigureInterface block = gameArea.getBlock();
        if (block == null) {
            return;
        }
        if(checkRotation(block)){
            block.rotate();
            undoManager.addEdit(new MoveEdit(block, null, null));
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

    private boolean checkRotation(FigureInterface figure) {
        figure.rotate();
    
        for (int row = 0; row < figure.getShape().length; row++) {
            for (int col = 0; col < figure.getShape()[row].length; col++) {
                if (figure.getShape()[row][col] == 1) {
                    int x = figure.getX() + col;
                    int y = figure.getY() + row;
    
                    for (FigureInterface figure2 : gameArea.getBlocks()) {
                        if (figure != figure2 && figureIntersects(figure, figure2, x, y)) {
                            figure.reverseRotate();
                            return false;
                        }
                    }
                }
            }
        }
    
        figure.reverseRotate();
        return true;
    }
    
    private boolean figureIntersects(FigureInterface figure1, FigureInterface figure2, int x, int y) {
        int[][] shape2 = figure2.getShape();
    
        for (int row2 = 0; row2 < shape2.length; row2++) {
            for (int col2 = 0; col2 < shape2[row2].length; col2++) {
                if (shape2[row2][col2] != 0) {
                    int x2 = figure2.getX() + col2;
                    int y2 = figure2.getY() + row2;
    
                    if (x == x2 && y == y2) {
                        System.out.println("Intersection detected");
                        return true;
                    }
                }
            }
        }
    
        return false;
    }

    /**
     * Vérifie si une figure donnée peut se déplacer vers la droite sans entrer en
     * collision avec d'autres figures ou atteindre le bord droit de la zone de jeu.
     * 
     * @param figure La figure à vérifier.
     * @return true si la figure peut se déplacer vers la droite, false sinon.
     */
    private boolean checkRight(FigureInterface figure) {
        if (figure.getRightEdge() == gameArea.getGridColumns()) {
            return false;
        }

        int[][] shape = figure.getShape();
        int h = figure.getHeigth();
        int w = figure.getWidth();

        for (int row = 0; row < h; row++) {
            for (int col = w - 1; col >= 0; col--) {
                if (shape[row][col] != 0) {
                    int x = figure.getX() + col + 1;
                    int y = figure.getY() + row;
                    if (y < 0) {
                        break;
                    }

                    /*
                     * En parcourant toutes les figures,
                     * vérifier si le côté gauche d'une figure est en colission
                     * avec le coté droit de la figure qu'on déplace
                     */
                    for (FigureInterface figure2 : gameArea.getBlocks()) {
                        if (figure != figure2) {

                            int[][] shape2 = figure2.getShape();
                            int h2 = figure2.getHeigth();
                            int w2 = figure2.getWidth();

                            for (int row2 = 0; row2 < h2; row2++) {
                                for (int col2 = 0; col2 < w2; col2++) {
                                    if (shape2[row2][col2] != 0) {
                                        int x2 = figure2.getX() + col2 - 1;
                                        int y2 = figure2.getY() + row2;
                                        if ((x2 == x - 1 && y2 == y) || (x2 + 1 == x && y2 == y)) {
                                            return false;
                                        }
                                    }

                                }

                            }
                        }
                    }

                }
            }
        }
        return true;
    }

    /**
     * Vérifie si une figure peut se déplacer vers la gauche sans entrer en
     * collision
     * avec d'autres figures
     * ou atteindre le bord gauche de la zone de jeu.
     * 
     * @param figure figure à vérifier
     * @return true si la figure peut se déplacer vers la gauche, false sinon
     */
    private boolean checkLeft(FigureInterface figure) {
        if (figure.getLeftEdge() == 0) {
            return false;
        }

        int[][] shape = figure.getShape();
        int h = figure.getHeigth();
        int w = figure.getWidth();

        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                if (shape[row][col] != 0) {
                    int x = figure.getX() + col - 1;
                    int y = figure.getY() + row;
                    if (y < 0) {
                        break;
                    }

                    /*
                     * En parcourant toutes les figures,
                     * vérifier si le côté droit d'une figure est en colission
                     * avec le coté gauche de la figure qu'on déplace
                     */
                    for (FigureInterface figure2 : gameArea.getBlocks()) {
                        if (figure2 != figure) {

                            int[][] shape2 = figure2.getShape();
                            int h2 = figure2.getHeigth();
                            int w2 = figure2.getWidth();

                            for (int row2 = 0; row2 < h2; row2++) {
                                for (int col2 = w2 - 1; col2 >= 0; col2--) {
                                    if (shape2[row2][col2] != 0) {
                                        int x2 = figure2.getX() + col2 + 1;
                                        int y2 = figure2.getY() + row2;

                                        if ((x2 - 1 == x && y2 == y) || (x2 == x + 1 && y2 == y)) {
                                            return false;

                                        }
                                    }

                                }
                            }
                        }
                    }
                }
            }
        }
        return true;

    }

    /**
     * Vérifie si la figure peut descendre sans entrer en collision avec d'autres
     * figures,
     * ou atteindre le bord bas de la zone de jeu.
     * 
     * @param figure la figure à vérifier
     * @return true si la figure peut se déplacer vers le bas, false sinon
     */
    private boolean checkDown(FigureInterface figure) {
        if (figure.getBottomEdge() == gameArea.getGridRows()) {
            return false;
        }

        int[][] shape = figure.getShape();
        int h = figure.getHeigth();
        int w = figure.getWidth();

        for (int col = 0; col < w; col++) {
            for (int row = h - 1; row >= 0; row--) {
                if (shape[row][col] != 0) {
                    int x = figure.getX() + col;
                    int y = figure.getY() + row + 1;
                    if (y < 0) {
                        break;
                    }

                    /*
                     * En parcourant toutes les figures,
                     * vérifier si le côté haut d'une figure est en colission
                     * avec le coté bas de la figure qu'on déplace
                     */
                    for (FigureInterface figure2 : gameArea.getBlocks()) {
                        if (figure2 != figure) {

                            int[][] shape2 = figure2.getShape();
                            int h2 = figure2.getHeigth();
                            int w2 = figure2.getWidth();

                            for (int col2 = 0; col2 < w2; col2++) {
                                for (int row2 = 0; row2 < h2; row2++) {
                                    if (shape2[row2][col2] != 0) {
                                        int x2 = figure2.getX() + col2;
                                        int y2 = figure2.getY() + row2 - 1;
                                        if ((x == x2 && y == y2 + 1) || (x == x2 && y - 1 == y2)) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /**
     * Vérifie si une figure peut se déplacer vers le haut sans entrer en collision
     * avec d'autres figure
     * ou atteindre le bord haut de la zone de jeu.
     * 
     * @param figure La figure à vérifier.
     * @return true si la figure peut se déplacer vers le haut, false sinon.
     */
    private boolean checkUp(FigureInterface figure) {
        if (figure.getTopEdge() == 0) {
            return false;
        }
        int[][] shape = figure.getShape();
        int h = figure.getHeigth();
        int w = figure.getWidth();

        for (int col = 0; col < w; col++) {
            for (int row = 0; row < h; row++) {
                if (shape[row][col] != 0) {
                    int x = figure.getX() + col;
                    int y = figure.getY() + row - 1;
                    if (y < 0) {
                        break;
                    }

                    /*
                     * En parcourant toutes les figures,
                     * vérifier si le côté bas d'une figure est en colission
                     * avec le coté haut de la figure qu'on déplace
                     */
                    for (FigureInterface figure2 : gameArea.getBlocks()) {
                        if (figure != figure2) {

                            int[][] shape2 = figure2.getShape();
                            int h2 = figure2.getHeigth();
                            int w2 = figure2.getWidth();

                            for (int col2 = 0; col2 < w2; col2++) {
                                for (int row2 = h2 - 1; row2 >= 0; row2--) {
                                    if (shape2[row2][col2] != 0) {
                                        int x2 = figure2.getX() + col2;
                                        int y2 = figure2.getY() + row2 + 1;

                                        if ((x2 == x && y2 - 1 == y) || (x2 == x && y2 == y + 1)) {
                                            return false;
                                        }

                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

}