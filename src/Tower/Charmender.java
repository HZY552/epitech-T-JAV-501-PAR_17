package Tower;

public class Charmender extends APokemon {
    public Charmender(int x, int y, int id, int towerType){
        super(x, y, id, towerType);
        super.damage = 20;
        super.range = 100;
        super.cooldown = 10;
        super.level = 1;
    }
}
