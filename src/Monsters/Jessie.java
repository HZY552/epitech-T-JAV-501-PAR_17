package Monsters;

import static Save.Constants.Enemies.*;

import Controler.MonsterControler;

public class Jessie extends AEnemy {

    public Jessie(int x, int y, int id,MonsterControler monsterControler) {
        super(x, y, id, JESSIE,monsterControler);
    }
    
}
