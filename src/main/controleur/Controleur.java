package main.controleur;

import main.vue.*;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.HashMap;

import main.modele.figures.*;

/**
 * Classe qui gère les interactions utilisateur et met à jour le modèle en conséquence
 */
public class Controleur{
    private boolean[][] grille = new boolean[10][10];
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
        figures.add(new Carree(60, 60, true, true));
        figures.add(new Ligne(60, 180, true, false));
        figures.add(new L(60, 300, false, true));
        figures.add(new T(300, 420, true, false));
    }

    private void creerFigureRectangles(){
        for(Figure figure : figures){
            updateFigureRectangles(figure);
        }
    }

    private void reinitialiserGrille() {
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[i].length; j++) {
                grille[i][j] = false;
            }
        }
    }

    private void updateGrille() {
        reinitialiserGrille();
        for(Figure figure : figures) {
            int x = figure.getX() / 60;
            int y = figure.getY() / 60;
            for(int j=0; j<figure.getForme().length; j++){
                for(int i=0; i<figure.getForme()[j].length; i++){
                    if(figure.getForme()[j][i] > 0) grille[y+j][x+i] = true;
                }
            }
        }
    }

    private void effacerFigureDansGrille(Figure figure) {
        for (int y = 0; y < figure.getForme().length; y++) {
            for (int x = 0; x < figure.getForme()[y].length; x++) {
                if (figure.getForme()[y][x] > 0) {
                    int posX = (figure.getX() / 60) + x;
                    int posY = (figure.getY() / 60) + y;
                    if (posX >= 0 && posX < grille[0].length && posY >= 0 && posY < grille.length) {
                        grille[posY][posX] = false;
                    }
                }
            }
        }
    }


    

    public boolean peutDeplacer(Figure figure, int x, int y) {
        effacerFigureDansGrille(figure); 
        
        int xCord = x / 60;
        int yCord = y / 60;
    
        boolean peutDeplacer = true;
        for (int j = 0; j < figure.getForme().length; j++) {
            for (int i = 0; i < figure.getForme()[j].length; i++) {
                if (figure.getForme()[j][i] > 0) {
                    int rectangleXCord = xCord + i;
                    int rectangleYCord = yCord + j;
    
                    if(rectangleXCord < 0 || rectangleXCord >= grille[0].length || rectangleYCord < 0 || rectangleYCord >= grille.length || grille[rectangleYCord][rectangleXCord]) {
                        peutDeplacer = false; 
                        break;
                    }
                }
            }
            if(!peutDeplacer) break;
        }
    
        return peutDeplacer;

    }
    
    
    public void updateFigureRectangles(Figure figure){
        if(figureRectangles.get(figure) != null) figureRectangles.get(figure).clear();
        
        ArrayList<Rectangle> rectangles = new ArrayList<>();
        for(int j=0; j<figure.getForme().length; j++){
            for(int i=0; i<figure.getForme()[j].length; i++){
                if(figure.getForme()[j][i] > 0) rectangles.add(new Rectangle(figure.getX() + i*60, figure.getY() + j*60, 60, 60));
            }
        }

        figureRectangles.put(figure, rectangles);
    }

    public void rotationFigure(Figure figure){
        // TODO : rotation de la figure
        Point centreAvant = figure.getCentreDeRotation();
        figure.rotation(-1); 
        Point centreApres = figure.getCentreDeRotation();
        
        figure.deplacement(figure.getX() + (centreAvant.x - centreApres.x) * 60, figure.getY() + (centreAvant.y - centreApres.y) * 60);
        updateFigureRectangles(figure);
        updateGrille();
    }

    public void deplacementFigure(Figure figure, int x, int y){
        // TODO : déplacement de la figure
        figure.deplacement(x, y);
        updateFigureRectangles(figure);
        updateGrille();
    }


    public ArrayList<Figure> getFigures(){
        return figures;
    }

    public ArrayList<Rectangle> getFigureRectangles(Figure figure){
        return figureRectangles.get(figure);
    }

    // TODO : autres méthodes pour gérer les interactions utilisateur et mettre à jour le modèle en conséquence


    
}