package main.vue.utils;

import java.awt.*;

/**
 * MyButton
 */
public class MyButton {
    private int x, y, w, h, id;
    private String text;
    private Rectangle bounds;
    private boolean mouseOver, mousePressed;

    public MyButton(String text, int x, int y, int width, int height) {
        this.text = text;
        this.x = x;
        this.y = y;
        this.w = width;
        this.h = height;
        id = -1;
        intBounds();
    }

    public MyButton(String text, int x, int y, int width, int height, int id) {
        this.text = text;
        this.x = x;
        this.y = y;
        this.w = width;
        this.h = height;
        this.id = id;
        intBounds();
    }
    public MyButton(int id){
        this.id = id;
    }

    private void intBounds() {
        bounds = new Rectangle(x, y, w, h);
    }

    public void draw(Graphics g) {
        drawBody(g);
        drawBorder(g);
        drawText(g);
    }

    private void drawBody(Graphics g) {
        if (mouseOver) {
            g.setColor(Color.GRAY);
        } else {
            g.setColor(Color.WHITE);
        }
        g.fillRect(x, y, w, h);
    }

    private void drawBorder(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawRect(x, y, w, h);

    }

    private void drawText(Graphics g) {
        int textWidth = g.getFontMetrics().stringWidth(text);
        int textHeight = g.getFontMetrics().getHeight();
        g.setFont(new Font("LucidaSans", Font.BOLD, 15));
        g.drawString(text, x - textWidth / 2 + w / 2, y + textHeight / 2 + h / 2);
    }

    public void resetBooleans() {
        mouseOver = false;
        mousePressed = false;
    }

    /* GETTEURS ET SETTEURS */

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return w;
    }

    public int getHeight() {
        return h;
    }

    public String getText() {
        return text;
    }

    public Rectangle getBounds() {
        return bounds;
    }

    public int getId() {
        return id;
    }

    public boolean isMouseOver() {
        return mouseOver;
    }

    public boolean isMousePressed() {
        return mousePressed;
    }

    public void setMousePressed(boolean mousePressed) {
        this.mousePressed = mousePressed;
    }

    public void setMouseOver(boolean mouseOver) {
        this.mouseOver = mouseOver;
    }

}