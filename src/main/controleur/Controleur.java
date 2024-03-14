package main.controleur;

import main.vue.*;
import main.modele.figures.*;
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
        switch (direction) {
            case LEFT:
                if (checkLeft(figure)) {
                    figure.move(Direction.LEFT);
                    gameArea.repaint();
                }
                break;

            case RIGHT:
                if (checkRight(figure)) {
                    figure.move(Direction.RIGHT);
                    gameArea.repaint();
                }
                break;
            case UP:
                if (checkUp(figure)) {
                    figure.move(Direction.UP);
                    gameArea.repaint();
                }
                break;
            case DOWN:
                if (checkDown(figure)) {
                    figure.move(Direction.DOWN);
                    gameArea.repaint();
                }
                break;
        }
    }

    /**
     * Fait tourner la figure actuelle si possible.
     */
    public void rotateFigure() {
        FigureInterface figure = gameArea.getBlock();
        if (figure == null) {
            return;
        }
        figure.rotate();
        gameArea.repaint();

        changeDirectionWithRotation(figure);

        if (figure.getLeftEdge() < 0) {
            figure.setX(0);
        }
        if (figure.getRightEdge() >= gameArea.getGridColumns()) {
            figure.setX(gameArea.getGridColumns() - figure.getWidth());
        }
        if (figure.getBottomEdge() >= gameArea.getGridRows()) {
            figure.setY(gameArea.getGridRows() - figure.getHeigth());
        }
    }

    /**
     * Change les translations de la figure, après la rotation.
     * 
     * @param block le bloc dont la direction doit être modifiée
     */
    private void changeDirectionWithRotation(FigureInterface figure) {
        while (figure.getSui() != null) {
            figure = figure.getSui();
        }
        while (figure.getPrev() != null) {
            figure = figure.getPrev();
            if (figure instanceof TranslationDecorator) {
                TranslationDecorator td = (TranslationDecorator) figure;
                switch (td.getDirection()) {
                    case LEFT:
                        td.setDirection(Direction.UP);
                        break;
                    case RIGHT:
                        td.setDirection(Direction.DOWN);
                        break;
                    case UP:
                        td.setDirection(Direction.RIGHT);
                        break;
                    case DOWN:
                        td.setDirection(Direction.LEFT);
                        break;
                }
            }
        }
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