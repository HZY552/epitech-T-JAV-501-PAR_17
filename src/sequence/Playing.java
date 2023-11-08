package sequence;

import java.awt.Color;
import java.awt.Graphics;

import Save.LevelBuilding;
import main.Game;
import object.MaterielsControler;

public class Playing extends GameInter implements ISequence{

    private int[][] lvl;
    private MaterielsControler materielsControler;
    
    public Playing(Game game){
        super(game);

        lvl = LevelBuilding.getLevelData();
        materielsControler = new MaterielsControler();
    }


    @Override
    public void render(Graphics g){
        for (int y = 0; y<lvl.length; y++){
            for (int x = 0; x<lvl[y].length; x++){
                int id = lvl[y][x];
                g.drawImage(materielsControler.getSprite(id), x*32, y*32, null);
            }
        }
    }
}
