package main.vue.scenes;

import java.awt.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

import main.vue.utils.*;
import static main.vue.scenes.GameState.*;

public class Account implements ScenesMethods {
    private String data;
    private MyButton bMenu;
    private MyButton bTheme1;
    private MyButton bTheme2;
    private int theme = 1;

    public Account() {
        intButtons();
        loadData();

    }

    private void loadData() {
        try {
            List<String> lines = Files.readAllLines(Paths.get("res/data/data.txt"));
            StringBuilder sb = new StringBuilder();
            for (String line : lines) {
                sb.append(line);
                sb.append("\n");
            }
            data = sb.toString();

        } catch (Exception e) {
            data = "Erreur lors du chargement de données";
            System.out.println(data);
            e.printStackTrace();
        }


    }

    private void intButtons() {
        int w = 100;
        int h = 30;
        int x = 5;
        int y = 5;
        int yOffset = 60;

        bMenu = new MyButton("MENU", x, y, w, h);
        bTheme1 = new MyButton("THEME Original", 450, y, w + 50, h + 20);
        bTheme2 = new MyButton("THEME Tetris", 450, y + yOffset, w + 50, h + 20);
    }

    @Override
    public void render(Graphics g) {
        bMenu.draw(g);
        bTheme1.draw(g);
        bTheme2.draw(g);
        drawData(g);

    }

    private void drawData(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 25));
        int x = 25;
        int y = 100;
        for (String line : data.split("\n")) {
            g.drawString(line, x, y);
            y += g.getFontMetrics().getHeight();
        }
    }

    @Override
    public void mouseClicked(int x, int y) {
        if (bMenu.getBounds().contains(x, y)) {
            setCurrentState(MENU);
        } else if (bTheme1.getBounds().contains(x, y)) {
            theme = 1;
            System.out.println("Theme Original");
        } else if (bTheme2.getBounds().contains(x, y)) {
            theme = 2;
            System.out.println("Theme Tetris");
        }
    }

    @Override
    public void mouseMoved(int x, int y) {
        bMenu.setMouseOver(false);
        bTheme1.setMouseOver(false);
        bTheme2.setMouseOver(false);
        if (bMenu.getBounds().contains(x, y)) {
            bMenu.setMouseOver(true);
        } else if (bTheme1.getBounds().contains(x, y)) {
            bTheme1.setMouseOver(true);
        } else if (bTheme2.getBounds().contains(x, y)) {
            bTheme2.setMouseOver(true);
        }
    }

    @Override
    public void mousePressed(int x, int y) {
        if (bMenu.getBounds().contains(x, y)) {
            bMenu.setMousePressed(true);
        } else if (bTheme1.getBounds().contains(x, y)) {
            bTheme1.setMousePressed(true);
        } else if (bTheme2.getBounds().contains(x, y)) {
            bTheme2.setMousePressed(true);
        }
    }

    @Override
    public void mouseReleased(int x, int y) {
        bMenu.resetBooleans();
        bTheme1.resetBooleans();
        bTheme2.resetBooleans();
    }

    @Override
    public void keyPressed(int keyCode) {
        // TODO Auto-generated method stub

    }

    public int getTheme() {
        return theme;
    }

}