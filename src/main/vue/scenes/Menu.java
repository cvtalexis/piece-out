package main.vue.scenes;

import java.awt.*;

import main.vue.utils.MyButton;
import main.vue.Game;
import main.vue.utils.*;

public class Menu implements ScenesMethods {

    private Game game;

    private MyButton bAccount, bPuzzles, bCreate, bSettings, bQuit;

    public Menu(Game game) {
        this.game = game;
        intButtons();

    }

    private void intButtons() {
        int w = 150;
        int h = w / 3;
        int x = 640 / 2 - w / 2;
        int y = 150;
        int yOffset = 100;

        bAccount = new MyButton("ACCOUNT", x, y, w, h);
        bPuzzles = new MyButton("PUZZLES", x, y + yOffset, w, h);
        bCreate = new MyButton("CREATE A PUZZLE", x, y + yOffset * 2, w, h);
        bSettings = new MyButton("SETTINGS", x, y + yOffset * 3, w, h);
        bQuit = new MyButton("QUIT", x, y + yOffset * 4, w, h);

    }

    @Override
    public void render(Graphics g) {
        bAccount.draw(g);
        bPuzzles.draw(g);
        bCreate.draw(g);
        bSettings.draw(g);
        bQuit.draw(g);

    }

    @Override
    public void mouseClicked(int x, int y) {
        if (bAccount.getBounds().contains(x, y)) {
            GameState.setCurrentState(GameState.ACCOUNT);
        } else if (bPuzzles.getBounds().contains(x, y)) {
            game.getPuzzle().startTime();
            GameState.setCurrentState(GameState.PUZZLE);
        } else if (bSettings.getBounds().contains(x, y)) {
            GameState.setCurrentState(GameState.SETTINGS);
        } else if (bCreate.getBounds().contains(x, y)) {
            GameState.setCurrentState(GameState.CREATE);
        } else if (bQuit.getBounds().contains(x, y)) {
            System.exit(0);
        }
    }

    @Override
    public void mouseMoved(int x, int y) {
        bAccount.setMouseOver(false);
        bPuzzles.setMouseOver(false);
        bCreate.setMouseOver(false);
        bSettings.setMouseOver(false);
        bQuit.setMouseOver(false);

        if (bAccount.getBounds().contains(x, y)) {
            bAccount.setMouseOver(true);
        } else
        if (bPuzzles.getBounds().contains(x, y)) {
            bPuzzles.setMouseOver(true);
        } else if (bSettings.getBounds().contains(x, y)) {
            bSettings.setMouseOver(true);
        } else if (bCreate.getBounds().contains(x, y)) {
            bCreate.setMouseOver(true);
        } else if (bQuit.getBounds().contains(x, y)) {
            bQuit.setMouseOver(true);
        }
    }

    @Override
    public void mousePressed(int x, int y) {
        if (bAccount.getBounds().contains(x, y)) {
            bAccount.setMousePressed(true);
        } else
        if (bPuzzles.getBounds().contains(x, y)) {
            bPuzzles.setMousePressed(true);
        } else if (bSettings.getBounds().contains(x, y)) {
            bPuzzles.setMousePressed(true);
        } else if (bCreate.getBounds().contains(x, y)) {
            bCreate.setMousePressed(true);
        } else if (bQuit.getBounds().contains(x, y)) {
            bPuzzles.setMousePressed(true);
        }
    }

    @Override
    public void mouseReleased(int x, int y) {
        bAccount.resetBooleans();
        bPuzzles.resetBooleans();
        bCreate.resetBooleans();
        bSettings.resetBooleans();
        bQuit.resetBooleans();
    }

    @Override
    public void mouseDragged(int x, int y) {
        // TODO Auto-generated method stub

    }

    @Override
    public void keyPressed(int keyCode) {
        // TODO Auto-generated method stub

    }

}