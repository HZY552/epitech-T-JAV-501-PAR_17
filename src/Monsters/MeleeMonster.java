package Monsters;
public class MeleeMonster extends Enemy {
    private static final int MAX_HEALTH = 100;
    private static final int ATTACK_DAMAGE = 10;
    private static final int SPEED = 300;

    public MeleeMonster() {
        super(MAX_HEALTH, ATTACK_DAMAGE, SPEED);
    }

    @Override
    public void attack() {
        System.out.println("Bam!"); 

        super.attack();
    }
}

