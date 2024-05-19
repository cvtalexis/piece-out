package main.modele;

import java.io.*;
import java.util.*;

import main.modele.figures.*;

/**
 * La classe Model représente le modèle du puzzle dans le jeu.
 * Elle est responsable de la lecture de la configuration du puzzle à partir
 * d'un fichier
 * et de la création de la structure de données nécessaire pour représenter le
 * puzzle.
 * Le modèle contient des informations sur les dimensions du puzzle, les figures
 * du puzzle,
 * les décorateurs de chaque figure, ainsi que la forme gagnante du puzzle.
 */
public class Model {
    private Figure[] figures; // figures du puzzle
    private String[] imagesKeys; // sprites des figures du puzzle

    // décorateurs de chaque figure du puzzle (dans l'ordre), séparés par un espace
    private ArrayList<String> decorators;
    private int[] dimensions; // dimensions du puzzle (largeur, hauteur, nombre de figures)
    private FigureInterface winShape;
    private int[] rotations; // formes de rotation de chaque figure du puzzle, représentées par des entiers

    /**
     * Constructeur de la classe Model.
     * Initialise le modèle en lisant la configuration du puzzle à partir du fichier
     * spécifié.
     * 
     * @param puzzleConfig Le chemin vers le fichier de configuration du puzzle.
     */
    public Model(String puzzleConfig) {
        decorators = new ArrayList<>();
        dimensions = puzzleDimensions(puzzleConfig);
        int nbFig = dimensions[2];
        figures = new Figure[nbFig];
        fillSpriteTab(puzzleConfig, nbFig);
    }

    /**
     * 
     * Analyse la configuration du puzzle à partir du fichier spécifié pour obtenir
     * les dimensions du puzzle et d'autres informations.
     * 
     * @param puzzleConfig Le chemin vers le fichier de configuration du puzzle.
     * @return Un tableau d'entiers contenant les dimensions du puzzle sous la forme
     *         [largeur, hauteur, nombre de figures].
     */
    public int[] puzzleDimensions(String puzzleConfig) {
        int[] dimension = new int[3];
        File file = new File(puzzleConfig);
        int index = 1;

        try (Scanner sc = new Scanner(file)) {

            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                if (line.startsWith("columns")) { // récupérer le nombre de colonnes
                    int largeur = Integer.parseInt(line.split(":")[1].trim());
                    dimension[0] = largeur;

                } else if (line.startsWith("rows")) { // récupérer le nombre de lignes
                    int hauteur = Integer.parseInt(line.split(":")[1].trim());
                    dimension[1] = hauteur;

                } else if (line.startsWith("figures")) { // récupérer le nombre de figures
                    int nbFigures = Integer.parseInt(line.split(":")[1].trim());
                    dimension[2] = nbFigures;
                    rotations = new int[nbFigures];

                } else if (line.startsWith("win shape rotation")) { // récupérer la forme de rotation de la forme
                                                                    // gagnante
                    int winRotation = Integer.parseInt(line.split(":")[1].trim());
                    winShape.setCurrentRotation(winRotation);
                    winShape.setShape(winShape.getShapes()[winRotation]);

                } else if (line.startsWith("win shape")) { // récupérer la forme gagnante
                    String[] parts = line.split(":");
                    String shape = parts[1].trim();
                    winShape = Figure.createFigure(shape);

                } else if (line.startsWith("decorator figure " + index)) { // récupérer les décorateurs de chaque figure
                    String[] parts = line.split(":");
                    String[] decos = Arrays.copyOfRange(parts, 1, parts.length);
                    Collections.addAll(decorators, decos);
                    decorators.add(" "); // Pour ajouter un espace entre les décorateurs
                    index++;

                } else if (line.startsWith("figure ") && line.contains(" rotation")) { // récupérer la forme de rotation
                                                                                       // de chaque figure
                    int figIndex = Integer.parseInt(line.split(" ")[1]) - 1;
                    int rotation = Integer.parseInt(line.split(":")[1].trim());
                    rotations[figIndex] = rotation;

                } else if (line.startsWith("--")) {
                    break;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichier introuvable");
            e.printStackTrace();
        }
        return dimension;
    }

    private void fillSpriteTab(String puzzleConfig, int taille) {
        imagesKeys = new String[taille];
        File file = new File(puzzleConfig);

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.contains("sprites")) {
                    String[] parts = line.split(":");
                    if (taille == 1) {
                        imagesKeys[0] = parts[1];
                    } else {
                        imagesKeys = Arrays.copyOfRange(parts, 1, parts.length);
                    }
                } else if (line.contains("--")) {
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println("Fichier introuvable");
            e.printStackTrace();
        }

    }

    /**
     * 
     * Lit le fichier de configuration du puzzle spécifié et génère une
     * représentation du puzzle sous forme d'un tableau 2D d'entiers.
     * 
     * @param puzzleConfig Le chemin vers le fichier de configuration du puzzle.
     * @return Un tableau 2D d'entiers représentant le puzzle.
     */
    public int[][] puzzleReader(String puzzleConfig) {
        int largeur = dimensions[0];
        int hauteur = dimensions[1];
        int[][] puzzle = new int[hauteur][largeur];
        File file = new File(puzzleConfig);
        boolean startReading = false;

        int indexFig = 0;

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
                        if (charIsFigureType(tab[i])) {
                            String figureName = String.valueOf(tab[i]);
                            figures[indexFig] = Figure.createFigure(figureName); // Créer la figure en fonction de son
                                                                                 // type
                            indexFig++;
                        }
                        ligne[i] = convertCharToInt(tab[i]);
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

    private boolean charIsFigureType(char c) {
        return c == 'I' || c == 'J' || c == 'L' || c == 'O' || c == 'S' || c == 'T' || c == 'Z';
    }

    private static int convertCharToInt(char c) {
        switch (c) {
            case 'D':
                return -1;
            case 'L':
                return 2;
            case 'I':
                return 3;
            case 'O':
                return 4;
            case 'T':
                return 5;
            case 'S':
                return 6;
            case 'Z':
                return 7;
            case 'J':
                return 8;
            default:
                return Character.getNumericValue(c);
        }
    }

    public int[] getRotations() {
        return rotations;
    }

    public Figure[] getFigures() {
        return figures;
    }

    public ArrayList<String> getDecorators() {
        return decorators;
    }

    public int[] getDimensions() {
        return dimensions;
    }

    public FigureInterface getWinShape() {
        return winShape;
    }

    public String[] getImagesKeys() {
        return imagesKeys;
    }

}
