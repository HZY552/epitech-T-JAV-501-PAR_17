package Tower;

public class Charmender extends APokemon {
    public Charmender(int x, int y, int id, int towerType){
        super(x, y, id, towerType);
        super.damage = 25;
        super.range = 100;
        super.level = 1;
        super.range = 150f;
        super.cooldown = 120f;
    }
}
