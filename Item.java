public class Item {
    private String name;
    private int attack;
    private int speed;
    private int health;
    private int cost;

    public Item(String name, int attack, int speed, int health, int cost) {
        this.name = name;
        this.attack = attack;
        this.speed = speed;
        this.health = health;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public int getAttack() {
        return attack;
    }

    public int getSpeed() {
        return speed;
    }

    public int getHealth() {
        return health;
    }

    public int getCost() {
        return cost;
    }
}
