package main;


import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author USER
 */
public class KeyHandler implements KeyListener{
    public static boolean upPressed, downPressed, 
            leftPressed, rightPressed, pausePressed;
   
    @Override
    public void keyPressed(KeyEvent ke) {
        int code = ke.getKeyCode();
        switch(code){
            case KeyEvent.VK_NUMPAD0:
                upPressed = true;
                break;
            case KeyEvent.VK_LEFT:
                leftPressed = true;
                break;
            case KeyEvent.VK_DOWN:
                downPressed = true;
                break;
            case KeyEvent.VK_RIGHT:
                rightPressed = true;
                break;
            case KeyEvent.VK_SPACE:
                if (pausePressed){
                    GamePanel.music.play(0, true);
                    GamePanel.music.loop();
                }
                pausePressed = !pausePressed;
                GamePanel.music.stop();
                break;
        }
        
        
    }
    
    

    
    
    // NEVER USED
    @Override
    public void keyReleased(KeyEvent ke) {}
     @Override
    public void keyTyped(KeyEvent ke) {}

}
