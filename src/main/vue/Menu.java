package main.vue;


import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.*;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class Menu extends JPanel {
    public Game window;
    public JButton playButton;
    public ImageIcon start;
    public JButton settingsButton;
    public ImageIcon settings;
    public JButton quitButton;
    public ImageIcon quit;
    public JButton backButton;
    public ImageIcon back;
    JPanel menuBoutons = new JPanel();
    Image menu;
    public String Base = "ressources/";
    private boolean soundEnabled = true; // Variable pour suivre l'état du son
    private Clip clip; // Clip pour la lecture audio

    PuzzleList p1 = new PuzzleList(window);


    public Menu(Game window) {
        this.window = window;
        start = new ImageIcon(Base + "Play.png");
        playButton = new JButton(start);

        settings = new ImageIcon(Base + "Settings.png");
        settingsButton = new JButton(settings);

        quit = new ImageIcon(Base + "Quit.png");
        quitButton = new JButton(quit);

        back = new ImageIcon(Base + "Back.png");
        backButton = new JButton(back);


        menuBoutons.setPreferredSize(new Dimension(180, 600));
        menuBoutons.setBorder(new EmptyBorder(30, 0, 30, 25));
        menuBoutons.setLayout(new BoxLayout(menuBoutons,BoxLayout.Y_AXIS));

        menuBoutons.add(playButton);
        menuBoutons.add(Box.createRigidArea(new Dimension(0, 30)));
        menuBoutons.add(settingsButton);
        menuBoutons.add(Box.createRigidArea(new Dimension(0, 30)));
        menuBoutons.add(backButton);
        menuBoutons.add(Box.createRigidArea(new Dimension(0, 30)));
        menuBoutons.add(quitButton);


        menu = new ImageIcon(Base + "Menu.png").getImage();

        add(menuBoutons);
        PuzzlesScreen.getInstance().addPuzzleLists(p1);

        //action listener des boutons

        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                window.showPuzzlesScreen(); // Afficher le panneau des puzzles
            }
        });

        //backButton = new JButton("Retour");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Revenir au panneau précédent en utilisant la méthode de la fenêtre
                window.showPreviousPanel();
                //window.showGameScreen();

            }
        });


        quitButton.addActionListener( (event) -> {window.dispose(); System.exit(0);});

        /*settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Afficher une boîte de dialogue pour activer ou désactiver le son
                int choice = JOptionPane.showConfirmDialog(null, "Voulez-vous activer le son ?", "Settings", JOptionPane.YES_NO_OPTION);
                String url = Base + "gamesounds.wav";
                playSound(url); // Lecture du son
                // Mettre à jour l'état du son en fonction du choix de l'utilisateur
                if (choice == JOptionPane.YES_OPTION) {
                    soundEnabled = true;
                } else {
                    soundEnabled = false;
                    stopSound(); // Arrêter la lecture du son
                }
            }
        });*/


        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Afficher une boîte de dialogue pour activer ou désactiver le son
                int choice = JOptionPane.showConfirmDialog(null, "Voulez-vous activer le son ?", "Settings", JOptionPane.YES_NO_OPTION);
                // Mettre à jour l'état du son en fonction du choix de l'utilisateur
                if (choice == JOptionPane.YES_OPTION) {
                    soundEnabled = true;
                    String url = Base + "gamesounds.wav";
                    playSound(url); // Lecture du son
                } else {
                    soundEnabled = false;
                    stopSound(); // Arrêter la lecture du son
                }
            }
        });

    }

    public void paint (Graphics g) {
        super.paint(g);
        Graphics2D g2D = (Graphics2D) g;
        g2D.drawImage(menu,0,0,null);

    }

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

}


