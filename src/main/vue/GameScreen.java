package main.vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameScreen extends JPanel implements ActionListener {

    public String Base = "ressources/";
    Image anim;
    Image background;
    Timer timer;
    int xVelocity = 2;
    int yVelocity = 1;
    int x = 0;
    int y = 0;
    JPanel ecranDeJeu = new JPanel();

    public GameScreen() {

        ecranDeJeu.setBackground(Color.BLACK);
        ecranDeJeu.setPreferredSize(new Dimension(880, 600));
        anim = new ImageIcon(Base + "anim.png").getImage();
        background = new ImageIcon(Base + "PieceOutMenu.PNG").getImage();
        timer = new Timer(10,this);
        timer.start();
        add(ecranDeJeu);
    }

    public void paint (Graphics g) {
        super.paint(g);
        Graphics2D g2D = (Graphics2D) g;
        g2D.drawImage(background,0,0,null);
        //g2D.drawImage(anim,x,y,null);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        x = x + xVelocity;
        if (x >= ecranDeJeu.getWidth() - anim.getWidth(null) || x < 0 ) {
            xVelocity = xVelocity * -1; }
        y = y + yVelocity;
        if (y >= ecranDeJeu.getHeight() - anim.getHeight(null) || y < 0 ) {
            yVelocity = yVelocity * -1; }
        repaint();
    }
}
