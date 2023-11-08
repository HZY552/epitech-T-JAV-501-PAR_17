package sequence;

import java.awt.Color;
import java.awt.Graphics;

import main.Game;

public class Settings extends GameInter implements ISequence {

    public Settings(Game game){
        super(game);
    }

    @Override
    public void render(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, 0, 640, 640);        
    }
}
