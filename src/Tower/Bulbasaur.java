package Tower;

import static Save.Constants.Towers.*;

public class Bulbasaur extends APokemon {
    public Bulbasaur(int x, int y, int id, int towerType){
        super(x, y, id, BULBASAUR);
        super.damage = 5;
        super.range = 100;
        super.level = 1;
        super.range = 120f;
        super.cooldown = 25f;
    }
}


