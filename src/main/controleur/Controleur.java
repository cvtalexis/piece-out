package main.controleur;

import main.vue.*;
import main.modele.figures.*;

/**
 * Classe qui gère les interactions utilisateur et met à jour le modèle en conséquence
 */
public class Controleur{
    private Figure figure;
    private GameScreen gameScreen;

    
    public Controleur(GameScreen gameScreen){
        this.gameScreen = gameScreen;
    }

    public void rotationFigure(){
        // TODO : rotation de la figure
    }

    public void deplacementFigure(int x, int y){
        // TODO : déplacement de la figure
    }

    // TODO : autres méthodes pour gérer les interactions utilisateur et mettre à jour le modèle en conséquence

}