package Monsters;

import static Save.Constants.Enemies.*;

import Controler.MonsterControler;

public class TRocketVelo extends AEnemy{

    public TRocketVelo(int x, int y, int id,MonsterControler monsterControler) {
        super(x, y, id, TROCKETVELO,monsterControler);
    }
    
}
