package main;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

public class GameScreen extends JPanel{
    GameScreen(){

    }
    
    public void paintComponent(Graphics G){
        super.paintComponent(G);
        G.setColor(Color.GREEN);

        for(int y = 0; y<20;y++){
            for (int x = 0; x<20; x++ ){
                G.fillRect(x*32, y*32, 32, 32);
            }
        }

    }
}
