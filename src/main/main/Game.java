package main;

import javax.swing.JFrame;

public class Game extends JFrame{
    private GameScreen gs;
    Game(){
        setSize(640,640);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        gs = new GameScreen();
        add(gs);
    }

    public static void main(String[] args) {
        Game game = new Game();
    }
}
