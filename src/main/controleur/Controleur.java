package main.controleur;

import main.vue.*;

import java.awt.Graphics;
import java.util.ArrayList;

import main.modele.figures.*;

/**
 * Classe qui gère les interactions utilisateur et met à jour le modèle en conséquence
 */
public class Controleur{
    private ArrayList<Figure> figures;
    private GameScreen gameScreen;

    
    public Controleur(GameScreen gameScreen){
        this.gameScreen = gameScreen;
        this.figures = new ArrayList<>();
        creerFigures();
    }

    private void creerFigures(){
        figures.add(new Carree(60, 60));
        figures.add(new Ligne(60, 180));
        figures.add(new L(60, 300));
        figures.add(new T(300, 420));
    }

    public ArrayList<Figure> getFigures(){
        return figures;
    }

    public void rotationFigure(){
        // TODO : rotation de la figure
    }

    public void deplacementFigure(int x, int y){
        // TODO : déplacement de la figure
    }

    // TODO : autres méthodes pour gérer les interactions utilisateur et mettre à jour le modèle en conséquence

    public void draw(Graphics g){
        for(Figure figure : figures){
            g.setColor(figure.getCouleur());
            for(int y=0; y<figure.getForme().length; y++){
                for(int x=0; x<figure.getForme()[y].length; x++){
                    if(figure.getForme()[y][x] == 1) g.fillRect(figure.getX() + x*60, figure.getY() + y*60, 60, 60);
                }
            }
        }
    }
    
}