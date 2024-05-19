package main.controleur;

import main.modele.*;
import main.modele.figures.SymmetryDecorator.SymmetryAxis;

import java.io.*;
import java.util.*;
import java.awt.geom.*;
import java.awt.Graphics2D;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class ImageManager {

    private Model model;
    private String[] imgInPuzzleKeys;
    private BufferedImage spriteSheet;
    private BufferedImage[] imgInPuzzleTab;
    protected BufferedImage[] iRotationsImgs = new BufferedImage[2];
    protected HashMap<String, BufferedImage> figuresImg = new HashMap<>();

    public ImageManager(Model model) {
        this.model = model;
        imgInPuzzleKeys = model.getImagesKeys();
        spriteSheet = ImageManager.getSpriteSheet();
        createTiles();
        fillImgInPuzzleTab();
    }

    private void fillImgInPuzzleTab() {
        imgInPuzzleTab = new BufferedImage[imgInPuzzleKeys.length];
        for (int i = 0; i < imgInPuzzleTab.length; i++) {
            String key = imgInPuzzleKeys[i];
            if (figuresImg.containsKey(key)) {
                BufferedImage img = figuresImg.get(key);
                imgInPuzzleTab[i] = img;
            }
        }
    }

    private void createTiles() {

        // O
        BufferedImage sprite = getSprite(0, 0, 50, 50, 50, 50);
        figuresImg.put(Tiles.O_UD, sprite);
        sprite = getSprite(1, 0, 50, 50, 50, 50);
        figuresImg.put(Tiles.O_LR, sprite);
        sprite = getSprite(2, 0, 50, 50, 50, 50);
        figuresImg.put(Tiles.O_4D, sprite);
        sprite = getSprite(3, 0, 50, 50, 50, 50);
        figuresImg.put(Tiles.O_TILE, sprite);

        // I translation et rotation
        sprite = getSprite(0, 1, 50, 150, 50, 50);
        // sprite = ImgEdit.rotateImg(sprite, 90);
        figuresImg.put(Tiles.I_R_UD, sprite);
        sprite = getSprite(1, 1, 150, 50, 50, 50);
        figuresImg.put(Tiles.I_R_LR, sprite);
        // L translation
        sprite = getSprite(0, 2, 50, 150, 50, 50);

        // T rotatation
        sprite = getSprite(1, 1, 100, 150, 150, 350);
        figuresImg.put(Tiles.T_R, sprite);
        // T rotatation translation
        sprite = getSprite(1, 2, 100, 150, 150, 250);
        figuresImg.put(Tiles.T_R_UD, sprite);
        sprite = getSprite(1, 1, 100, 150, 150,500);
        figuresImg.put(Tiles.T_R1_UD, sprite);
        // T symétrie
        sprite = getSprite(1, 1, 150, 100, 300, 2000);
        sprite = ImageManager.rotateImg(sprite, 270);
        figuresImg.put(Tiles.T_S4_UD, sprite);

        // L rotation
        sprite = getSprite(1, 2, 150, 100, 100, 350);
        figuresImg.put(Tiles.L_R, sprite);
        sprite = getSprite(1, 1, 100, 150, 250, 650);
        figuresImg.put(Tiles.L_R2, sprite);

        sprite = getSprite(1, 1, 100, 150, 250, 800);
        figuresImg.put(Tiles.L_R_UD, sprite);
        sprite = getSprite(1, 1, 150, 100, 100, 850);
        figuresImg.put(Tiles.L_R_LR, sprite);
        sprite = getSprite(1, 1, 150, 100, 350, 850);
        figuresImg.put(Tiles.L_R3_LR, sprite);
        // L symetrie
        sprite = getSprite(1, 1, 100, 150, 100, 1700);
        figuresImg.put(Tiles.L_S_R, sprite);
        sprite = getSprite(0, 1, 100, 150, 100, 1700);
        figuresImg.put(Tiles.L_S_L, sprite);

        sprite = getSprite(0, 1, 100, 150, 100, 1850);
        figuresImg.put(Tiles.Z_LR, sprite);

        // J symetrie
        sprite = getSprite(1, 1, 100, 150, 200, 1700);
        figuresImg.put(Tiles.J_S_L, sprite);
        // J rotation 
        sprite = getSprite(1, 1, 100, 150, 250, 1550);
        figuresImg.put(Tiles.J_R3_UD, sprite);

    }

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

    public static BufferedImage symmetryImg(BufferedImage img, SymmetryAxis axis) {
        int w = img.getWidth();
        int h = img.getHeight();

        // Créer une nouvelle image pour stocker l'image symétrique
        BufferedImage newImg = new BufferedImage(w, h, img.getType());
        Graphics2D g2D = newImg.createGraphics();

        // Créer une transformation d'affinité pour effectuer la symétrie
        AffineTransform at = new AffineTransform();
        if (axis == SymmetryAxis.HORIZONTAL) {
            at.scale(1, -1);
            at.translate(0, -h);
        } else if (axis == SymmetryAxis.VERTICAL) {
            at.scale(-1, 1);
            at.translate(-w, 0);
        }
        // Appliquer la transformation à l'image
        g2D.setTransform(at);
        g2D.drawImage(img, 0, 0, null);
        g2D.dispose();

        return newImg;
    }

    public static BufferedImage getSpriteSheet() {
        String imgPath = "../src/res/figuresSprites/figuresSheet2.png";
        BufferedImage img = null;
        try {
            File file = new File(imgPath);
            if (file.exists()) {
                img = ImageIO.read(file);
            } else {
                System.out.println("File not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return img;
    }

    public static BufferedImage getBackgroundImg() {
        String imgPath = "../src/res/figuresSprites/background.png";
        BufferedImage img = null;
        try {
            File file = new File(imgPath);
            if (file.exists()) {
                img = ImageIO.read(file);
            } else {
                System.out.println("File not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return img;
    }

    private BufferedImage getSprite(int x, int y, int width, int height, int scale1, int scale2) {
        return spriteSheet.getSubimage(x * scale1, y * scale2, width, height);
    }

    public BufferedImage[] getImgInPuzzleTab() {
        return imgInPuzzleTab;
    }

    public HashMap<String, BufferedImage> getFiguresImg() {
        return figuresImg;
    }

    public static class Tiles {
        public static final String O_UD = "O_UD";
        public static final String O_LR = "O_LR";
        public static final String O_4D = "O_4D";
        public static final String O_TILE = "O_TILE";

        public static final String I_UD = "I_UD";
        public static final String I_LR = "I_LR";
        public static final String I_R_UD = "I_R_UD";
        public static final String I_R_LR = "I_R_LR";

        public static final String T_R = "T_R";
        public static final String T_R_LR = "T_R_LR";
        public static final String T_R_UD = "T_R_UD";
        public static final String T_R1_UD = "T_R1_UD";
        public static final String T_S4_UD = "T_S4_UD";

        public static final String L_R = "L_R";
        public static final String L_R2 = "L_R2";
        public static final String L_R_UD = "L_R_UD";
        public static final String L_R_LR = "L_R_LR";
        public static final String L_R3_LR = "L_R3_LR";
        public static final String L_S_L = "L_S_L";
        public static final String L_S_R = "L_S_R";

        public static final String Z_LR = "Z_LR";

        public static final String J_S_L = "J_S_L";
        public static final String J_R3_UD = "J_R3_UD";


    }

}
