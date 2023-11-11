package ui;

import static main.GameState.MENU;
import static main.GameState.SetGameState;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import object.Material;
import sequence.Playing;

public class BottomBar {
    private int x, y, width, height;
    private Playing playing;
    private Button buttonM;
    private Button buttonSave;

    private ArrayList<Button> ButtonMaterials = new ArrayList<>();

    private Material selectedMat;


    public BottomBar(int x, int y, int width, int height, Playing playing){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.playing = playing;
        initButton();
    }

    public void draw(Graphics g){
        g.setColor(new Color(220,123,15));
        g.fillRect(x, y, width, height);


        drawButton(g);


    }

    private void saveLevel(){
        playing.saveLevel();
    }

    private void initButton(){

        int w = 50;
        int h = 50;
        int xStart = 130;
        int yStart = 650;
        int xOffset = (int)(w*1.1f);
        int i = 0;

        buttonSave = new Button("Save", 2, 672, 100, 30);
        buttonM = new Button("Menu", 2, 642, 100, 30);
        for (Material material : playing.getMaterielsControler().materials){
            ButtonMaterials.add(new Button(material.getName(), xStart+xOffset*i, yStart, w, h,i++));
        }
    }

    private void drawButton(Graphics g){
        buttonM.draw(g);
        buttonSave.draw(g);
        drawButtonMaterials(g);
        drawSelectedMat(g);
    
    }


    private void drawSelectedMat(Graphics g) {
        if(selectedMat != null){
            g.drawImage(selectedMat.getSprite(), 550, 650, 50, 50, null);
            g.setColor(Color.black);
            g.drawRect(550, 650, 50, 50);
        }
    }

    private void drawButtonMaterials(Graphics g) {
        for(Button b : ButtonMaterials){

            //meterials sprites
            g.drawImage(getButtonImg(b.getId()), b.x, b.y,b.width,b.height, null);

            //mouseOver
            if(b.isMouseOver()){
                g.setColor(Color.white);
            }else{
                g.setColor(Color.BLACK);
            }
            //border 
            g.drawRect(b.x, b.y, b.width, b.height);

            //mousePressed
            if(b.isMousePressed()){
                g.drawRect(b.x+1, b.y+1, b.width-2, b.height-2);
                g.drawRect(b.x+2, b.y+2, b.width-4, b.height-4);
            }



        }
    }

    private BufferedImage getButtonImg(int id) {
        return playing.getMaterielsControler().getSprite(id);
    }

    public void mouseClicked(int x, int y) {
        if(buttonM.getRectangle().contains(x,y)){
            SetGameState(MENU);
        }else if(buttonSave.getRectangle().contains(x, y)){
            saveLevel();
        }else{
            for(Button b : ButtonMaterials){
                if(b.getRectangle().contains(x, y)){
                    selectedMat = playing.getMaterielsControler().getMaterial(b.getId());
                    playing.setSelectedMat(selectedMat);
                    return;
                }
            }
        }
    }


    public void mouseMoved(int x, int y) {
        buttonM.setMouseOver(false);
        buttonSave.setMouseOver(false);
        for(Button b : ButtonMaterials){
            b.setMouseOver(false);
        }
        if(buttonM.getRectangle().contains(x,y)){
            buttonM.setMouseOver(true);
        }else if(buttonSave.getRectangle().contains(x, y)){
            ;buttonSave.setMouseOver(true);
        }else{
            for (Button b : ButtonMaterials){
                if(b.getRectangle().contains(x, y)){
                    b.setMouseOver(true);
                    return;
                }
            }
        }
    }


    public void mousePressed(int x, int y) {
        if(buttonM.getRectangle().contains(x,y)){
            buttonM.setMousePressed(true);
        }else if(buttonSave.getRectangle().contains(x, y)){
            buttonSave.setMousePressed(true);
        }else{
            for (Button b : ButtonMaterials){
                if(b.getRectangle().contains(x,y)){
                    b.setMousePressed(true);
                    return;
                }
                
            }
        }
    }


    public void mouseReleased(int x, int y) {
        buttonM.resetBooleans();
        buttonSave.resetBooleans();
        for(Button b : ButtonMaterials){
            b.resetBooleans();
        }
    }

}
