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
    private int animation, temps;

    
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
        updateTime();
        drawlevel(g);
        bottomBar.draw(g);
        
    }    

    private void drawlevel(Graphics g){
        for (int y = 0; y<lvl.length; y++){
            for (int x = 0; x<lvl[y].length; x++){
                int id = lvl[y][x];
                if(isAnimation(id)){
                    g.drawImage(getSprite(id,animation), x*32, y*32, null);
                }else{
                   g.drawImage(getSprite(id), x*32, y*32, null);
                }
            }
        }
    }

    private boolean isAnimation(int id){
        return game.getMaterielsControler().isSpriteAnimation(id);
    }

    private BufferedImage getSprite(int spriteID){
        return game.getMaterielsControler().getSprite(spriteID);
    }

    private BufferedImage getSprite(int spriteID,int animation){
        return game.getMaterielsControler().getAniSprite(spriteID,animation);
    }

    public void setLvl(int[][] lvl){
        this.lvl = lvl;
    }

    private void updateTime() {
        temps++;
        if(temps >= 20){
            temps = 0;
            animation++;
            if(animation >=4){
                animation = 0;
            }
        }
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
