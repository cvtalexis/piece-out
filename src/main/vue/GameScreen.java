package main.vue;
import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.RescaleOp;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static main.vue.PuzzleLoader.loadPuzzle;

public class GameScreen extends JPanel {

    private Game game;

    public static JFrame playWindow = new JFrame();
    private static ImageIcon image;
    private JLabel label;

    public JButton play = new JButton("Start");
    public JButton settings = new JButton("Settings");
    public JButton quit = new JButton("Quit");

    public JMenuBar playBar = new JMenuBar();

    public JMenu backToMainMenu = new JMenu("Retour");
    public JMenuItem backToMainMenuitem = new JMenuItem("Retour à la fenêtre principale");

    public JMenu helpMenu = new JMenu("Help");
    public JMenuItem helpMenuItem = new JMenuItem("Help");

    private Dimension size;

    private boolean soundEnabled = true; // Variable pour suivre l'état du son
    private Clip clip; // Clip pour la lecture audio

    //public Rectangle[] rectangles;
    public int selectedRectangleIndex = -1;

    public Rectangle rectangle;
    public PuzzleLoader puzzleLoader;
    public Container imageCon;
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
    public  GameScreen(Game game) {
        this.game = game;
        try {
            String url ="ressources/PieceOutMenu.PNG";
            image = new ImageIcon(url);
            label = new JLabel(image);
            play.setBounds(300, 100, 75, 25);
            label.add(play);
            settings.setBounds(600, 100, 105, 25);
            label.add(settings);
            quit.setBounds(900, 100, 75, 25);
            label.add(quit);
        } catch (Exception e) {
            System.out.println("L'image est introuvable");
        }
        add(label);
        setSize(game.getWidth(), game.getHeight());
        play.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                playWindow.setTitle("Piece-Out");
                playWindow.setSize(Game.window.getWidth(), Game.window.getHeight());
                playWindow.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
                playWindow.setResizable(false);
                playWindow.setLayout(null);
                playWindow.getContentPane().setBackground(Color.BLACK);
                imageCon = playWindow.getContentPane();

                //Création de six pannels avec les différentes images

                image1Panel.setBounds(75,75,300,200);
                image1Panel.setBackground(Color.BLACK);
                imageLabel = new JLabel();
                image = new ImageIcon("ressources/puzzle1.png");
                imageLabel.setIcon(image);
                image1Panel.add(imageLabel);

                image2Panel.setBounds(450,75,300,200);
                image2Panel.setBackground(Color.BLACK);
                imageLabel = new JLabel();
                image = new ImageIcon("ressources/puzzle2.png");
                imageLabel.setIcon(image);
                image2Panel.add(imageLabel);

                image3Panel.setBounds(825,75,300,200);
                image3Panel.setBackground(Color.BLACK);
                imageLabel = new JLabel();
                image = new ImageIcon("ressources/puzzle3.png");
                imageLabel.setIcon(image);
                image3Panel.add(imageLabel);

                image4Panel.setBounds(75,350,300,200);
                image4Panel.setBackground(Color.BLACK);
                imageLabel = new JLabel();
                image = new ImageIcon("ressources/puzzle4.png");
                imageLabel.setIcon(image);
                image4Panel.add(imageLabel);

                image5Panel.setBounds(450,350,300,200);
                image5Panel.setBackground(Color.BLACK);
                imageLabel = new JLabel();
                image = new ImageIcon("ressources/puzzle5.png");
                imageLabel.setIcon(image);
                image5Panel.add(imageLabel);

                image6Panel.setBounds(825,350,214,154);
                image6Panel.setBackground(Color.BLACK);
                imageLabel = new JLabel();
                image = new ImageIcon("ressources/puzzle6.png");
                imageLabel.setIcon(image);
                image6Panel.add(imageLabel);
                imageCon.add(image1Panel);
                imageCon.add(image2Panel);
                imageCon.add(image3Panel);
                imageCon.add(image4Panel);
                imageCon.add(image5Panel);
                imageCon.add(image6Panel);

                backToMainMenu.setMenuLocation(30, 0);
                backToMainMenu.add(backToMainMenuitem);
                helpMenu.setMenuLocation(35, 50);
                helpMenu.add(helpMenuItem);
                playBar.add(backToMainMenu, helpMenu);
                playWindow.setJMenuBar(playBar);

                playWindow.setVisible(true);
                Game.window.dispose();
            }
        });

        image1Panel.addMouseListener(new CustomMouseListener("Action 1"));
        image2Panel.addMouseListener(new CustomMouseListener("Action 2"));
        image3Panel.addMouseListener(new CustomMouseListener("Action 3"));
        image4Panel.addMouseListener(new CustomMouseListener("Action 4"));
        image5Panel.addMouseListener(new CustomMouseListener("Action 5"));
        image6Panel.addMouseListener(new CustomMouseListener("Action 6"));


        quit.addActionListener( (event) -> {Game.window.dispose(); System.exit(0);});

        backToMainMenuitem.addActionListener((event) -> {
            playWindow.dispose();
            Game.window.setVisible(true);
        });

        // Gestionnaire d'événements pour le bouton "Settings"
        settings.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Afficher une boîte de dialogue pour activer ou désactiver le son
                int choice = JOptionPane.showConfirmDialog(null, "Voulez-vous activer le son ?", "Settings", JOptionPane.YES_NO_OPTION);

                // Mettre à jour l'état du son en fonction du choix de l'utilisateur
                if (choice == JOptionPane.YES_OPTION) {
                    soundEnabled = true;
                    String url = "ressources/AMBForst_Foret (ID 0100)_LS.wav";
                    playSound(url); // Lecture du son
                } else {
                    soundEnabled = false;
                    stopSound(); // Arrêter la lecture du son
                }
            }
        });
    }


    // Méthode pour lire le son
    private void playSound(String soundFile) {
        try {
            File file = new File(soundFile);
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
            e.printStackTrace();
        }
    }

    // Méthode pour arrêter la lecture du son
    private void stopSound() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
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
                        char[][] puzzle = loadPuzzle("ressources/puzzle1.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800,600);
                        frame.setResizable(false);
                        frame.getContentPane().add(puzzleLoader);
                        frame.setVisible(true);
                    } catch (FileNotFoundException exp) {
                        exp.printStackTrace();
                    }
                    break;
                case "Action 2":
                    // Action for Label 2
                    try {
                        char[][] puzzle = loadPuzzle("ressources/puzzle2.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800,600);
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
                        char[][] puzzle = loadPuzzle("ressources/puzzle3.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800,600);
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
                        char[][] puzzle = loadPuzzle("ressources/puzzle4.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800,600);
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
                        char[][] puzzle = loadPuzzle("ressources/puzzle5.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800,600);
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
                        char[][] puzzle = loadPuzzle("ressources/puzzle6.txt");
                        PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                        JFrame frame = new JFrame("Piece Out Puzzle");
                        frame.setSize(800,600);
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
        public void mousePressed(MouseEvent e) {}

        @Override
        public void mouseReleased(MouseEvent e) {}

        @Override
        public void mouseEntered(MouseEvent e) {}

        @Override
        public void mouseExited(MouseEvent e) {}
    }

    /*@Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, 100, 200);
    }*/

}