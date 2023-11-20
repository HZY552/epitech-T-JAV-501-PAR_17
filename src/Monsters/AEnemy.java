package Monsters;

import static Save.Constants.Direction.*;

import java.awt.Rectangle;

import Controler.MonsterControler;

public abstract class AEnemy {
    protected MonsterControler monsterControler;
    protected int id,health,attackDamage;
    protected int maxHealth;
    protected float x,y; //SPEED float because we have 60 updates per sec so if its int for 1sec it will move 60 times
    protected Rectangle rectangle;
    protected int enemyType;
    protected int lastDir;
    protected boolean alive = true;
    protected int gelTickLimit = 120;
    protected int gelTick = gelTickLimit;

    public AEnemy(int x,int y,int id,int enemyType,MonsterControler monsterControler) {
        this.x = x;
        this.y = y;
        this.id = id;
        this.enemyType = enemyType;
        rectangle = new Rectangle((int)x,(int)y,32,32);
        this.health = 250;
        this.maxHealth = 250;
        this.monsterControler = monsterControler;
        lastDir = UP;
    }

    public void slow() {
        gelTick = 0;
    }


    public void move(float speed, int dir){
        lastDir = dir;
        if(gelTick < gelTickLimit){
            gelTick ++;
            speed *= 0.5f;
        }
        switch (dir) {
            case LEFT:
                this.x -= speed;
                break;
            case UP:
                this.y -= speed;
                break;
            case RIGHT:
                this.x += speed;
                break;
            case DOWN:
                this.y += speed;
                break;
        }
        updateHitbox();
    }

    private void updateHitbox() {
        rectangle.x = (int)x;
        rectangle.y = (int)y;
    }



    public void setPos(int x,int y){
        this.x = x;
        this.y = y;
    }

    public void hurt(float dmg){
        this.health -= dmg;
        if(health <= 0){
            alive = false;
            monsterControler.rewardPlayer(enemyType);
        }
    }

    public void kill(){
        alive = false;
        health = 0;
    }

    public void attack() {
    }


    //getter
    public float getHealthBar(){
        return health/(float)maxHealth;
    }
    public int getEnemyType() {
        return enemyType;
    }
    public int getHealth() {
        return health;
    }
    public float getX() {
        return x;
    }
    public float getY() {
        return y;
    }
    public Rectangle getRectangle() {
        return rectangle;
    }
    public int getId() {
        return id;
    }
    public int getAttackDamage() {
        return attackDamage;
    }
    public int getLastDir() {
        return lastDir;
    }
    public void setLastDir(int NewlastDir) {
        this.lastDir = NewlastDir;
    }
    public boolean isAlive(){
        return alive;
    }
    public boolean isSlow() {
        return gelTick < gelTickLimit;
    }



    
}
