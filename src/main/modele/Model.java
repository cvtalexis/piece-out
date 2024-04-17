package main.modele;

import java.io.*;
import java.util.*;

public class Model {

    public static int[] puzzleDimensions(String puzzleConfig) {
        int[] dimension = new int[2];
        File file = new File(puzzleConfig);

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.contains("columns")) {
                    int largeur = Integer.parseInt(line.split(":")[1].trim());
                    dimension[0] = largeur;
                } else if (line.contains("rows")) {
                    int hauteur = Integer.parseInt(line.split(":")[1].trim());
                    dimension[1] = hauteur;

                } else if (line.contains("--")) {
                    break;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichier introuvable");
            e.printStackTrace();
        }
        return dimension;

    }

    public static int[][] puzzleReader(String puzzleConfig) {
        int largeur = puzzleDimensions(puzzleConfig)[0];
        int hauteur = puzzleDimensions(puzzleConfig)[1];
        int[][] puzzle = new int[hauteur][largeur];
        File file = new File(puzzleConfig);
        boolean startReading = false;

        try (Scanner sc = new Scanner(file)) {
            int j = 0;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.contains("--")) {
                    startReading = true;
                    continue;
                }

                if (startReading) {
                    int[] ligne = new int[largeur];
                    char[] tab = line.toCharArray();
                    for (int i = 0; i < tab.length; i++) {
                        if (tab[i] == 'D') {
                            ligne[i] = -1;
                        } else {
                            ligne[i] = Character.getNumericValue(tab[i]);

                        }
                    }
                    puzzle[j] = ligne;
                    j++;
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Fichier introuvable");
            e.printStackTrace();

        }
        return puzzle;
    }

    /* 
    public static void main(String[] args) {
        int[] dimension = puzzleDimensions("src/res/puzzle2.txt");
        System.out.println("Largeur: " + dimension[0] + " Hauteur: " + dimension[1]);

        int[][] p = puzzleReader("src/res/puzzle2.txt");
        for (int i = 0; i < p.length; i++) {
            for (int j = 0; j < p[0].length; j++) {
                System.out.print(p[i][j]);
            }
            System.out.println();
        }
    }
    */

}
