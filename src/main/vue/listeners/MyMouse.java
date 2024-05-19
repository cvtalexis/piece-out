package main.vue.listeners;

import main.vue.*;
import main.vue.scenes.*;

import java.awt.event.*;

public class MyMouse implements MouseListener, MouseMotionListener {
    private Game game;

    public MyMouse(Game game) {
        this.game = game;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
       // pas utilisé
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        switch (GameState.getCurrentState()) {
            case MENU:
                game.getMenu().mouseMoved(x, y);
                break;
            case ACCOUNT:
                game.getAccount().mouseMoved(x, y);
                break;
            case PUZZLE:
                Puzzle puzzle = game.getPuzzlesCollection().getSelectedPuzzle();
                puzzle.mouseMoved(x, y);
                break;
            case CHOOSE:
                game.getPuzzlesCollection().mouseMoved(x, y);
                break;
            default:
                break;
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        if (e.getButton() == MouseEvent.BUTTON1) {
            switch (GameState.getCurrentState()) {
                case MENU:
                    game.getMenu().mouseClicked(x, y);
                    break;
                case ACCOUNT:
                    game.getAccount().mouseClicked(x, y);
                    break;
                case PUZZLE:
                    Puzzle puzzle = game.getPuzzlesCollection().getSelectedPuzzle();
                    puzzle.mouseClicked(x, y);
                    break;
                case CHOOSE:
                    game.getPuzzlesCollection().mouseClicked(x, y);
                    break;
                default:
                    break;
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        switch (GameState.getCurrentState()) {
            case MENU:
                game.getMenu().mousePressed(x, y);
                break;
            case ACCOUNT:
                game.getAccount().mousePressed(x, y);
                break;
            case PUZZLE:
                Puzzle puzzle = game.getPuzzlesCollection().getSelectedPuzzle();
                puzzle.mousePressed(x, y);
                break;
            
            case CHOOSE:
                game.getPuzzlesCollection().mousePressed(x, y);
                break;
            default:
                break;
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        switch (GameState.getCurrentState()) {
            case MENU:
                game.getMenu().mouseReleased(x, y);
                break;
            case ACCOUNT:
                game.getAccount().mouseReleased(x, y);
                break;
            case PUZZLE:
                Puzzle puzzle = game.getPuzzlesCollection().getSelectedPuzzle();
                puzzle.mouseReleased(x, y);
                break;
           case CHOOSE:
                game.getPuzzlesCollection().mouseReleased(x, y);
                break;
            default:
                break;
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // pas utilisé
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // pas utilisé
    }

}