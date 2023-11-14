package Monsters;
public class Colossus extends Enemy {
    private static final int MAX_HEALTH = 400;
    private static final int ATTACK_DAMAGE = 20;
    private static final int SPEED = 290;
    private static final int ENEMY_TYPE = 1;

    public Colossus() {
        super(MAX_HEALTH, ATTACK_DAMAGE, SPEED,ENEMY_TYPE);
    }

    @Override
    public void attack() {
        // Implement the "boum" sound effect
        System.out.println("Boum!");

        // Call the parent class's attack method
        super.attack();
    }
}

