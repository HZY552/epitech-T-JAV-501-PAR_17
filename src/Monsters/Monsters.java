package Monsters;

public abstract class Monsters {
    private static int ID=0;
    protected int Hp;
    protected int speed;
    protected int coins;
    protected String name;

    Monsters(int Hp, int speed, int coins){
        this.ID++;
        this.Hp = Hp;
        this.speed = speed;
        this.coins = coins;
    }

    public static int getID() {
        return ID;
    }

    public int getCoins() {
        return coins;
    }

    public int getHp() {
        return Hp;
    }

    public int getSpeed() {
        return speed;
    }
}