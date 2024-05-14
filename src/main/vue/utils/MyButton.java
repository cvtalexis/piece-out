package main.vue.utils;

import java.awt.*;

/**
 * MyButton
 */
public class MyButton extends Button {
    private int x, y, width, height;
    private String text;
    private Rectangle bounds;
    private boolean mouseOver, mousePressed;

    

    public MyButton(String text, int x, int y, int width, int height){
        this.text = text;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        intBounds();
    }

    private void intBounds() {
        bounds = new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g){
        drawBody(g);
        drawBorder(g);
        drawText(g);
    }

    private void drawBody(Graphics g) {
        if(mouseOver){
            g.setColor(Color.GRAY);
        }else{
            g.setColor(Color.WHITE);
        }
        g.fillRect(x, y, width, height);
    }

    private void drawBorder(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawRect(x, y, width, height);

    }

    private void drawText(Graphics g) {
        int textWidth = g.getFontMetrics().stringWidth(text);
        int textHeight = g.getFontMetrics().getHeight();
        g.setFont(new Font("LucidaSans", Font.BOLD, 15));
        g.drawString(text, x - textWidth / 2 + width / 2, y + textHeight / 2 + height / 2);
    }

    public void resetBooleans(){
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
        return width;
    }

    public int getHeight() {
        return height;
    }

    public String getText() {
        return text;
    }

    public Rectangle getBounds() {
        return bounds;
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