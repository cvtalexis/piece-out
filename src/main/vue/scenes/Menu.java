package main.vue.scenes;

import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import main.vue.utils.MyButton;
import main.vue.Game;
import main.vue.utils.*;

public class Menu implements ScenesMethods {

    private MyButton bAccount, bChoose, bQuit;

    public Menu() {
        intButtons();
    }

    private void intButtons() {
        int w = 150;
        int h = w / 3;
        int x = 640 / 2 - w / 2;
        int y = 150;
        int yOffset = 100;

        bAccount = new MyButton("ACCOUNT", x, y, w, h);
        bChoose = new MyButton("PUZZLES", x, y + yOffset, w, h);
        bQuit = new MyButton("QUIT", x, y + yOffset * 2, w, h);

    }

    // Méthode pour vider le contenu du fichier
    private void clearFile(String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            // Écrire une chaîne vide dans le fichier pour le vider
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void render(Graphics g) {
        bAccount.draw(g);
        bChoose.draw(g);
        bQuit.draw(g);

    }

    @Override
    public void mouseClicked(int x, int y) {
        if (bAccount.getBounds().contains(x, y)) {
            GameState.setCurrentState(GameState.ACCOUNT);
        } else if (bChoose.getBounds().contains(x, y)) {
            GameState.setCurrentState(GameState.CHOOSE);
        } else if (bQuit.getBounds().contains(x, y)) {
            //clearFile("../src/res/data/data.txt");
            System.exit(0);
        }
    }

    @Override
    public void mouseMoved(int x, int y) {
        bAccount.setMouseOver(false);
        bChoose.setMouseOver(false);
        bQuit.setMouseOver(false);

        if (bAccount.getBounds().contains(x, y)) {
            bAccount.setMouseOver(true);
        } else if (bChoose.getBounds().contains(x, y)) {
            bChoose.setMouseOver(true);
        } else if (bQuit.getBounds().contains(x, y)) {
            bQuit.setMouseOver(true);
        }
    }

    @Override
    public void mousePressed(int x, int y) {
        if (bAccount.getBounds().contains(x, y)) {
            bAccount.setMousePressed(true);
        } else if (bChoose.getBounds().contains(x, y)) {
            bChoose.setMousePressed(true);
        } else if (bQuit.getBounds().contains(x, y)) {
            bQuit.setMousePressed(true);
        }
    }

    @Override
    public void mouseReleased(int x, int y) {
        bAccount.resetBooleans();
        bChoose.resetBooleans();
        bQuit.resetBooleans();
    }

    @Override
    public void keyPressed(int keyCode) {
        //

    }

}