package Monsters;
public class RangedMonster extends Enemy {
    private static final int MAX_HEALTH = 80;
    private static final int ATTACK_DAMAGE = 8;
    private static final int SPEED = 300;
    private static final int ENEMY_TYPE = 3;

    public RangedMonster() {
        super(MAX_HEALTH, ATTACK_DAMAGE, SPEED,ENEMY_TYPE);
    }

    @Override
    public void attack() {
        // Implement the "toucher" sound effect
        System.out.println("Toucher!");

        // Call the parent class's attack method
        super.attack();
    }
}
