package main.vue;

import javax.swing.*;

import main.controleur.Controleur;
import main.modele.figures.Figure;
import main.modele.figures.L;
import main.modele.figures.T;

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
        // Normalement pas besoin de ces 3 lignes de code si on a les getter des états de jeu dans Game + switch entre les états de jeu dans Mouse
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
        // Mettre un switch entre les états de jeu, et mettre ce code dans le cas où l'état de jeu est JEU
        for(Figure figure : controleur.getFigures()){
            g.setColor(figure.getCouleur());
            for(int y=0; y<figure.getForme().length; y++){
                for(int x=0; x<figure.getForme()[y].length; x++){
                    if(figure.getForme()[y][x] == 1) g.fillRect(figure.getX() + x*60, figure.getY() + y*60, 60, 60);
                }
            }
        }
    }



    // Méthodes appellées dans Mouse.java, à mettre dans les classes des états de jeu à la place de GameScreen
    public void mousePressed(int x, int y){
        for(Figure figure : controleur.getFigures()){
            for(Rectangle rectangle : controleur.getFigureRectangles(figure)){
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
            
            int newX = (x - decalageX + 30) / 60 * 60; 
            int newY = (y - decalageY + 30) / 60 * 60;
    
            if(controleur.peutDeplacer(figureSelectionnee, newX, newY)) {
                controleur.deplacementFigure(figureSelectionnee, newX, newY);
            } else{
                figureSelectionnee = null;
                return;
            }
        }
    }
    

    public void mouseReleased(int x, int y){
        // permet de placer la figure sélectionnée sur une case
        if(figureSelectionnee != null){
            int newX = (figureSelectionnee.getX() + 30) / 60 * 60; 
            int newY = (figureSelectionnee.getY() + 30) / 60 * 60;

            
            figureSelectionnee.deplacement(newX, newY);
        }
        figureSelectionnee = null;
    }

    public void mouseClicked(int x, int y){
        // pour tester la rotation sur une figure
        for(Figure figure : controleur.getFigures()){
            for(Rectangle rectangle : controleur.getFigureRectangles(figure)){
                if(rectangle.contains(x, y)){
                    figureSelectionnee = figure;
                    controleur.rotationFigure(figureSelectionnee);
                    break;
                }
            }
            if(figureSelectionnee != null) break;
        }
    }
    

}