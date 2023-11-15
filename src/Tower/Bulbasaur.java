package Tower;

import static Save.Constants.Towers.*;

public class Bulbasaur extends APokemon {
    public Bulbasaur(int x, int y, int id, int towerType){
        super(x, y, id, BULBASAUR);
        super.damage = 20;
        super.range = 100;
        super.cooldown = 10;
        super.level = 1;
    }
}


