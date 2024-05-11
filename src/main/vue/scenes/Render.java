package main.vue.scenes;

import main.vue.*;

import java.awt.*;

/**
 * Render
 */
public class Render {

    private Game game;

    public Render(Game game) {
        this.game = game;
    }

    public void render(Graphics g){
        switch (GameState.getCurrentState()) {
            case MENU:
                game.getMenu().render(g);
                break;
            case ACCOUNT:
                game.getAccount().render(g);
                break;
            case PUZZLE:
                game.getPuzzle().render(g);
                break;
            case CREATE:
                game.getCreating().render(g);
                break;
            case SETTINGS:
                game.getSettings().render(g);
                break;
            default:
                break;
        }
    }
}