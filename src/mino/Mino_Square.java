/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mino;

import java.awt.Color;

/**
 *
 * @author USER
 */
public class Mino_Square extends Mino {

    public Mino_Square() {
        create(Color.yellow);
    }
    
    public void setXY(int x, int y){
        // o o
        // o o
        //  
        b[0].x = x; // This one is the core (middle block)
        b[0].y = y;
        
        b[1].x = b[0].x;
        b[1].y = b[0].y+ Block.SIZE;
        
        b[2].x = b[0].x + Block.SIZE;
        b[2].y = b[0].y ;
        
        b[3].x = b[0].x + Block.SIZE;
        b[3].y = b[0].y + Block.SIZE;
        
    }

    @Override
    public void getDirection1() {
        
    }

    @Override
    public void getDirection2() {
        
    }

    @Override
    public void getDirection3() {
        
    }

    @Override
    public void getDirection4() {
        
    }
    
    
}
