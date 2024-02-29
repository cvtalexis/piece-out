package main.controleur;

import main.vue.*;
import main.modele.figures.*;
import main.modele.figures.TranslationDecorator.*;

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







    /*************************************************** */

    /**
     * Déplace la figure actuelle vers la droite si possible.
     */
    public void moveFigureRight() {
        FigureInterface block = gameArea.getBlock();
        if (block != null && check("right", block)) {
            block.action(0, 0);
        }
    }

    /**
     * Déplace la figure actuelle vers la gauche si possible.
     */
    public void moveFigureLeft() {
        FigureInterface block = gameArea.getBlock();
        if (block != null && check("left", block)) {
            block.action(0, 0);
        }
    }

    /**
     * Déplace la figure actuelle vers le bas si possible.
     */
    public void moveFigureDown() {
        FigureInterface block = gameArea.getBlock();
       if (block != null && check("down", block)) {
            block.action(0, 0);
        }
    }

    /**
     * Déplace la figure actuelle vers le haut si possible.
     */
    public void moveFigureUP() {
        FigureInterface block = gameArea.getBlock();
        if (block != null && check("up", block)) {
            block.action(0, 0);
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


    private boolean check(String direction, FigureInterface block) {
        switch (direction) {
            case "left":
                return checkLeft(block);
            case "right":
                return checkRight(block);
            case "down":
                return checkDown(block);
            case "up":
                return checkUp(block);
            default:
                return false;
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