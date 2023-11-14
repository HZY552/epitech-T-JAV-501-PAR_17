package ui;

import static main.GameState.MENU;
import static main.GameState.SetGameState;

import java.awt.Color;
import java.awt.Graphics;

import sequence.Playing;

public class ActionBar extends Bar{
    
    private Playing playing;
    private Button buttonM;

    public ActionBar(int x, int y, int width, int height, Playing playing){
        super(x, y, width, height);
        this.playing = playing;
        initButton();
    }

    public void draw(Graphics g){
        g.setColor(new Color(220,123,15));
        g.fillRect(x, y, width, height);


        drawButton(g);
    }


    private void initButton(){
        buttonM = new Button("Menu", 2, 642, 100, 30);

    }

    private void drawButton(Graphics g){
        buttonM.draw(g);
    }


    public void mouseClicked(int x, int y) {
        if(buttonM.getRectangle().contains(x,y)){
            SetGameState(MENU);
        }
    }


    public void mouseMoved(int x, int y) {
        buttonM.setMouseOver(false);
        if(buttonM.getRectangle().contains(x,y)){
            buttonM.setMouseOver(true);
        }
    }


    public void mousePressed(int x, int y) {
        if(buttonM.getRectangle().contains(x,y)){
            buttonM.setMousePressed(true);
        }
    }


    public void mouseReleased(int x, int y) {
        buttonM.resetBooleans();
    }

    public Playing getPlaying() {
        return playing;
    }

}
