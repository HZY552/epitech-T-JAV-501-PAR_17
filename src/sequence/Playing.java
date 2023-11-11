package sequence;

import java.awt.Color;
import java.awt.Graphics;
import java.io.IOException;

import Save.LevelBuilding;
import Save.LoadSave;
import main.Game;
import object.Material;
import object.MaterielsControler;
import ui.BottomBar;
import ui.Button;

public class Playing extends GameInter implements ISequence{

    private int[][] lvl;
    private MaterielsControler materielsControler;
    private Material selectedMat;
    private int mouseX, mouseY, lastMatX, lastMatY,lastMatID;
    private boolean drawSelect;

    private BottomBar bottomBar;
    
    public Playing(Game game){
        super(game);

        lvl = LevelBuilding.getLevelData();
        materielsControler = new MaterielsControler();
        bottomBar = new BottomBar(0, 640, 640, 100,this);
        
        //LoadSave.CreateFile();
        //LoadSave.WriteFile();
        //LoadSave.ReadFile();

        createDefaultLvl();
        loadDefaultlvl();
        

    }

    public void saveLevel(){
        LoadSave.saveLevel("new_lvl", lvl);
    }

    private void loadDefaultlvl() {
        lvl = LoadSave.GetLvlData("new_lvl");
    }

    private void createDefaultLvl() {
        int[] arr = new int[400];
        for (int i = 0; i <arr.length;i++){
            arr[i] = 0;
        }
        LoadSave.newLevel("new_lvl", arr);
    }

    public MaterielsControler getMaterielsControler(){
        return materielsControler;
    }



    @Override
    public void render(Graphics g){
        for (int y = 0; y<lvl.length; y++){
            for (int x = 0; x<lvl[y].length; x++){
                int id = lvl[y][x];
                g.drawImage(materielsControler.getSprite(id), x*32, y*32, null);
            }
        }
        bottomBar.draw(g);
        drawSelectedMat(g);

        
    }

    


    private void drawSelectedMat(Graphics g) {
        if(selectedMat != null && drawSelect){
            g.drawImage(selectedMat.getSprite(), mouseX, mouseY, 32,32,null);
        }
    }

    public void setSelectedMat(Material material){
        this.selectedMat = material;
        drawSelect = true;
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

    public void mouseClicked(int x, int y) {
        if(y>=640){
            bottomBar.mouseClicked(x, y);
        }else{
            changeMat(mouseX, mouseY);
        }

    }



    @Override
    public void mouseMoved(int x, int y) {
        if(y>=640){
            bottomBar.mouseMoved(x, y);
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
            bottomBar.mousePressed(x, y);
        }
    }

    @Override
    public void mouseReleased(int x, int y) {
        bottomBar.mouseReleased(x, y);
    }

    @Override
    public void mouseDragged(int x, int y) {
        if(y >= 640){

        }else{
            changeMat(x, y);
        }
    }
}
