package Tower;

import static Save.Constants.Towers.*;

public class Squirtle extends APokemon {
    public Squirtle(int x, int y, int id, int towerType){
        super(x, y, id, SQUIRTLE);
        super.damage = 10;
        super.range = 100;
        super.level = 1;
        super.range = 100f;
        super.cooldown = 40f;
    }
}

