package main.vue.utils;

import javax.sound.sampled.*;
import java.io.*;

public class SoundPlayer {
    private static final String SOUND_PATH = "../src/res/audios/" ;
    private static Clip clip;
    private static String audioFile;



    public static void playAudio(String audioName){
        try {
            audioFile = audioName;
            File soundFile = new File(SOUND_PATH + audioName);
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(soundFile);
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }

    }

    public static void stopAudio(){
        if (clip != null) {
            clip.stop();
        }
    }




    
}
