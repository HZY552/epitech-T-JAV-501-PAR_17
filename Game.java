import java.util.List;
import java.util.ArrayList;

public class Game {
    private Player player;
    private Grid grid;
    private List<Enemy> enemies;
    private List<Item> items;
    private int objectiveEnemyCount;

    public Game() {
        player = new Player();
        grid = new Grid(5, 5);
        enemies = new ArrayList<>();
        items = new ArrayList<>();
        initializeEnemies();
        initializeItems();
        objectiveEnemyCount = enemies.size();
    }

    public void run() {
        while (!isGameOver()) {
        }

    }

    private boolean isGameOver() {
        if (player.getHealth() <= 0) {
            System.out.println("Game over. You have run out of health.");
            return true;
        }

        if (objectiveEnemyCount == 0) {
            System.out.println("Congratulations! You have defeated all enemies. You win!");
            return true;
        }

        return false;
    }

    private void initializeEnemies() {
    }

    private void initializeItems() {
        Item infinityEdge = new InfinityEdge();
        Item trinityForce = new TrinityForce();
        Item warmog = new Warmog();
        
        items.add(infinityEdge);
        items.add(trinityForce);
        items.add(warmog);
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.run();
    }
}

