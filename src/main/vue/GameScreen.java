package main.vue;

import javax.swing.*;

import main.controleur.Controleur;
import main.modele.figures.Figure;

import java.awt.*;

public class GameScreen extends JPanel {

    private Game game;
    private Controleur controleur;
    private Dimension size;
    private Figure figureSelectionnee = null;
    private int decalageX, decalageY;

    /**
     * Constructeur de la classe {@code GameScreen}.
     */
    public GameScreen(Game game) {
        this.game = game;
        this.controleur = new Controleur(this);

        setPanelSize();
        Mouse mouse = new Mouse(this);
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    /**
     * Initialise la taille du panel.
     */
    private void setPanelSize() {
        size = new Dimension(600, 600);

        setPreferredSize(size);
        setMinimumSize(size);
        setMaximumSize(size);

    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        controleur.draw(g);
    }

    public void mousePressed(int x, int y){
        //System.out.println("fziorgjzir");
        for(Figure figure : controleur.getFigures()){
            for(Rectangle rectangle : figure.getRectangles()){
                if(rectangle.contains(x, y)){
                    figureSelectionnee = figure;
                    decalageX = x - figure.getX();
                    decalageY = y - figure.getY();
                    return;
                }
            }
        }
    }

    public void mouseDragged(int x, int y){
        if(figureSelectionnee != null){
            figureSelectionnee.deplacement(x - decalageX, y - decalageY);
        }
    }

    public void mouseReleased(int x, int y){
        figureSelectionnee = null;
    }
    

}