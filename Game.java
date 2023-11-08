import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.JFrame;


public class Game {
    private Player player;  
    private Grid grid;   
    
    public Game() {
        player = new Player();
        grid = new Grid(5, 5);
    }

    private boolean isGameOver() {
        if (player.getHealth() <= 0) {
            System.out.println("Game over. You have run out of health.");
            return true;
        }

        if (allEnemiesDefeated()) {
            System.out.println("Congratulations! You have defeated all enemies. You win!");
            return true;
        }

        return false;
    }

    private boolean allEnemiesDefeated() {
        for (int i = 0; i < grid.getRows(); i++) {
            for (int j = 0; j < grid.getColumns(); j++) {
                Cell cell = grid.getCell(i, j);
                for (Enemy enemy : cell.getEnemies()) {
                    if (enemy.getHealth() > 0) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private void loopGame(){
        while (true) {
            if(System.nanoTime() - lastUpdate >= timePerUpdate){
                updateGame();
                UPS();
            }
            if(System.nanoTime() - lastFrame >= timePerFrame){
                lastFrame = System.nanoTime();
                repaint();
            }
        }
    }

    public static void main(String[] args) {
        Game game = new Game(); 
        game.loopGame();
    }
}
