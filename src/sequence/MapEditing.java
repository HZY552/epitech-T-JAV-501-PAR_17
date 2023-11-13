package sequence;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;


import Save.LoadSave;
import main.Game;
import object.Material;
import ui.ToolBar;

public class MapEditing extends GameInter implements ISequence{

    private int[][] lvl;

    private Material selectedMat;
    private int mouseX, mouseY, lastMatX, lastMatY,lastMatID;
    private boolean drawSelect;
    private ToolBar toolBar;
    private int animation, temps;
    private int ANIMATION_SPEED = 100;


    public MapEditing(Game game) {
        super(game);
        loadDefaultlvl();
        toolBar = new ToolBar(0, 640, 640, 100, this);
    }


    @Override
    public void render(Graphics g) {
        updateTime();
        drawlevel(g);
        toolBar.draw(g);
        drawSelectedMat(g);

    }


    private void loadDefaultlvl() {
        lvl = LoadSave.GetLvlData("new_lvl");
    }

    private void changeMat(int x, int y) {
        if(selectedMat != null){

            int tileX = x / 32;
            int tileY = y / 32;
            
            if(lastMatX == tileX && lastMatY == tileY && lastMatID == selectedMat.getId()){
                return;
            }

            lastMatX = tileX;
            lastMatY = tileY;
            lastMatID = selectedMat.getId();


            lvl[tileY][tileX] = selectedMat.getId();
        }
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

    private void drawSelectedMat(Graphics g) {
        if(selectedMat != null && drawSelect){
            g.drawImage(selectedMat.getSprite(), mouseX, mouseY, 32,32,null);
        }
    }

    public void saveLevel(){
        LoadSave.saveLevel("new_lvl", lvl);
        game.getPlaying().setLvl(lvl);
    }

    public void setSelectedMat(Material material){
        this.selectedMat = material;
        drawSelect = true;
    }

    
    private void updateTime() {
        temps++;
        if(temps >= ANIMATION_SPEED){
            temps = 0;
            animation++;
            if(animation >=4){
                animation = 0;
            }
        }
    }

    @Override
    public void mouseClicked(int x, int y) {
        if(y>=640){
            toolBar.mouseClicked(x, y);
        }else{
            changeMat(mouseX, mouseY);
        }
    }

    @Override
    public void mouseMoved(int x, int y) {
        if(y>=640){
            toolBar.mouseMoved(x, y);
            drawSelect = false;
        }else{
            drawSelect = true;
            mouseX = (x / 32) * 32;
            mouseY = (y / 32) * 32;
        }
    }

    @Override
    public void mousePressed(int x, int y) {
        if(y>=640){
            toolBar.mousePressed(x, y); 
        }

    }

    @Override
    public void mouseReleased(int x, int y) {
        toolBar.mouseReleased(x, y);
    }

    @Override
    public void mouseDragged(int x, int y) {
        if(y >= 640){

        }else{
            changeMat(x, y);
        }
    }

    public void keyPressed(KeyEvent e){
        if(e.getKeyCode() == KeyEvent.VK_R){
            toolBar.rotateSprite();
        }
    }

    public void leftClick(MouseEvent e){
        if(e.getButton() == MouseEvent.BUTTON3){
            toolBar.rotateSprite();
        }
    }

    
    
}
