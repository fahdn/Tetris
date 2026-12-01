/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import java.io.File;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;

/**
 *
 * @author USER
 */
public class Sound {
    Clip musicClip;
    URL url[] = new URL[10];

    public Sound() {
        
        url[0] = getClass().getResource("white-labyrinth-active.wav");
        url[1] = getClass().getResource("delete line.wav");
        url[2] = getClass().getResource("gameover.wav");
        url[3] = getClass().getResource("rotation.wav");
        url[4] = getClass().getResource("touch floor.wav");
        
    }
    public void play(int i, boolean music){
        try {
            
            AudioInputStream ais = AudioSystem.getAudioInputStream(url[i]);
            Clip clip = AudioSystem.getClip();
            if (music)
                musicClip = clip;
            clip.open(ais);
            clip.addLineListener(new LineListener() {
                @Override
                public void update(LineEvent event) {
                    if (event.getType() == LineEvent.Type.STOP)
                        clip.close();
                }
            });
            ais.close();
            clip.start();
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
        }
    }
    
    public void loop(){
        musicClip.loop(Clip.LOOP_CONTINUOUSLY);
    }
    public void stop(){
        musicClip.stop();
        musicClip.close();
    }
    
}
