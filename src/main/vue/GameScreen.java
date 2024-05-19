package main.vue;

import main.controleur.ImageManager;
import main.vue.listeners.*;

import java.awt.*;
import javax.swing.*;
import java.awt.image.*;

public class GameScreen extends JPanel {

    private Game game;
    private Dimension size;
    private MyMouse myMouse;
    private MyKeyboard myKeyboard;

    /**
     * Constructeur de la classe {@code GameScreen}.
     */
    public GameScreen(Game game) {
        this.game = game;
        setPanelSize();
    }

    /**
     * Initialise la taille du panel.
     */
    private void setPanelSize() {
        size = new Dimension(650, 800);
        setPreferredSize(size);
        setMinimumSize(size);
        setMaximumSize(size);
    }

    public void initInputs(){
        myMouse = new MyMouse(game);
        myKeyboard = new MyKeyboard(game);
        addMouseListener(myMouse);
        addMouseMotionListener(myMouse);
        addKeyListener(myKeyboard);
        setFocusable(true);
        requestFocusInWindow();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        game.getRender().render(g);
    }

    private void drawBackground(Graphics g) {
        BufferedImage backgroundImg = ImageManager.getBackgroundImg();
        if (backgroundImg != null) {
            int imgW = backgroundImg.getWidth();
            int imgH = backgroundImg.getHeight();
            for (int x = 0; x < size.width; x+= imgW) {
                for (int y = 0; y < size.height; y+= imgH) {
                    g.drawImage(backgroundImg, x, y, null);
                }
                
            }
        }else{
            g.setColor(Color.LIGHT_GRAY);
            g.fillRect(0, 0, size.width, size.height);
        }
    }

}