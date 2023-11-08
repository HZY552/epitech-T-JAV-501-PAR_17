package inputs;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import static main.GameState.*;

import main.GameState;

public class KeyboardListener implements KeyListener{
    
    @Override
    public void keyTyped(KeyEvent e){

    }

    @Override
    public void keyPressed(KeyEvent e){
        if(e.getKeyCode() == KeyEvent.VK_M){
            GameState.gameState = MENU;
        }else if (e.getKeyCode() == KeyEvent.VK_P){
            GameState.gameState = PLAYING;
        }else if (e.getKeyCode() == KeyEvent.VK_ESCAPE){
            GameState.gameState = SETTINGS;
        }

    }

    @Override
    public void keyReleased(KeyEvent e){

    }

}
