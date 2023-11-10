import java.util.List;

public class Player {
    private int health;
    private List<Item> inventory;
    private int positionX;
    private int positionY;

    public Player() {
        this.health = 100;
    }

    public int getHealth() {
        return health;
    }
}
