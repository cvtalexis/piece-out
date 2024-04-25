package main.controleur;

import main.modele.*;
import main.modele.outils.ImgEdit;
import main.modele.figures.*;

import java.io.*;
import java.util.*;
import javax.imageio.ImageIO;


import java.awt.image.BufferedImage;

public class ImageManager {

    private BufferedImage spriteSheet;

    private Model model;

    protected HashMap<String, BufferedImage> figuresImg = new HashMap<>();
    

    private String[] imgInPuzzleKeys;
    private BufferedImage[] imgInPuzzleTab;
    protected BufferedImage[] iRot = new BufferedImage[2];

    public ImageManager(Model model) {
        this.model = model;
        imgInPuzzleKeys = model.getImagesKeys();
        loadSpriteSheet();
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

    // ecrire une autre avec le chemin du sprite qu'on veut
    private void loadSpriteSheet() {
        spriteSheet = ImageManager.getSpriteSheet();
    }

    private void createTiles() {
        BufferedImage sprite = getSprite(0, 0, 50, 50, 50, 50);
        figuresImg.put(Tiles.O_UD, sprite);
        sprite = ImgEdit.rotateImg(sprite, 90);
        sprite = getSprite(1, 0, 50, 50, 50, 50);
        figuresImg.put(Tiles.O_LR, sprite);
        sprite = getSprite(2, 0, 50, 50, 50, 50);
        figuresImg.put(Tiles.O_4D, sprite);
        sprite = getSprite(3, 0, 50, 50, 50, 50);
        figuresImg.put(Tiles.O_TILE, sprite);

        sprite = getSprite(0, 1, 50, 150, 50, 50);
        figuresImg.put(Tiles.I_R_UD, sprite);
        sprite = getSprite(1, 1, 150, 50, 50, 50);
        figuresImg.put(Tiles.I_R_LR, sprite);

        //sprite = getSprite(1, 0, 100, 150, 150, 100);
        //figuresImg.put(Tiles.T_R, sprite);

    }

   

    public static BufferedImage getSpriteSheet(){
        //String imgPath = "src/res/figuresSprites/O.png";
        //String imgPath = "src/res/figuresSprites/Trotation.png";
        String imgPath = "src/res/figuresSprites/O_Irotationtranslation.png";


        BufferedImage img = null; 
        try {
            File file = new File(imgPath);
            if (file.exists()) {
                img = ImageIO.read(file);
            }else{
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
    }

}
