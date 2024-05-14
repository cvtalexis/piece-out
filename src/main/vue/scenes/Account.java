package main.vue.scenes;

import java.awt.*;
import java.nio.file.*;
import java.util.List;

import main.vue.utils.*;
import static main.vue.scenes.GameState.*;

public class Account implements ScenesMethods {
    private MyButton bMenu;
    private String data;

    public Account() {
        intButtons();
        loadData();

    }

    private void loadData() {
        try {
            List<String> lines = Files.readAllLines(Paths.get("src/res/data/data.txt"));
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
        int yOffset = 100;

        bMenu = new MyButton("MENU", x, y, w, h);
    }

    @Override
    public void render(Graphics g) {
        bMenu.draw(g);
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
        }
    }

    @Override
    public void mouseMoved(int x, int y) {
        bMenu.setMouseOver(false);
        if (bMenu.getBounds().contains(x, y)) {
            bMenu.setMouseOver(true);
        }
    }

    @Override
    public void mousePressed(int x, int y) {
        if (bMenu.getBounds().contains(x, y)) {
            bMenu.setMousePressed(true);
        }
    }

    @Override
    public void mouseReleased(int x, int y) {
        bMenu.resetBooleans();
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
