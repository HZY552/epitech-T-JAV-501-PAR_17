package main;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

public class Game extends JFrame{
    private GameScreen gs;
    private BufferedImage img;
    private double timePerFrame;
    private double timePerUpdate;
    private long lastFrame;
    private long lastUpdate;

    private int updates;
    private long lastTimeUPS;

    Game(){

        importImg();
        setSize(640,640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        timePerFrame = 1000000000.0 / 120.0; //Pour avoir 120 FPS pour chaque utilisateur
        timePerUpdate = 1000000000.0 / 60.0;  //UPS moves objects checks for events check for collisions must be stable constant

        gs = new GameScreen(img);
        add(gs);
        setVisible(true);

    }
    //make a gameloop to run the game consistently and with the same speed
    
    private void importImg(){
        InputStream is = getClass().getResourceAsStream("/res/spriteatlas.png");
        try{
            this.img = ImageIO.read(is);
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    private void loopGame(){
        while (true) {
            if(System.nanoTime() - lastUpdate >= timePerUpdate){
                updateGame();
                UPS();
            }
            if(System.nanoTime() - lastFrame >= timePerFrame){
                lastFrame = System.nanoTime();
                repaint();
            }
        }
    }
    private void UPS(){
        if(System.currentTimeMillis() - lastTimeUPS >= 1000){
            System.out.println("UPS: "+ updates);
            updates = 0;
            lastTimeUPS = System.currentTimeMillis();
        }
    }
    private void updateGame(){
        updates++;
        lastUpdate = System.nanoTime();
    }

        

    public static void main(String[] args) {
        Game game = new Game(); 
        game.loopGame();
    }
}
