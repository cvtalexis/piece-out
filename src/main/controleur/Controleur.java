package main.controleur;

import main.vue.*;
import main.modele.figures.*;
import main.modele.figures.TranslationDecorator.Direction;

/**
 * Classe qui gère les interactions utilisateur et met à jour le modèle en
 * conséquence
 */
public class Controleur {
    private GameScreen gameScreen;
    private GameArea gameArea;

    public Controleur(GameArea gameArea) {
        this.gameArea = gameArea;
        this.gameScreen = null;
    }


    public void move(Direction direction) {
        FigureInterface block = gameArea.getBlock();
        if (block == null) {
            return ;
        }

        switch(direction){
            case LEFT :
                if (checkLeft(block)){
                    block.move(Direction.LEFT);
                    gameArea.repaint();
                }
                break;

            case RIGHT : 
                if (checkRight(block)){
                    block.move(Direction.RIGHT);
                    gameArea.repaint();
                }
                break;
            case UP : 
                if (checkUp(block)){
                    block.move(Direction.UP);
                    gameArea.repaint();
                }
                break;
            case DOWN :
                if (checkDown(block)){
                    block.move(Direction.DOWN);
                    gameArea.repaint();
                }
                break;
        }

    }

    /**
     * Fait tourner la figure actuelle si possible.
     */
    public void rotateFigure(){
        FigureInterface block = gameArea.getBlock();
        if (block == null) {
            return;
        }
        block.rotate();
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


    /**
     * Vérifie si la figure dans le puzzle peut bouger vers la droite
     * 
     * @param figure figure à vérifier.
     * @return true si oui, false sinon.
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
                    if (gameArea.getBack()[y][x] != null) {
                        return false;
                    }
                    break;
                }
            }
        }
        return true;
    }

    /**
     * Vérifie si la figure dans le puzzle peut bouger vers la gauche
     * 
     * @param figure figure à vérifier.
     * @return true si oui, false sinon.
     */
    private boolean checkLeft(FigureInterface block) {
        if (block.getLeftEdge() == 0) {
            return false;
        }

        int[][] shape = block.getShape();
        int h = block.getHeigth();
        int w = block.getWidth();

        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                if (shape[row][col] != 0) {
                    int x = block.getX() + col - 1;
                    int y = block.getY() + row;
                    if (y < 0) {
                        break;
                    }
                    if (gameArea.getBack()[y][x] != null) {
                        return false;
                    }
                    break;
                }
            }
        }
        return true;

    }

    /**
     * Vérifie si la figure dans le puzzle peut bouger vers le bas
     * 
     * @param figure figure à vérifier.
     * @return true si oui, false sinon.
     */
    private boolean checkDown(FigureInterface block) {
        if (block.getBottomEdge() == gameArea.getGridRows()) {
            return false;
        }

        int[][] shape = block.getShape();
        int h = block.getHeigth();
        int w = block.getWidth();

        for (int col = 0; col < w; col++) {
            for (int row = h - 1; row >= 0; row--) {
                if (shape[row][col] != 0) {
                    int x = block.getX() + col;
                    int y = block.getY() + row + 1;
                    if (y < 0) {
                        break;
                    }
                    if (gameArea.getBack()[y][x] != null) {
                        return false;
                    }
                    break;
                }
            }
        }
        return true;
    }

    /**
     * Vérifie si la figure dans le puzzle peut bouger vers le haut
     * 
     * @param figure figure à vérifier.
     * @return true si oui, false sinon.
     */
    private boolean checkUp(FigureInterface block) {
        if (block.getTopEdge() == 0) {
            return false;
        }
        int[][] shape = block.getShape();
        int h = block.getHeigth();
        int w = block.getWidth();

        for (int col = 0; col < w; col++) {
            for (int row = 0; row < h; row++) {
                if (shape[row][col] != 0) {
                    int x = block.getX() + col;
                    int y = block.getY() + row - 1;
                    if (y < 0) {
                        break;
                    }
                    if (gameArea.getBack()[y][x] != null) {
                        return false;
                    }
                    break;
                }
            }
        }
        return true;
    }

}