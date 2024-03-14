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

    JFrame playWindow = new JFrame();
    private ImageIcon image;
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
                playWindow.setSize(900,900);
                playWindow.setBackground(Color.CYAN);
                playWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                playWindow.setSize(Game.window.getWidth(), Game.window.getHeight());

                // Crée un panneau pour contenir le bouton et définissez sa couleur de fond
                JPanel contentPane = new JPanel(new BorderLayout());
                contentPane.setBackground(Color.CYAN);

                // Chargement de l'image
                BufferedImage bufferedImage = null;
                try {
                    bufferedImage = ImageIO.read(new File("ressources/P1.png"));
                } catch (IOException ex) {
                    ex.printStackTrace();
                }

                // Création de l'ImageIcon à partir de BufferedImage
                ImageIcon imageIcon = new ImageIcon(bufferedImage);

                // Création du JLabel pour afficher l'image
                JLabel imageLabel = new JLabel(imageIcon);

                // Ajout d'un MouseListener à l'imageLabel
                imageLabel.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {

                        try {
                            char[][] puzzle = loadPuzzle("ressources/puzzle.txt");
                            PuzzleLoader puzzleLoader = new PuzzleLoader(puzzle);
                            JFrame frame = new JFrame("Piece Out Puzzle");
                            frame.setSize(900,900);
                            frame.setResizable(false);
                            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                            frame.getContentPane().add(puzzleLoader);
                            //frame.pack();
                            frame.setVisible(true);
                        } catch (FileNotFoundException exp) {
                            exp.printStackTrace();
                        }

                        System.out.println("Image clicked");
                    }
                });

                contentPane.add(imageLabel);
                playWindow.setContentPane(contentPane);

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

    /*@Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, 100, 200);
    }*/

}