package Monsters;

import static Save.Constants.Enemies.*;

import Controler.MonsterControler;

public class James extends AEnemy{

    public James(int x, int y, int id,MonsterControler monsterControler) {
        super(x, y, id, JAMES,monsterControler);
    }
    
}
