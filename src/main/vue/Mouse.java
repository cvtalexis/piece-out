package main.vue;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class Mouse implements MouseListener, MouseMotionListener {

    private GameScreen gameScreen;

    public Mouse(GameScreen gameScreen){
        this.gameScreen = gameScreen;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // TODO Auto-generated method stub
        // penser à mettre un switch entre les états de jeu
        gameScreen.mouseDragged(e.getX(), e.getY());
        
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // TODO Auto-generated method stub
        // penser à mettre un switch entre les états de jeu
        
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub
        //gameScreen.mouseClicked(e.getX(), e.getY());
        // penser à mettre un switch entre les états de jeu
        gameScreen.mouseClicked(e.getX(), e.getY());
        
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        // penser à mettre un switch entre les états de jeu
        gameScreen.mousePressed(e.getX(), e.getY());
        
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub
        // penser à mettre un switch entre les états de jeu
        gameScreen.mouseReleased(e.getX(), e.getY());
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        
    }
    
}
