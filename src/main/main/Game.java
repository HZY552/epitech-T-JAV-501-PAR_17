package main;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

import inputs.KeyboardListener;
import inputs.MyMouseListener;

public class Game extends JFrame{
    private GameScreen gs;
    private BufferedImage img;

    private MyMouseListener myMouseListener;
    private KeyboardListener keyboardListener;
    

    public Game(){

        importImg();
        setSize(640,640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        gs = new GameScreen(img);
        add(gs);

        inputs();


        pack(); //to have the right dimension because there was some sprint hiding
        setVisible(true);//be visible

    }

    private void inputs(){
        myMouseListener = new MyMouseListener();
        keyboardListener = new KeyboardListener();

        addMouseListener(myMouseListener);
        addMouseMotionListener(myMouseListener);
        addKeyListener(keyboardListener);

        requestFocus();
    }
    
    private void importImg(){
        InputStream is = getClass().getResourceAsStream("/res/spriteatlas.png");
        try{
            this.img = ImageIO.read(is);
        }catch(IOException e){
            e.printStackTrace();
        }
    }


    
    private void updateGame(){
    }

    //make a gameloop to run the game consistently and with the same speed
    public void runGame(){
        int frame = 0;
        double timePerFrame = 1000000000.0 / 120.0; //Pour avoir 120 FPS pour chaque utilisateur
        long lastFrame = System.nanoTime();
        long lastTimeFrame = System.currentTimeMillis();

        int updates = 0;
        double timePerUpdate = 1000000000.0 / 60.0;  //UPS moves objects checks for events check for collisions must be stable constant. The player must not change this one 
        long lastUPS = System.nanoTime() ;

        long NOW;
        while(true){

            NOW = System.nanoTime();
            //Update
            if(NOW - lastUPS >= timePerUpdate){
                updates++ ;
                lastUPS = NOW;
            }
            if(NOW - lastFrame >= timePerFrame){
                lastFrame = NOW;
                repaint();
                frame++;
            }
             //FPS
            if(System.currentTimeMillis() - lastTimeFrame >=1000){
                //System.out.println("FPS: "+frame +" | UPS: "+ updates);
                frame = 0;
                updates = 0;
                lastTimeFrame = System.currentTimeMillis();
            }
        }
        


        

    }

        

    public static void main(String[] args) {
        Game game = new Game(); 
        game.runGame();
    }
}
