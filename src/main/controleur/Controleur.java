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

    public void reinitialiserGrille() {
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[i].length; j++) {
                grille[i][j] = false;
            }
        }
    }

    public void mettreAJourGrille() {
        reinitialiserGrille();
        for(Figure figure : figures) {
            int x = figure.getX() / 60;
            int y = figure.getY() / 60;
            for(int j=0; j<figure.getForme().length; j++){
                for(int i=0; i<figure.getForme()[j].length; i++){
                    if(figure.getForme()[j][i] == 1) grille[y+j][x+i] = true;
                }
            }
        }
        // afficherGrille();
    }

    public void afficherGrille(){
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[i].length; j++) {
                System.out.print(grille[i][j] + " ");
            }
            System.out.println("");
        }
    }
    

    public boolean peutDeplacer(Figure figure, int nouvelleX, int nouvelleY) {
        nettoyerPositionsFigureSurGrille(figure); 
    
        
        int indiceGrilleX = nouvelleX / 60;
        int indiceGrilleY = nouvelleY / 60;
    
        boolean peutDeplacer = true;
        for (int y = 0; y < figure.getForme().length; y++) {
            for (int x = 0; x < figure.getForme()[y].length; x++) {
                if (figure.getForme()[y][x] == 1) {
                    int finalX = indiceGrilleX + x;
                    int finalY = indiceGrilleY + y;
                    System.out.println(finalX + "  " + finalY);
    
                    if (finalX < 0 || finalX >= grille[0].length || finalY < 0 || finalY >= grille.length || grille[finalY][finalX]) {
                        peutDeplacer = false; 
                        break;
                    }
                }
            }
            if (!peutDeplacer) break;
        }
    
        
        if (peutDeplacer) {
            
            figure.deplacement(nouvelleX, nouvelleY);
        }
        mettreAJourGrille(); 
    
        return peutDeplacer;
    }
    
    public void nettoyerPositionsFigureSurGrille(Figure figure) {
        
        for (int y = 0; y < figure.getForme().length; y++) {
            for (int x = 0; x < figure.getForme()[y].length; x++) {
                if (figure.getForme()[y][x] == 1) {
                    int posX = (figure.getX() / 60) + x;
                    int posY = (figure.getY() / 60) + y;
                    if (posX >= 0 && posX < grille[0].length && posY >= 0 && posY < grille.length) {
                        grille[posY][posX] = false;
                    }
                }
            }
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
        mettreAJourGrille();
    }

    public void deplacementFigure(Figure figure, int x, int y){
        // TODO : déplacement de la figure
        figure.deplacement(x, y);
        updateFigureRectangles(figure);
        mettreAJourGrille();
    }


    public ArrayList<Figure> getFigures(){
        return figures;
    }

    public ArrayList<Rectangle> getFigureRectangles(Figure figure){
        return figureRectangles.get(figure);
    }

    // TODO : autres méthodes pour gérer les interactions utilisateur et mettre à jour le modèle en conséquence


    
}