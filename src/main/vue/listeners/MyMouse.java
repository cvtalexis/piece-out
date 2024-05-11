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
        int x = e.getX();
        int y = e.getY();
        switch (GameState.getCurrentState()) {
            case MENU:
                // game.getMenu().mouseDragged(x, y);
                break;
            case ACCOUNT:
                // game.getAccount().mouseDragged(x, y);
                break;
            case PUZZLE:
                // game.getPuzzle().mouseDragged(x, y);
                break;
            case CREATE:
                game.getCreating().mouseDragged(x, y);
                break;
            case SETTINGS:
                // game.getSettings().mouseDragged(x, y);
                break;
            default:
                break;
        }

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
                game.getPuzzle().mouseMoved(x, y);
                break;
            case CREATE:
                game.getCreating().mouseMoved(x, y);
                break;
            case SETTINGS:
                game.getSettings().mouseMoved(x, y);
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
                    game.getPuzzle().mouseClicked(x, y);
                    break;
                case CREATE:
                    game.getCreating().mouseClicked(x, y);
                    break;
                case SETTINGS:
                    game.getSettings().mouseClicked(x, y);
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
                // game.getPuzzle().mousePressed(x, y);
                break;
            case CREATE:
                game.getCreating().mousePressed(x, y);
                break;
            case SETTINGS:
                game.getSettings().mousePressed(x, y);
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
                // game.getPuzzle().mouseReleased(x, y);
                break;
            case CREATE:
                game.getCreating().mouseReleased(x, y);
                break;
            case SETTINGS:
                game.getSettings().mouseReleased(x, y);
                break;
            default:
                break;
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
    }

}