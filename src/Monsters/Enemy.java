package Monsters;

import java.awt.Rectangle;

public class Enemy {

    private int id,health,attackDamage;
    private float x,y; //SPEED float because we have 60 updates per sec so if its int for 1sec it will move 60 times
    private Rectangle rectangle;


    public Enemy(int x,int y,int id) {
        this.x = x;
        this.y = y;
        this.id = id;
        rectangle = new Rectangle((int)x,(int)y,32,32); 
    }

    public void move(float mx, float my){
        x += mx;
        y += my;
    }

    public void attack() {
    }


    //getter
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
    
}
