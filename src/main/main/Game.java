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

    Game(){

        importImg();
        setSize(640,640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        gs = new GameScreen(img);
        add(gs);
        setVisible(true);

    }
    
    private void importImg(){
        InputStream is = getClass().getResourceAsStream("../res/spriteatlas.png");
        try{
            this.img = ImageIO.read(is);
        }catch(IOException e){
            e.printStackTrace();
        }
    }
        

    public static void main(String[] args) {
        Game game = new Game();
    }
}
