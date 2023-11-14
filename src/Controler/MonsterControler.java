package Controler;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Monsters.Enemy;
import Save.LoadSave;
import sequence.Playing;

public class MonsterControler {
    private Playing playing;
    private BufferedImage[] monsterArr;
    private ArrayList<Enemy> enemies = new ArrayList<>();

    public MonsterControler(Playing playing) {
        this.playing = playing;
        monsterArr = new BufferedImage[4];
        addEnemy(1, 19);
        loadMonsters();
        
    }

    public void loadMonsters(){
        BufferedImage minions = LoadSave.getSpritesMinions();
        monsterArr[0] =minions.getSubimage(0, 32, 32, 32);
        monsterArr[1] =minions.getSubimage(32, 32, 32, 32);
        monsterArr[2] =minions.getSubimage(32*2, 32, 32, 32);
        monsterArr[3] =minions.getSubimage(32*3, 32, 32, 32);

    }

    public void addEnemy(int x, int y){
        enemies.add(new Enemy(32*x, 32*y, 0));

    }

    public void update(){
        for(Enemy e : enemies){
            e.move(0, -0.5f);
        }
    }

    public void draw(Graphics g){
        for(Enemy e : enemies){
            drawEnemy(e, g);;
        }
    }

    private void drawEnemy(Enemy e, Graphics g) {
        g.drawImage(monsterArr[0], (int)e.getX(), (int)e.getY(), null);
    }

    public Playing getPlaying() {
        return playing;
    }
}
