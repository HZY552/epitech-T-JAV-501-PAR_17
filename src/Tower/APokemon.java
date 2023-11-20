package Tower;

import static Save.Constants.Towers.BLASTOISE;
import static Save.Constants.Towers.BULBASAUR;
import static Save.Constants.Towers.CHARIZARD;
import static Save.Constants.Towers.CHARMELEON;
import static Save.Constants.Towers.CHARMENDER;
import static Save.Constants.Towers.IVYSAUR;
import static Save.Constants.Towers.SQUIRTLE;
import static Save.Constants.Towers.VENUSAUR;
import static Save.Constants.Towers.WARTORTLE;

//Merci TELEMET pour les sprites

public abstract class APokemon implements IPokemon{
    private int x, y, id, towerType;
    protected int damage;
    protected float range,cooldown;
    private int cdTick;
    protected int level;

    public APokemon(int x, int y, int id, int towerType){
        this.x = x;
        this.y = y;
        this.id = id;
        this.towerType = towerType;
    }

    


    public void update(){
        cdTick++;
    }

    /*
    public abstract void upgradeDamage();

    public abstract void upgradeRange();*/
    //getter & setter

    public void lvlUp(){
        this.level++;

        switch (towerType) {
                case BULBASAUR:
                    damage += 2;
                    range += 20;
                    cooldown -= 5;
                    break;
                case SQUIRTLE:
                    damage += 3;
                    range += 20;
                    cooldown -= 5;
                    break;
                case CHARMENDER:
                    damage += 5;
                    range += 20;
                    cooldown -= 15;
                    break;
                case IVYSAUR:
                    damage += 2;
                    range += 20;
                    cooldown -= 5;
                    break;
                case VENUSAUR:
                    damage += 2;
                    range += 20;
                    cooldown -= 5;
                    break;
                case CHARMELEON :
                    damage += 2;
                    range += 20;
                    cooldown -= 5;
                    break;
                case CHARIZARD : 
                    damage += 2;
                    range += 20;
                    cooldown -= 5;
                    break;
                case WARTORTLE:
                    damage += 2;
                    range += 20;
                    cooldown -= 5;
                    break;
                case BLASTOISE:
                    damage += 2;
                    range += 20;
                    cooldown -= 5;
                    break;
            }
    }

    public void evolution() {
        switch (towerType) {
                case BULBASAUR:
                    towerType = IVYSAUR;
                    damage += 3;
                    range += 20;
                    cooldown -= 5;
                    level = 1;
                    break;
                case SQUIRTLE:
                    towerType = WARTORTLE;
                    damage += 3;
                    range += 20;
                    cooldown -= 5;
                    level = 1;
                    break;
                case CHARMENDER:
                    towerType = CHARMELEON;
                    damage += 6;
                    range += 20;
                    cooldown -= 25;
                    level = 1;
                    break;
                case IVYSAUR:
                    towerType = VENUSAUR;
                    damage += 4;
                    range += 20;
                    cooldown -= 5;
                    level = 1;
                    break;
                case CHARMELEON :
                    towerType = CHARIZARD;
                    damage += 2;
                    range += 20;
                    cooldown -= 5;
                    level = 1;
                    break;
                case WARTORTLE:
                    towerType = BLASTOISE;
                    damage += 2;
                    range += 20;
                    cooldown -= 5;
                    level = 1;
                    break;
            }
    }

    @Override
    public int getX() {
        return x;
    }
    @Override
    public int getY() {
        return y;
    }
    @Override
    public int getTowerType() {
        return towerType;
    }
    @Override
    public int getId() {
        return id;
    }
    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public int getTargetNumber() {
        return 1;
    }

    @Override
    public void setDamage(int damage) {
        this.damage = damage;
    }

    @Override
    public int getDamage() {
        return damage;
    }

    @Override
    public void setRange(float range) {
        this.range = range;
    }

    @Override
    public float getRange() {
        return range;
    }






    public void resetCooldown() {
        cdTick = 0;
    }






    public boolean isCoolDownOver() {
        return cdTick >= cooldown;
    }




    
}
