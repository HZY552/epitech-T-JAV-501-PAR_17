package Monsters;

import static Save.Constants.Direction.*;

import java.awt.Rectangle;

public class Enemy {    

    private int id,health,attackDamage;
    private int maxHealth;
    private float x,y; //SPEED float because we have 60 updates per sec so if its int for 1sec it will move 60 times
    private Rectangle rectangle;
    private int enemyType;
    private int lastDir;
    protected int slowTickLimit = 120;
    protected int slowTick = 120;
    protected boolean alive = true;

    public Enemy(int x,int y,int id,int enemyType) {
        this.x = x;
        this.y = y;
        this.id = id;
        this.enemyType = enemyType;
        rectangle = new Rectangle((int)x,(int)y,32,32);
        this.health = 1000;
        this.maxHealth = 1000;
        lastDir = UP;
    }



    public void move(float speed, int dir){
        lastDir = dir;

        if (slowTick < slowTickLimit) {
            slowTick++;
            speed*=0.5f;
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
    }

    public void setPos(int x,int y){
        this.x = x;
        this.y = y;
    }

    public void hurt(float dmg){
        this.health -= dmg;
        if(health <= 0){
            alive = false;
        }
    }

    public void attack() {
    }

    public void slow() {
        slowTick=0;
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

    public boolean isSlowed() {
        return slowTick < slowTickLimit;
    }

    public boolean isAlive(){
        return alive;
    }
}
