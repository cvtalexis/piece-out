package main.vue.scenes;

import java.awt.*;
import java.io.IOException;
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
    //private ArrayList<Object> dataList;/
    private List<String[]> dataList;

    public Account() {
        intButtons();
        dataList = loadData();

    }

    private List<String[]> loadData() {
        List<String[]> dataList = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get("../src/res/data/data.txt"));  // Correct path to your data file
            String puzzleId = null;
            String formatTime = null;
            String moveCount = null;

            for (String line : lines) {
                line = line.trim();
                if (line.startsWith("Puzzle N°")) {
                    puzzleId = line.split("N°")[1].trim();
                } else if (line.startsWith("Time:")) {
                    formatTime = line.split("Time:")[1].trim();
                } else if (line.startsWith("Moves:")) {
                    moveCount = line.split("Moves:")[1].trim();
                    if (puzzleId != null && formatTime != null && moveCount != null) {
                        dataList.add(new String[]{puzzleId, formatTime, moveCount});
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Erreur lors du chargement de données");
            e.printStackTrace();
        }
        return dataList;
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
        /*g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 25));
        int x = 25;
        int y = 100;
        for (String line : data.split("\n")) {
            g.drawString(line, x, y);
            y += g.getFontMetrics().getHeight();
        }*/

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 25));

        // Affichage de "PUZZLES COMPLETS"
        String title = "PUZZLES COMPLETS";
        g.drawString(title, 150, 150);

        // Affichage du nombre de puzzles complets
        String puzzlesCompleted = dataList.size() + "/20";
        g.drawString(puzzlesCompleted, 200, 180);

        // Affichage de "Scores:"
        g.drawString("Scores:", 25, 200);

        // Affichage des scores dans un tableau
        int tableX = 50; // Position X du tableau
        int tableY = 220; // Position Y du tableau

        int columnWidth = 175; // Largeur des colonnes

        // Dessin des bordures du tableau
        g.drawRect(tableX, tableY, columnWidth * 3, (dataList.size() + 1) * g.getFontMetrics().getHeight());
        g.drawLine(tableX + columnWidth, tableY, tableX + columnWidth, tableY + (dataList.size() + 1) * g.getFontMetrics().getHeight());
        g.drawLine(tableX + columnWidth * 2, tableY, tableX + columnWidth * 2, tableY + (dataList.size() + 1) * g.getFontMetrics().getHeight());

        // Affichage des titres de colonnes
        g.drawString("Puzzle", tableX + 10, tableY + g.getFontMetrics().getHeight());
        g.drawString("Temps", tableX + columnWidth + 10, tableY + g.getFontMetrics().getHeight());
        g.drawString("Mouvements", tableX + columnWidth * 2 + 10, tableY + g.getFontMetrics().getHeight());

        // Affichage des données dans le tableau
        for (int i = 0; i < dataList.size(); i++) {
            String[] score = dataList.get(i);
            if (score.length >= 3) {
                int y = tableY + (i + 2) * g.getFontMetrics().getHeight();
                g.drawString(score[0], tableX + 10, y);
                g.drawString(score[1], tableX + columnWidth + 10, y);
                g.drawString(score[2], tableX + columnWidth * 2 + 10, y);
            } else {
                System.out.println("ERREUR: Données insuffisantes pour l'affichage.");
            }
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