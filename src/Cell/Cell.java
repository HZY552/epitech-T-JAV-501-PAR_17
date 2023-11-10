import java.util.ArrayList;
import java.util.List;

public class Cell {
    private List<Enemy> enemies;
    private List<Item> items;

    public Cell() {
        enemies = new ArrayList<>();
        items = new ArrayList<>();
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }
}
