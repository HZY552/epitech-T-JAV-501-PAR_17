package main;

import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

public class GameScreen extends JPanel{

    private Dimension size;
    private Game game;

    GameScreen(Game game){
        this.game = game;
        setSize();
    }

    private void setSize(){
        size = new Dimension(640,640);
        setMinimumSize(size);
        setPreferredSize(size);
        setMaximumSize(size);
    }
    
    public void paintComponent(Graphics G){
        super.paintComponent(G);
        game.getRender().render(G);
    }

    
}
