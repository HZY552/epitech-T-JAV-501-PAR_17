package Controler;

import static Save.Constants.Direction.*;
import static Save.Constants.Tiles.*;

import java.awt.Color;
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
    private float speed = 0.5f;
    private int HPbar = 20;

    public MonsterControler(Playing playing) {
        this.playing = playing;
        monsterArr = new BufferedImage[4];
        loadMonsters();
        addEnemy(1, 19);
    }

    public void loadMonsters(){
        BufferedImage minions = LoadSave.getSpritesMinions();
        monsterArr[0] =minions.getSubimage(0, 32, 32, 32);
        monsterArr[1] =minions.getSubimage(32, 32, 32, 32);
        monsterArr[2] =minions.getSubimage(32*2, 32, 32, 32);
        monsterArr[3] =minions.getSubimage(32*3, 32, 32, 32);
    }

    

    public void addEnemy(int x, int y){
        enemies.add(new Enemy(32*x, 32*y, 0,3));
    }

    public void update(){
        for(Enemy e : enemies){
            isNextTileRoad(e);
        }
    }

    public boolean isNextTileRoad(Enemy e){

        int newX = (int)(e.getX() + getSpeedAndWidth(e.getLastDir()));
        int newY = (int)(e.getY() + getSpeedAndHeight(e.getLastDir()));
        
        if (getTileType(newX,newY) == ROAD_TILE){
            // keep moving in same dir
            e.move(speed, e.getLastDir());
        }else if (isAtEnd(e)) {
            // reached the end
        }else{
            // find new direction
            setNewDirectionAndMove(e);
        }

        return false;
    }

    private boolean isAtEnd(Enemy e){
        return false;
    }

    private void setNewDirectionAndMove(Enemy e){
        int dir = e.getLastDir();

        int xCord = (int)(e.getX() / 32);
        int yCord = (int)(e.getY() / 32);
        fixEnemyOffsetTile(e,dir,xCord,yCord);

        if (dir == LEFT || dir == RIGHT){
            int newY = (int)(e.getY() + getSpeedAndHeight(UP));
            if (getTileType((int) e.getX(), newY) == ROAD_TILE){
                e.move(speed, UP);
            }else{
                e.move(speed, DOWN);
            }
        }else{
            int newX = (int)(e.getX() + getSpeedAndWidth(RIGHT));
            if (getTileType(newX, (int) e.getY()) == ROAD_TILE){
                e.move(speed, RIGHT);
            }else{
                e.move(speed, LEFT);
            }
        }
    }

    private void fixEnemyOffsetTile(Enemy e,int dir,int xCord,int yCord){
        switch (dir) {
            case RIGHT:
                if (xCord < 19){
                    xCord++;
                }
                break;
            case DOWN:
                if (yCord < 19){
                    yCord++;
                }
                break;
        }
        e.setPos(xCord * 32, yCord * 32);
    }

    private int getTileType(int x,int y){
        return playing.getTileType(x,y);
    }

    private float getSpeedAndWidth(int dir){
        if (dir == LEFT){
            return -speed;
        }else if (dir == RIGHT) {
            return speed + 32;
        }
        return 0;
    }

    private float getSpeedAndHeight(int dir){
        if (dir == UP){
            return -speed;
        }else if (dir == DOWN){
            return speed + 32;
        }

        return 0;
    }

    public void draw(Graphics g){
        for(Enemy e : enemies){
            drawEnemy(e, g);
            drawHealthBar(e, g);
        }
    }

    private void drawHealthBar(Enemy e, Graphics g){
        if(HPbar > 10){
            g.setColor(Color.GREEN);
            g.fillRect((int)e.getX() + 16  - (getNewHealthBar(e) / 2) ,(int) e.getY()-10, HPbar, 3);
        }else{
            g.setColor(Color.RED);
            g.fillRect((int)e.getX() + 16  - (getNewHealthBar(e)/2) ,(int) e.getY()-10, HPbar, 3);
        }
    }

    private int getNewHealthBar(Enemy e){
        return (int) (HPbar *e.getHealthBar());
    }

    private void drawEnemy(Enemy e, Graphics g) {
        g.drawImage(monsterArr[3], (int)e.getX(), (int)e.getY(), null);
    }

    public Playing getPlaying() {
        return playing;
    }
}
