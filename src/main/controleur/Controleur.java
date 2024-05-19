package main.controleur;

import main.vue.scenes.*;
import main.modele.figures.*;
import main.modele.figures.TranslationDecorator.Direction;
import main.modele.figures.SymmetryDecorator.SymmetryAxis;
import main.vue.utils.SoundPlayer;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.*;
import javax.swing.undo.UndoManager;
import javax.swing.Timer;
import javax.swing.undo.AbstractUndoableEdit;

/**
 * Représente le contrôleur du jeu.
 * Responsable de la gestion des interactions entre la vue et le modèle.
 */
public class Controleur {
    private Puzzle puzzle;
    private UndoManager undoManager = new UndoManager();

    /**
     * Crée une nouvelle instance de la classe {@code Controleur}.
     * 
     * @param puzzle l'objet Puzzle à qui est associé le contrôleur
     */
    public Controleur(Puzzle puzzle) {
        this.puzzle = puzzle;
    }

    /** DEPLACEMENT **/

    /**
     * Déplace la figure actuel dans la direction spécifiée.
     * 
     * @param direction la direction dans laquelle déplacer le bloc
     */
    public void move(Direction direction) {
        FigureInterface figure = puzzle.getBlock();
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
            SoundPlayer.playAudio("move.wav");

            puzzle.getGame().getGameScreen().repaint();
            SoundPlayer.playAudio("move.wav");
            puzzle.addMove();
            undoManager.addEdit(new StateEdit(figure, figureBeforeMove));

            if (figure.checkWin(puzzle.getWinShape())) {
                animatePuzzleCompletion(figure);
                puzzle.setCompleted(true);
            }
        }
    }

    /**
     * 
     * Vérifie s'il y a une collision entre la figure spécifiée et les autres
     * éléments du puzzle lorsqu'elle est déplacée selon les décalages spécifiés.
     * 
     * @param figure La figure à vérifier pour collision.
     * @param dx     Le décalage horizontal pour déplacer la figure.
     * @param dy     Le décalage vertical pour déplacer la figure.
     * @return true s'il y a une collision, sinon false.
     */
    private boolean checkCollision(FigureInterface figure, int dx, int dy) {
        int[][] shape = figure.getShape();
        int h = figure.getHeigth();
        int w = figure.getWidth();
        int x, y;
        int[][] p = puzzle.getPuzzleTab();

        // Parcourir chaque cellule de la figure
        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {
                // Vérifier seulement les cellules occupées par la figure
                if (shape[row][col] != 0) {
                    // Calculer les nouvelles coordonnées x et y de la cellule
                    x = figure.getX() + col + dx;
                    y = figure.getY() + row + dy;

                    if (y < 0 || y >= p.length || x < 0 || x >= p[0].length) {
                        return true;
                    }
                    // Vérifier s'il y a collision avec les bords de la zone de jeu
                    if (p[y][x] != 1 && p[y][x] != -1) {
                        return true; // Collision avec les bords de la zone de jeu
                    }

                    // Vérifier si la nouvelle position dépasse les bords de la zone de jeu
                    if (x < 0 || x >= puzzle.getGridColumns() || y < 0 || y >= puzzle.getGridRows()) {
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
     * Vérifie si une collision est détectée entre la figure donnée et les
     * coordonnées spécifiées.
     *
     * @param figure La figure à vérifier pour la collision.
     * @param x      La coordonnée x à vérifier pour la collision.
     * @param y      La coordonnée y à vérifier pour la collision.
     * @return true si une collision est détectée, false sinon.
     */
    private boolean collisionDetected(FigureInterface figure, int x, int y) {
        for (FigureInterface figure2 : puzzle.getBlocks()) {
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

    /** ROTATION **/

    /**
     * Fait tourner la figure actuelle si possible.
     */
    public void rotateFigure(int i) {
        FigureInterface figure = puzzle.getBlock();
        if (figure == null || !canRotate(figure)) {
            return;
        }
        FigureInterface figureBeforeRotation = figure.getFigureCopy();

        int theme = puzzle.getGame().getAccount().getTheme();
        if (!checkRotationCollision(figure, i)) {
            if (i == 1) {
                figure.rotate();
                SoundPlayer.playAudio("rotate.wav");
                puzzle.addMove();
                puzzle.getGame().getGameScreen().repaint();
                if (theme != 2) {
                    BufferedImage img = figure.getImg();
                    img = ImageManager.rotateImg(img, 90);
                    figure.setImg(img);
                }
            } else {
                figure.rotateInv();
                SoundPlayer.playAudio("move.wav");
                puzzle.addMove();
                puzzle.getGame().getGameScreen().repaint();
                if (theme != 2) {
                    BufferedImage img = figure.getImg();
                    img = ImageManager.rotateImg(img, 270);
                    figure.setImg(img);
                }
            }
            centerRotation(figure, figureBeforeRotation);
            undoManager.addEdit(new StateEdit(figure, figureBeforeRotation));
            changeDirectionWithRotation(figure);
            changeSymmetryAxisWithRotation(figure);
            animateFigureSelection(figure);

            if (figure.checkWin(puzzle.getWinShape())) {
                animatePuzzleCompletion(figure);
                puzzle.setCompleted(true);

            }
        } else{
            animateInvalidMove(figure);
            SoundPlayer.playAudio("nomove.wav");
        }

        // correction des bords sortants du puzzle
        correctFigureEdges(figure);
    }

    private boolean checkRotationCollision(FigureInterface figure, int i) {
        FigureInterface oldFigure = figure.getFigureCopy();
        if (i == 1) {
            figure.rotate();
        } else {
            figure.rotateInv();
        }
        centerRotation(figure, oldFigure);

        if (checkCollision(figure, 0, 0)) {
            if (i == 1) {
                figure.reverseRotate();
            } else {
                figure.reverseRotateInv();
            }
            figure.setX(oldFigure.getX());
            figure.setY(oldFigure.getY());
            return true;
        }

        if (i == 1) {
            figure.reverseRotate();
        } else {
            figure.reverseRotateInv();
        }
        figure.setX(oldFigure.getX());
        figure.setY(oldFigure.getY());
        return false;
    }

    private void correctFigureEdges(FigureInterface figure) {
        int leftEdge = figure.getLeftEdge();
        int rightEdge = figure.getRightEdge();
        int bottomEdge = figure.getBottomEdge();

        if (leftEdge < 0) {
            figure.setX(0);
        }
        if (rightEdge >= puzzle.getGridColumns()) {
            figure.setX(puzzle.getGridColumns() - figure.getWidth());
        }
        if (bottomEdge > puzzle.getGridRows()) {
            figure.setY(puzzle.getGridRows() - figure.getHeigth());
        }
    }

    /**
     * Change les translations de la figure, après la rotation.
     * 
     * @param /*block bloc dont la direction doit être modifiée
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

    private void changeSymmetryAxisWithRotation(FigureInterface figure) {
        while (figure.getSui() != null) {
            figure = figure.getSui();
        }
        while (figure.getPrev() != null) {
            figure = figure.getPrev();
            SymmetryDecorator td = FigureInterface.convertIntoSymmetryDecorator(figure);
            if (td != null) {
                SymmetryAxis.symmetryAxisAfterRotation(td.getSymmetryAxis(), td);
            }

        }
    }

    private void centerRotation(FigureInterface figure, FigureInterface oldFigure) {
        if (figure.getRotationCenter() != null) {
            Point oldRotationCenter = oldFigure.getRotationCenter();
            Point newRotationCenter = figure.getRotationCenter();
            int dx = oldRotationCenter.x - newRotationCenter.x;
            int dy = oldRotationCenter.y - newRotationCenter.y;
            int newX = figure.getX() + dx;
            int newY = figure.getY() + dy;
            figure.setX(newX);
            figure.setY(newY);
        }
    }

    private boolean canRotate(FigureInterface figure) {
        while (figure.getSui() != null) {
            figure = figure.getSui();
        }
        while (figure.getPrev() != null) {
            figure = figure.getPrev();
            RotationDecorator td = FigureInterface.convertIntoRotationDecorator(figure);
            if (td != null) {
                return true;
            }
        }
        return false;
    }

    /** SYMETRIE **/

    public void symmetryFigure() {
        FigureInterface figure = puzzle.getBlock();
        if (figure == null || !canSymmetry(figure)) {
            return;
        }
        FigureInterface figureBeforeSymmetry = figure.getFigureCopy();
        if (!checkSymmetryCollision(figure)) {
            figure.applySymmetry();
            SoundPlayer.playAudio("rotate.wav");
            puzzle.addMove();
            puzzle.getGame().getGameScreen().repaint();
            int theme = puzzle.getGame().getAccount().getTheme();

            if (theme != 2) {
                BufferedImage img = figure.getImg();
                if (figure.getSymmetryAxis() == SymmetryAxis.HORIZONTAL) {
                    img = ImageManager.symmetryImg(img, SymmetryAxis.HORIZONTAL);
                } else {
                    img = ImageManager.symmetryImg(img, SymmetryAxis.VERTICAL);
                }
                figure.setImg(img);
            }
            centerSymmetry(figure);
            undoManager.addEdit(new StateEdit(figure, figureBeforeSymmetry));
            animateFigureSelection(figure);

            if (figure.checkWin(puzzle.getWinShape())) {
                //figure.setColor(Color.green);
                animatePuzzleCompletion(figure);
                puzzle.setCompleted(true);
    
            }
        }else{
            animateInvalidMove(figure);
            SoundPlayer.playAudio("nomove.wav");
        }
    }

    private boolean checkSymmetryCollision(FigureInterface figure) {
        figure.applySymmetry();
        centerSymmetry(figure);

        if (checkCollision(figure, 0, 0)) {
            figure.applySymmetry();
            centerSymmetry(figure);
            return true;
        }

        figure.applySymmetry();
        centerSymmetry(figure);
        return false;
    }

    private void centerSymmetry(FigureInterface figure) {
        // la méthode ajuste la position de la figure uniquement pour les symétries verticales, pour qu'elles soient centrées par rapport à l'axe de symétrie
        if(figure.getSymmetryAxis() == SymmetryAxis.VERTICAL){
            int newX = figure.getX();
            if(figure.getShape()[0][0] == 0){
                for (int i = 0; i < figure.getShape()[0].length; i++) {
                    if (figure.getShape()[0][i] == 0)
                        newX -= 1;
                    else
                        break;
                }
            } else {
                for (int i = 1; i < figure.getShape()[0].length; i++) {
                    if (figure.getShape()[0][i] == 0)
                        newX += 1;
                    else
                        break;
                }
            }
            figure.setX(newX);

        }
    }

    private boolean canSymmetry(FigureInterface figure) {
        while (figure.getSui() != null) {
            figure = figure.getSui();
        }
        while (figure.getPrev() != null) {
            figure = figure.getPrev();
            SymmetryDecorator td = FigureInterface.convertIntoSymmetryDecorator(figure);
            if (td != null) {
                return true;
            }
        }
        return false;
    }

    public void animateFigureSelection(FigureInterface figure) {
        Timer timer = new Timer(10, new ActionListener() {
            private int counter = 0;
            private boolean growing = true;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (counter >= 2) {
                    ((Timer) e.getSource()).stop();
                    
                    return;
                }
                if (growing) {
                    figure.setScale(0.9);
                } else {
                    figure.setScale(1.0);
                }
                growing = !growing;
                counter++;
            }
        });
        timer.start();
    }

    private void animateInvalidMove(FigureInterface figure) {
        Color figureColor = figure.getColor();
        Timer timer = new Timer(50, new ActionListener() {
            private int counter = 0;
    
            @Override
            public void actionPerformed(ActionEvent e) {
                if (counter >= 10) {
                    ((Timer) e.getSource()).stop();
                    return;
                }
                figure.setColor(counter % 2 == 0 ? Color.RED : figureColor);
                counter++;
            }
        });
        timer.start();
    }

    private void animatePuzzleCompletion(FigureInterface figure) {
        BufferedImage img = figure.getImg();
        Color figureColor = figure.getColor();
        Timer timer = new Timer(300, new ActionListener() {
            private int counter = 0;
    
            @Override
            public void actionPerformed(ActionEvent e) {
                if (counter >= 10) {
                    ((Timer) e.getSource()).stop();
                    return;
                }
                if (img != null) {
                    figure.setImg(counter % 2 == 0 ? null : img);
                } else {
                    figure.setColor(counter % 2 == 0 ? Color.GREEN : figureColor);
                }
                counter++;
            }
        });
        timer.start();
    }
    

    /** UNDO/REDO **/

    private class StateEdit extends AbstractUndoableEdit {
        private FigureInterface figure;
        private FigureInterface oldFigure;
        private FigureInterface newFigure;

        public StateEdit(FigureInterface figure, FigureInterface oldFigure) {
            this.figure = figure;
            this.oldFigure = oldFigure;
            this.newFigure = figure.getFigureCopy();

        }

        @Override
        public void undo() {
            super.undo();
            setFigure(figure, oldFigure);
            puzzle.removeMove();
        }

        @Override
        public void redo() {
            super.redo();
            setFigure(figure, newFigure);
            puzzle.addMove();
        }

        private void setFigure(FigureInterface figure1, FigureInterface figure2) {
            if (figure1.getShape() != figure2.getShape()) { // pour les cas de rotations ET symétries
                if (figure1.getCurrentRotation() != figure2.getCurrentRotation()) { // pour les cas de rotations uniquement
                    figure1.setCurrentRotation(figure2.getCurrentRotation());
                    changeDirectionWithRotation(figure1);
                    changeSymmetryAxisWithRotation(figure1);
                }
                figure1.setShape(figure2.getShape());
                animateFigureSelection(figure1);
                figure1.setImg(figure2.getImg());
            }
            figure1.setX(figure2.getX());
            figure1.setY(figure2.getY());
            SoundPlayer.playAudio("move.wav");
        }

    }

    public void undo() {
        if (undoManager.canUndo())
            undoManager.undo();
    }

    public void redo() {
        if (undoManager.canRedo())
            undoManager.redo();
    }

}