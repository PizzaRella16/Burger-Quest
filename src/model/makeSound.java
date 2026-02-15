package model;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class makeSound {
    private Clip clip;
    public void playSound(File file) throws LineUnavailableException, UnsupportedAudioFileException, IOException{
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }

        AudioInputStream ais = AudioSystem.getAudioInputStream(file);
        clip = AudioSystem.getClip();
        clip.open(ais);
        clip.start();
    }
}
