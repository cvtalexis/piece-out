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

    public void render(Graphics g) {
        switch (GameState.getCurrentState()) {
            case MENU:
                game.getMenu().render(g);
                break;
            case ACCOUNT:
                game.getAccount().render(g);
                break;
            case PUZZLE:
                Puzzle puzzle = game.getPuzzlesCollection().getSelectedPuzzle();
                puzzle.render(g);
                break;
            case CHOOSE:
                game.getPuzzlesCollection().render(g);
                break;
            default:
                break;
        }
    }
}