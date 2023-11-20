package Monsters;

import static Save.Constants.Enemies.*;

import Controler.MonsterControler;

public class Giovanni extends AEnemy{

    public Giovanni(int x, int y, int id,MonsterControler monsterControler) {
        super(x, y, id, GIOVANNI,monsterControler);
    }

    
    
}
