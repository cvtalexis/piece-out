package main.vue.listeners;

import main.vue.*;
import main.vue.scenes.*;

import java.awt.event.*;


public class MyKeyboard implements KeyListener{
    private Game game;

    public MyKeyboard(Game game){
        this.game = game;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // TODO Auto-generated method stub
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        switch (GameState.getCurrentState()) {
            case MENU:
                //game.getMenu().keyPressed(keyCode);
                break;
            case PUZZLE:
                game.getPuzzle().keyPressed(keyCode);
                break;
            case CREATE:
                game.getCreating().keyPressed(keyCode);
                break;
            case SETTINGS:
                //game.getSettings().keyPressed(keyCode);
                break;
            default:
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // TODO Auto-generated method stub

    }
    
}
