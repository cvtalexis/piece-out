package main.vue.scenes;

import java.awt.*;
import java.util.ArrayList;

import main.vue.*;
import main.vue.utils.*;
import static main.vue.scenes.GameState.*;

public class PuzzlesCollection implements ScenesMethods {
    private Game game;
    private MyButton bMenu;

    private Puzzle selectedPuzzle;
    private MyButton selectedButton;
    private ArrayList<MyButton> puzzles = new ArrayList<>();

    public PuzzlesCollection(Game game) {
        this.game = game;
        initButtons();

    }

    private void initButtons() {
        bMenu = new MyButton("MENU", 5, 5, 100, 30);
        int x = 50;
        int y = 100;
        int width = 100;
        int height = 50;

        int id = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                MyButton button = new MyButton("Puzzle" + id, x, y, width, height, id);
                puzzles.add(button);
                x += 150;
                id++;
            }
            y += 100;
            x = 50;
        }
    }

    public void update() {
        if (selectedPuzzle != null && selectedPuzzle.update()) {
            int nextId = selectedButton.getId() + 1;
            if (nextId <= 12) {
                selectedButton = new MyButton(nextId);
                selectedPuzzle = new Puzzle(game, nextId);
                selectedPuzzle.initFiguresDecorators();
            }
        }

    }

    @Override
    public void render(Graphics g) {
        bMenu.draw(g);
        for (MyButton button : puzzles) {
            button.draw(g);
        }

    }

    @Override
    public void mouseClicked(int x, int y) {
        if (bMenu.getBounds().contains(x, y)) {
            setCurrentState(MENU);
        } else {
            for (MyButton button : puzzles) {
                if (button.getBounds().contains(x, y)) {
                    selectedButton = button;
                    int id = button.getId();
                    selectedPuzzle = new Puzzle(game, id);
                    selectedPuzzle.initFiguresDecorators();
                    setCurrentState(PUZZLE);
                }
            }
        }

    }

    @Override
    public void mouseMoved(int x, int y) {
        bMenu.setMouseOver(false);
        for (MyButton button : puzzles) {
            button.setMouseOver(false);
        }

        if (bMenu.getBounds().contains(x, y)) {
            bMenu.setMouseOver(true);
        }
        for (MyButton button : puzzles) {
            if (button.getBounds().contains(x, y)) {
                button.setMouseOver(true);
            }
        }
    }

    @Override
    public void mousePressed(int x, int y) {
        if (bMenu.getBounds().contains(x, y)) {
            bMenu.setMousePressed(true);
        } else {
            for (MyButton button : puzzles) {
                if (button.getBounds().contains(x, y)) {
                    button.setMousePressed(true);
                }
            }
        }

    }

    @Override
    public void mouseReleased(int x, int y) {
        bMenu.resetBooleans();
        for (MyButton button : puzzles) {
            button.resetBooleans();
        }

    }

    @Override
    public void keyPressed(int keyCode) {
        //
    }

    public MyButton getSelectedButton() {
        return selectedButton;
    }

    public void setSelectedButton(MyButton selectedButton) {
        this.selectedButton = selectedButton;
    }

    public ArrayList<MyButton> getPuzzles() {
        return puzzles;
    }

    public void setPuzzles(ArrayList<MyButton> puzzles) {
        this.puzzles = puzzles;
    }

    public Puzzle getSelectedPuzzle() {
        return selectedPuzzle;
    }

    public void setSelectedPuzzle(Puzzle selectedPuzzle) {
        this.selectedPuzzle = selectedPuzzle;
    }
}
