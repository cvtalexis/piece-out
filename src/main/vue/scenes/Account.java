package main.vue.scenes;


import java.awt.*;

import main.vue.utils.*;
import static main.vue.scenes.GameState.*;


public class Account implements ScenesMethods {
    private MyButton bMenu;

    public Account(){
        intButtons();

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
        if (bMenu.getBounds().contains(x, y)){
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
