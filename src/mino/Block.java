/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mino;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

/**
 *
 * @author USER
 */
public class Block extends Rectangle {
    
    public int x, y;
    public static int offset = 2;
    public final static int SIZE = 30;
    public Color c;

    public Block(Color c) {
        this.c = c;
    }
    
    public void draw(Graphics2D g2){
        g2.setColor(c);
        g2.fillRect(x-offset, y-offset, SIZE-offset*2, SIZE-offset*2);
    }
}
