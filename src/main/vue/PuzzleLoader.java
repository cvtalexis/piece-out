package main.vue;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PuzzleLoader extends JPanel {
    private final char[][] puzzle;

    public PuzzleLoader(char[][] puzzle) {
        this.puzzle = puzzle;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int tileSize = 50; // Taille d'une pièce en pixels
        for (int i = 0; i < puzzle.length; i++) {
            for (int j = 0; j < puzzle[i].length; j++) {
                if (puzzle[i][j] == '1') {
                    g.setColor(Color.RED); // Couleur pour une case remplie
                } else if (puzzle[i][j] == '2') {
                    g.setColor(Color.WHITE);
                } else if (puzzle[i][j] == '3') {
                    g.setColor(Color.GREEN);
                }  else if (puzzle[i][j] == '4') {
                    g.setColor(Color.MAGENTA);

                } else  if (puzzle[i][j] == 'x'){
                    g.setColor(Color.PINK);
                } else {
                    g.setColor(Color.CYAN);
                }
                g.fillRect(j * tileSize, i * tileSize, tileSize, tileSize); // Dessine une case
                //g.setColor(Color.BLACK); // Couleur pour les contours
                g.drawRect(j * tileSize, i * tileSize, tileSize, tileSize); // Dessine le contour de la case
            }
        }
    }

    public static char[][] loadPuzzle(String filename) throws FileNotFoundException {
        File file = new File(filename);
        Scanner scanner = new Scanner(file);
        List<String> lines = new ArrayList<>();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            lines.add(line);
        }
        scanner.close();
        char[][] puzzle = new char[lines.size()][lines.get(0).length()];
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            for (int j = 0; j < line.length(); j++) {
                puzzle[i][j] = line.charAt(j) ;
            }
        }
        return puzzle;
    }
}


