package main.vue.utils;

import java.awt.*;

public class Bar {
    protected int x, y, width, height;

    public Bar(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void drawButtonFeedBack(Graphics g, MyButton button) {
        // MouseOver
        if (button.isMouseOver()) {
            g.setColor(Color.WHITE);
        } else {
            g.setColor(Color.GRAY);
        }

        // Border
        int bx = button.getX();
        int by = button.getY();
        int w = button.getWidth();
        int h = button.getHeight();
        g.drawRect(bx, by, w, h);

        // MousePressed
        if (button.isMousePressed()) {
            g.drawRect(bx + 1, by + 1, w - 2, h - 2);
            g.drawRect(bx + 2, by + 2, w - 4, h - 4);
        }

    }
}
