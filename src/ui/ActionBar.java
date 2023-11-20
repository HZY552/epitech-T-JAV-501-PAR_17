package ui;

import static main.GameState.*;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.text.DecimalFormat;

import Save.Constants.Towers;
import Tower.APokemon;
import sequence.Playing;

public class ActionBar extends Bar{
    
    private Playing playing;
    private Button buttonM;
    private APokemon selectedPokemon, displayedPokemon;
    private Button[] pokButtons;
    private DecimalFormat formatter;

    public ActionBar(int x, int y, int width, int height, Playing playing){
        super(x, y, width, height);
        this.playing = playing;
        formatter = new DecimalFormat("0.0");

        initButton();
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

    public void draw(Graphics g){
        g.setColor(new Color(220,123,15));
        g.fillRect(x, y, width, height);


        drawButton(g);

        drawDisplayedPokemon(g);

        drawWaveInfo(g);
        drawWavesLeftInfo(g);
        drawEnemiesLeftInfo(g);
    }

    private void drawWaveInfo(Graphics g) {
		if (playing.getWaveController().isWaveTimerStart()){
            g.setFont(new Font("LucidaSans",Font.BOLD,20));
            g.setColor(Color.black);
            float timeLeft = playing.getWaveController().getTimeLeft();
            String formatedText = formatter.format(timeLeft);
            g.drawString("Time Left: " + formatedText, 450, 660);
        }
	}

    private void drawWavesLeftInfo(Graphics g) {
		int current = playing.getWaveController().getWaveIndex();
		int size = playing.getWaveController().getWaves().size();
		g.drawString("Wave " + (current + 1) + " / " + size, 425, 770);

	}

    private void drawEnemiesLeftInfo(Graphics g) {
		int remaining = playing.getMonsterControler().getAmountOfAliveEnemies();
		g.drawString("Enemies Left: " + remaining, 425, 790);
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

    public void displayPokmon(APokemon t) {
        displayedPokemon = t;
    }

    private void drawDisplayedPokemon(Graphics g) {
        if (displayedPokemon != null){
            g.setColor(Color.gray);
            g.fillRect(410, 645, 220, 85);
            g.setColor(Color.black);
            g.drawRect(410, 645, 220, 85);
            g.drawRect(420, 650, 50, 50);
            g.drawImage(playing.getTowerControler().getPokemonsImgs()[displayedPokemon.getTowerType()], 420, 650, 50, 50, null);
            g.setFont(new Font("LucidaSans",Font.BOLD,15));
            g.drawString(""+Towers.GetName(displayedPokemon.getTowerType()), 480, 660);
            g.drawString("ID: "+displayedPokemon.getId(), 490, 675);

            drawSelectedPokemonBorder(g);
            drawPokemonRange(g);

        }

    }

    private void drawPokemonRange(Graphics g){
        g.setColor(Color.white);
        g.drawOval(displayedPokemon.getX()+ 16-(int)(displayedPokemon.getRange() *2) /2,
                     displayedPokemon.getY()+16-(int)(displayedPokemon.getRange() * 2) / 2, (int)displayedPokemon.getRange()*2, (int)displayedPokemon.getRange()*2);
    }

    private void drawSelectedPokemonBorder(Graphics g) {
        g.setColor(Color.RED);
        g.drawRect(displayedPokemon.getX(), displayedPokemon.getY(), 32,32);
    }


    //MouseEvent
    public void mouseClicked(int x, int y) {
        if(buttonM.getRectangle().contains(x,y)){
            SetGameState(MENU);
        }else{
            for (Button b : pokButtons){
                if(b.getRectangle().contains(x, y)){
                    selectedPokemon = new APokemon(0, 0, -1, b.getId());
                    playing.setSelectedPokemon(selectedPokemon);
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


    //getter
    public Playing getPlaying() {
        return playing;
    }

    

}
