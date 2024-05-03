package main.modele.outils;

import java.awt.geom.*;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;


public class ImgEdit {
   

    public static BufferedImage rotateImg(BufferedImage img, int angle) {
        int w = img.getWidth();
        int h = img.getHeight();

        // Calculer les dimensions de la nouvelle image après rotation sans déformation
        double sin = Math.abs(Math.sin(Math.toRadians(angle)));
        double cos = Math.abs(Math.cos(Math.toRadians(angle)));
        int newW = (int) Math.floor(w * cos + h * sin);
        int newH = (int) Math.floor(h * cos + w * sin);

        // Créer une nouvelle image pour stocker l'image tournée
        BufferedImage newImg = new BufferedImage(newW, newH, img.getType());
        Graphics2D g2D = newImg.createGraphics();

        // Créer une transformation d'affinité pour effectuer la rotation
        AffineTransform at = new AffineTransform();
        at.translate((newW - w) / 2, (newH - h) / 2); // Déplacer l'image au centre
        at.rotate(Math.toRadians(angle), w / 2.0, h / 2.0); // Tourner l'image autour de son centre

        // Appliquer la transformation à l'image
        g2D.setTransform(at);
        g2D.drawImage(img, 0, 0, null);
        g2D.dispose();

        return newImg;
    }
    
}
