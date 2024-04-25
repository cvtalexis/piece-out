package main.modele.outils;


import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.image.*;

public class ImgEdit {

    public static BufferedImage rotateImg(BufferedImage img, int angle){
        int w = img.getWidth(), h = img.getHeight();
        BufferedImage newImg = new BufferedImage(h, w, img.getType());
        Graphics2D g2D = newImg.createGraphics();

        
        g2D.rotate(Math.toRadians(angle), w/2, h/2);
        g2D.drawImage(img, 0, 0, null);
        g2D.dispose();
        
        return newImg;
    }
    
}
