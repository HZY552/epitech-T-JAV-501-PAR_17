package sequence;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main.Game;

public class Menu extends GameInter implements ISequence{
    protected BufferedImage img;
    protected ArrayList<BufferedImage> sprites = new ArrayList<>();
    public Menu(Game game){
        super(game);
        importImg();
        loadSprites();
    }

    
    private void importImg(){
        InputStream is = getClass().getClassLoader().getResourceAsStream("Image/spriteminions.png");
        try{
            this.img = ImageIO.read(is);
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    private void loadSprites(){
        for(int y = 0; y<3;y++){
            for (int x = 0; x<10; x++ ){
                sprites.add(img.getSubimage(x*32, y*32, 32, 32));
            }
        }
    }

    @Override
    public void render(Graphics g){
        for (int y = 0 ; y<20; y++){
            if( y == 10){
                for (int x = 0; x<20; x++){
                    g.drawImage(sprites.get(8), x*32, y*32, null);
                }                     
            }else{
                for (int x = 0; x<20; x++){
                    g.drawImage(sprites.get(9), x*32, y*32, null);
                }
            }
        }
    }
}
