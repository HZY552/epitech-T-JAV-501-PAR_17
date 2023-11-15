package Tower;

import static Save.Constants.Towers.*;

public class Squirtle extends APokemon {
    public Squirtle(int x, int y, int id, int towerType){
        super(x, y, id, SQUIRTLE);
        super.damage = 20;
        super.range = 100;
        super.cooldown = 10;
        super.level = 1;
    }
}

