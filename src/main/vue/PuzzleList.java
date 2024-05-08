package main.vue;

import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class PuzzleList extends JPanel {

    public static Game window;
    private static ImageIcon image;

    public JLabel imageLabel;
    JPanel image1Panel = new JPanel();
    JPanel image2Panel = new JPanel();
    JPanel image3Panel = new JPanel();
    JPanel image4Panel = new JPanel();
    JPanel image5Panel = new JPanel();
    JPanel image6Panel = new JPanel();

    /**
     * Constructeur de la classe {@code GameScreen}.
     */
    public PuzzleList(Game window) {
        this.window = window;


        image1Panel.setBounds(75, 75, 300, 200);
        image1Panel.setBackground(Color.BLACK);
        imageLabel = new JLabel();
        image = new ImageIcon("ressources/puzzle1.png");
        imageLabel.setIcon(image);
        image1Panel.add(imageLabel);

        image2Panel.setBounds(450, 75, 300, 200);
        image2Panel.setBackground(Color.BLACK);
        imageLabel = new JLabel();
        image = new ImageIcon("ressources/puzzle2.png");
        imageLabel.setIcon(image);
        image2Panel.add(imageLabel);

        image3Panel.setBounds(825, 75, 300, 200);
        image3Panel.setBackground(Color.BLACK);
        imageLabel = new JLabel();
        image = new ImageIcon("ressources/puzzle3.png");
        imageLabel.setIcon(image);
        image3Panel.add(imageLabel);

        image4Panel.setBounds(75, 350, 300, 200);
        image4Panel.setBackground(Color.BLACK);
        imageLabel = new JLabel();
        image = new ImageIcon("ressources/puzzle4.png");
        imageLabel.setIcon(image);
        image4Panel.add(imageLabel);

        image5Panel.setBounds(450, 350, 300, 200);
        image5Panel.setBackground(Color.BLACK);
        imageLabel = new JLabel();
        image = new ImageIcon("ressources/puzzle5.png");
        imageLabel.setIcon(image);
        image5Panel.add(imageLabel);

        image6Panel.setBounds(825, 350, 214, 154);
        image6Panel.setBackground(Color.BLACK);
        imageLabel = new JLabel();
        image = new ImageIcon("ressources/puzzle6.png");
        imageLabel.setIcon(image);
        image6Panel.add(imageLabel);

        image1Panel.addMouseListener(new CustomMouseListener("Action 1"));
        image2Panel.addMouseListener(new CustomMouseListener("Action 2"));
        image3Panel.addMouseListener(new CustomMouseListener("Action 3"));
        image4Panel.addMouseListener(new CustomMouseListener("Action 4"));
        image5Panel.addMouseListener(new CustomMouseListener("Action 5"));
        image6Panel.addMouseListener(new CustomMouseListener("Action 6"));


        PuzzlesScreen.getInstance().add(image1Panel);
        PuzzlesScreen.getInstance().add(image2Panel);
        PuzzlesScreen.getInstance().add(image3Panel);
        PuzzlesScreen.getInstance().add(image4Panel);
        PuzzlesScreen.getInstance().add(image5Panel);
        PuzzlesScreen.getInstance().add(image6Panel);

    }


    // Custom MouseListener class to handle mouse events
    static class CustomMouseListener implements MouseListener {
        private String action;

        public CustomMouseListener(String action) {
            this.action = action;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            JLabel imageLabel = new JLabel(action);
            // Action correspondant au JLabel
            //System.out.println(action);
            // Action specific
            switch (action) {
                case "Action 1":
                    // Action for Label 1
                    try {
                        char[][] puzzle = PuzzleLoader.loadPuzzle("ressources/puzzle1.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JPanel puzzle1 = new JPanel();
                        puzzle1.add(puzzleLoader);
                        window.showGrid(puzzle1);
                    } catch (FileNotFoundException exp) {
                        exp.printStackTrace();
                    }
                    break;
                case "Action 2":
                    // Action for Label 2
                    try {
                        char[][] puzzle = PuzzleLoader.loadPuzzle("ressources/puzzle2.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800, 600);
                        frame.setResizable(false);
                        frame.getContentPane().add(puzzleLoader);
                        frame.setVisible(true);
                    } catch (FileNotFoundException exp) {
                        exp.printStackTrace();
                    }
                    break;
                case "Action 3":
                    // Action for Label 3
                    try {
                        char[][] puzzle = PuzzleLoader.loadPuzzle("ressources/puzzle3.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800, 600);
                        frame.setResizable(false);
                        frame.getContentPane().add(puzzleLoader);
                        frame.setVisible(true);
                    } catch (FileNotFoundException exp) {
                        exp.printStackTrace();
                    }
                    break;
                case "Action 4":
                    // Action for Label 4
                    try {
                        char[][] puzzle = PuzzleLoader.loadPuzzle("ressources/puzzle4.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800, 600);
                        frame.setResizable(false);
                        frame.getContentPane().add(puzzleLoader);
                        frame.setVisible(true);
                    } catch (FileNotFoundException exp) {
                        exp.printStackTrace();
                    }
                    break;
                case "Action 5":
                    // Action for Label 5
                    try {
                        char[][] puzzle = PuzzleLoader.loadPuzzle("ressources/puzzle5.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800, 600);
                        frame.setResizable(false);
                        frame.getContentPane().add(puzzleLoader);
                        frame.setVisible(true);
                    } catch (FileNotFoundException exp) {
                        exp.printStackTrace();
                    }
                    break;
                case "Action 6":
                    // Action for Label 6
                    try {
                        char[][] puzzle = PuzzleLoader.loadPuzzle("ressources/puzzle6.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800, 600);
                        frame.setResizable(false);
                        frame.getContentPane().add(puzzleLoader);
                        frame.setVisible(true);
                    } catch (FileNotFoundException exp) {
                        exp.printStackTrace();
                    }
                    break;
                default:
                    break;
            }
        }

        @Override
        public void mousePressed(MouseEvent e) {
        }

        @Override
        public void mouseReleased(MouseEvent e) {
        }

        @Override
        public void mouseEntered(MouseEvent e) {
        }

        @Override
        public void mouseExited(MouseEvent e) {
        }
    }


}