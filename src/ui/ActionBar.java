package ui;

import static main.GameState.MENU;
import static main.GameState.SetGameState;

import java.awt.Color;
import java.awt.Graphics;

import Tower.ATower;
import sequence.Playing;

public class ActionBar extends Bar{
    
    private Playing playing;
    private Button buttonM;
    private ATower selectedTower;
    private Button[] pokButtons;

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
        pokButtons = new Button[3];

        int w = 50;
        int h = 50;
        int xStart = 130;
        int yStart = 650;
        int xOffset = (int)(w*1.1f);
    
        for (int i = 0; i<3; i++){
            pokButtons[i] = new Button("", xStart+xOffset*i, yStart, w, h, i);
        }

    }

    private void drawButton(Graphics g){
        buttonM.draw(g);
        
        for(Button b : pokButtons){
            g.setColor(Color.white);
            g.fillRect(b.x, b.y, b.width, b.height);
            g.setColor(Color.red);
            g.fillRect(b.x, b.y, b.width, b.height/2);
            g.drawImage(playing.getTowerControler().getPokemonsImgs()[b.getId()], b.x, b.y, b.width, b.height,null);
            drawFeedbackButton(g, b);
        }
    }


    public void mouseClicked(int x, int y) {
        if(buttonM.getRectangle().contains(x,y)){
            SetGameState(MENU);
        }else{
            for (Button b : pokButtons){
                if(b.getRectangle().contains(x, y)){
                    selectedTower = new ATower(0, 0, -1, b.getId());
                    playing.setSelectedTower(selectedTower);
                    return;
                }
            }
        }
    }


    public void mouseMoved(int x, int y) {
        buttonM.setMouseOver(false);
        for (Button b : pokButtons){
            b.setMouseOver(false);
        }
        if(buttonM.getRectangle().contains(x,y)){
            buttonM.setMouseOver(true);
        }else{
            for (Button b : pokButtons){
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
        
        }for (Button b : pokButtons){
            if(b.getRectangle().contains(x,y)){
                b.setMousePressed(true);
            }

        }
    }


    public void mouseReleased(int x, int y) {
        buttonM.resetBooleans();
        for (Button b : pokButtons){
                b.resetBooleans();
            }
    }

    public Playing getPlaying() {
        return playing;
    }

}
