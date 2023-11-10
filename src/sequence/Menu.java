package sequence;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main.Game;
import ui.Button;

import static main.GameState.*;

public class Menu extends GameInter implements ISequence{
    protected BufferedImage img;
    protected ArrayList<BufferedImage> sprites = new ArrayList<>();
    protected Button buttonP, buttonS, buttonQuit;
    


    public Menu(Game game){

        super(game);
        importImg();
        loadSprites();
        initButtons();

    }




    private void initButtons(){
        int w = 150;
        int h = w/3;
        int x = 640/2 - w/2;
        int y = 150;
        int yOffset = 100;
        buttonP = new Button("Play", x, y, w, h);
        buttonS = new Button("Settings", x, y + yOffset, w, h);
        buttonQuit = new Button("Exit", x, y+ yOffset*2 , w, h);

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
        drawButtons(g);
    }

    private void drawButtons(Graphics g) {
        buttonP.draw(g);
        buttonS.draw(g);
        buttonQuit.draw(g);
    }

    @Override
    public void mouseClicked(int x, int y) {
        if(buttonP.getRectangle().contains(x, y)){
            SetGameState(PLAYING);
        }else if(buttonS.getRectangle().contains(x, y)){
            SetGameState(SETTINGS);
        }else if (buttonQuit.getRectangle().contains(x, y)){
            System.exit(0);
        }
    }




    @Override
    public void mouseMoved(int x, int y) {
        buttonP.setMouseOver(false);
        buttonS.setMouseOver(false);
        buttonQuit.setMouseOver(false);
        if(buttonP.getRectangle().contains(x, y)){
            buttonP.setMouseOver(true);
        }else if(buttonS.getRectangle().contains(x, y)){
            buttonS.setMouseOver(true);
        }else if(buttonQuit.getRectangle().contains(x, y)){
            buttonQuit.setMouseOver(true);
        }
    }




    @Override
    public void mousePressed(int x, int y) {
        if(buttonP.getRectangle().contains(x, y)){
            buttonP.setMousePressed(true);
        }else if (buttonS.getRectangle().contains(x, y)){
            buttonS.setMousePressed(true);
        }else if (buttonQuit.getRectangle().contains(x, y)){
            buttonQuit.setMousePressed(true);
        }
    }




    @Override
    public void mouseReleased(int x, int y) {
        resetButtons();
    }




    private void resetButtons() {
        buttonP.resetBooleans();
    }




    @Override
    public void mouseDragged(int x, int y) {
        
    }
}
