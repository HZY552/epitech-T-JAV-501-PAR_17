package main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import javax.swing.JPanel;

public class GameScreen extends JPanel{
    protected BufferedImage Img;
    protected ArrayList<BufferedImage> sprites = new ArrayList<>();
    private long time;
    private int frame;

    GameScreen(BufferedImage img){
        this.Img = img;
        loadSprites();

    }
    
    private void loadSprites(){
        for(int y = 0; y<3;y++){
            for (int x = 0; x<10; x++ ){
                sprites.add(Img.getSubimage(x*32, y*32, 32, 32));
            }
        }
    }
    
    public void paintComponent(Graphics G){
        super.paintComponent(G);

        for (int y = 0 ; y<20; y++){
            for (int x = 0; x<20; x++){
                G.drawImage(sprites.get(9), x*32, y*32, null);
            }
        }
        
        FPS();

        //repaint(); // call paintComponenet all the time
    }

    private void FPS(){
        frame++;
        if(System.currentTimeMillis() - time >=1000){
            System.out.println("FPS: "+frame);
            frame = 0;
            time = System.currentTimeMillis();
        }
    }
}
