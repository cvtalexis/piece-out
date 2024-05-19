package main.vue.utils;

import main.vue.scenes.*;
import static main.vue.scenes.GameState.*;

import java.awt.*;
import java.awt.event.*;

public class ActionBar extends Bar {
    private MyButton bMenu;
    private MyButton bUndo;
    private MyButton bRedo;
    private MyButton bRetour;
    private Puzzle puzzle;

    public ActionBar(int x, int y, int width, int height, Puzzle puzzle) {
        super(x, y, width, height);
        this.puzzle = puzzle;
        initButtons();

    }

    private void initButtons() {
        bRetour = new MyButton("back", 2, 655, 100, 30);
        bMenu = new MyButton("Menu", 2, 700, 100, 30);
        int h = 30, w = 100;
        int xDebut = 100;
        int yDebut = 655;
        int xOffSet = (int) (w * 1.1f);

        bUndo = new MyButton("Undo", xDebut + xOffSet * 1, yDebut, w, h);
        bRedo = new MyButton("Redo", xDebut + xOffSet * 2, yDebut, w, h);

    }

    public void draw(Graphics g) {
        // arrière plan
        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(x, y, width, height);

        // boutons
        bRetour.draw(g);
        bMenu.draw(g);
        bUndo.draw(g);
        bRedo.draw(g);

        // informations
        drawInformations(g);

    }

    private void drawInformations(Graphics g) {

        int x = 490;
        int y = 660;
        int yOffSet = 30;

        // informations
        g.setFont(new Font("LucidaSans", Font.BOLD, 25));

        long time = puzzle.getTime();
        long min = time / 60000;
        long sec = (time / 1000) % 60;
        String formatTime = String.format("%02d:%02d", min, sec);
        g.drawString("Time: " + formatTime, x, y + yOffSet);
        g.drawString("Moves: " + puzzle.getMoveCount(), x, y + yOffSet * 2);
        g.drawString("Puzzle: " + puzzle.getGame().getPuzzlesCollection().getSelectedButton().getId(), x,
                y + yOffSet * 3);
    }

    public void mouseClicked(int x, int y) {
        if (bMenu.getBounds().contains(x, y)) {
            setCurrentState(MENU);
        } else if (bRetour.getBounds().contains(x, y)) {
            setCurrentState(CHOOSE);
        } else if (bUndo.getBounds().contains(x, y)) {
            puzzle.getControleur().undo();
        } else if (bRedo.getBounds().contains(x, y)) {
            puzzle.getControleur().redo();
        }
    }

    public void mouseMoved(int x, int y) {
        bRetour.setMouseOver(false);
        bMenu.setMouseOver(false);
        bUndo.setMouseOver(false);
        bRedo.setMouseOver(false);
        if (bMenu.getBounds().contains(x, y)) {
            bMenu.setMouseOver(true);
        } else if (bRetour.getBounds().contains(x, y)) {
            bRetour.setMouseOver(true);
        } else if (bUndo.getBounds().contains(x, y)) {
            bUndo.setMouseOver(true);
        } else if (bRedo.getBounds().contains(x, y)) {
            bRedo.setMouseOver(true);
        }
    }

    public void mousePressed(int x, int y) {
        if (bMenu.getBounds().contains(x, y)) {
            bMenu.setMousePressed(true);
        } else if (bRetour.getBounds().contains(x, y)) {
            bRetour.setMousePressed(true);
        } else if (bUndo.getBounds().contains(x, y)) {
            bUndo.setMousePressed(true);
        } else if (bRedo.getBounds().contains(x, y)) {
            bRedo.setMousePressed(true);
        }
    }

    public void mouseReleased(int x, int y) {
        bRetour.resetBooleans();
        bMenu.resetBooleans();
        bUndo.resetBooleans();
        bRedo.resetBooleans();

    }

}
