package main.controleur;

import main.vue.*;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.HashMap;

import main.modele.figures.*;

/**
 * Classe qui gère les interactions utilisateur et met à jour le modèle en conséquence
 */
public class Controleur{
    private ArrayList<Figure> figures;
    private HashMap<Figure, ArrayList<Rectangle>> figureRectangles = new HashMap<>();
    private GameScreen gameScreen;

    
    public Controleur(GameScreen gameScreen){
        this.gameScreen = gameScreen;
        this.figures = new ArrayList<>();
        creerFigures();
        creerFigureRectangles();
    }

    private void creerFigures(){
        figures.add(new Carree(60, 60));
        figures.add(new Ligne(60, 180));
        figures.add(new L(60, 300));
        figures.add(new T(300, 420));
    }

    private void creerFigureRectangles(){
        for(Figure figure : figures){
            updateFigureRectangles(figure);
        }
    }

    public void updateFigureRectangles(Figure figure){
        if(figureRectangles.get(figure) != null) figureRectangles.get(figure).clear();
        
        ArrayList<Rectangle> rectangles = new ArrayList<>();
        for(int j=0; j<figure.getForme().length; j++){
            for(int i=0; i<figure.getForme()[j].length; i++){
                if(figure.getForme()[j][i] == 1) rectangles.add(new Rectangle(figure.getX() + i*60, figure.getY() + j*60, 60, 60));
            }
        }

        figureRectangles.put(figure, rectangles);
    }

    public void rotationFigure(Figure figure){
        // TODO : rotation de la figure
        figure.rotation(-1);
        updateFigureRectangles(figure);
    }

    public void deplacementFigure(Figure figure, int x, int y){
        // TODO : déplacement de la figure
        figure.deplacement(x, y);
        updateFigureRectangles(figure);
    }


    public ArrayList<Figure> getFigures(){
        return figures;
    }

    public ArrayList<Rectangle> getFigureRectangles(Figure figure){
        return figureRectangles.get(figure);
    }

    // TODO : autres méthodes pour gérer les interactions utilisateur et mettre à jour le modèle en conséquence


    
}