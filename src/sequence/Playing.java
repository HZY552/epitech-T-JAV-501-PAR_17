package sequence;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Save.LoadSave;
import main.Game;
import ui.ActionBar;

public class Playing extends GameInter implements ISequence{

    private int[][] lvl;

    private int mouseX, mouseY;
    private ActionBar bottomBar;
    
    public Playing(Game game){
        super(game);
        loadDefaultlvl();
        bottomBar = new ActionBar(0, 640, 640, 100, this);

    }

    public void saveLevel(){
        LoadSave.saveLevel("new_lvl", lvl);
    }

    private void loadDefaultlvl() {
        lvl = LoadSave.GetLvlData("new_lvl");
    }

    @Override
    public void render(Graphics g){
        drawlevel(g);
        bottomBar.draw(g);
        
    }    

    private void drawlevel(Graphics g){
        for (int y = 0; y<lvl.length; y++){
            for (int x = 0; x<lvl[y].length; x++){
                int id = lvl[y][x];
                g.drawImage(getSprite(id), x*32, y*32, null);
            }
        }
    }

    private BufferedImage getSprite(int spriteID){
        return game.getMaterielsControler().getSprite(spriteID);
    }

    public void setLvl(int[][] lvl){
        this.lvl = lvl;
    }


    public void mouseClicked(int x, int y) {
        if(y>=640){
            bottomBar.mouseClicked(x, y);
        }else{
        }
    }



    @Override
    public void mouseMoved(int x, int y) {
        if(y>=640){
            bottomBar.mouseMoved(x, y);
        }else{
            mouseX = (x / 32) * 32;
            mouseY = (y / 32) * 32;
        }
    }


    @Override
    public void mousePressed(int x, int y) {
        if(y>=640){
            bottomBar.mousePressed(x, y);
        }
    }

    @Override
    public void mouseReleased(int x, int y) {
        bottomBar.mouseReleased(x, y);
    }

    @Override
    public void mouseDragged(int x, int y) {

    }

    //getter
}
