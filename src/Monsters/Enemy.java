package Monsters;
public class Enemy {
    private int health;
    private int attackDamage;
    private int speed;

    public int getHealth() {
        return health;
    }

    public Enemy(int maxHealth, int attackDamage, int speed) {
        this.health = maxHealth;
        this.attackDamage = attackDamage;
        this.speed = speed;
    }

    public void attack() {
    }
}
