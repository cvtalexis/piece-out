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
            TranslationDecorator td = FigureInterface.convertIntoTranslationDecorator(figure);
            if (td != null) {
                Direction.directionAfterRotation(td.getDirection(), td);
            }

        }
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