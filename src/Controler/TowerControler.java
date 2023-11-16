package Controler;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Monsters.Enemy;
import Save.LoadSave;
import Tower.APokemon;
import sequence.Playing;

public class TowerControler {
    private Playing playing;
    private BufferedImage[] pokemonImgs;
    private ArrayList<APokemon> pokemons = new ArrayList<>();
    private int Amount = 0;

    public TowerControler(Playing playing){
        this.playing = playing;

        loadTower();
    }

    public void update(){
    //    attackEnemyIfClose();

    //private void attackEnemyIfClose(Pokemon t) {
	//   for (Enemy e : playing.getEnemyManger().getEnemies()) {
	//	    if (e.isAlive())
	//		    if (isEnemyInRange(t, e)) {
	//			    if (t.isCooldownOver()) {
	//				    playing.shootEnemy(t, e);
	//				    t.resetCooldown();
	//			    }
	//		    } else {
	//			// we do nothing
	//		    }
	//	}
    //}

        attack();
    }

    private void attack() {
        for (APokemon p : pokemons){
            for(Enemy e : playing.getMonsterControler().getEnemies()){
                if(e.isAlive())
                    if(isEnemyInRange(p,e)){
                        e.hurt(p.getDamage());
                    }else{
                        //nothing
                    }
            }
        }
    }

    private boolean isEnemyInRange(APokemon p , Enemy e){
        int range = Save.Utility.GetHypotenus(p.getX(), p.getY(), e.getX(), e.getY());

        return range < p.getRange();
    }
    private void loadTower() {
        BufferedImage minions = LoadSave.getSpritesMinions();
        pokemonImgs = new BufferedImage[3];
        for (int i = 0; i < 3; i++){
            pokemonImgs[i] = minions.getSubimage((4 + i) * 32, 32, 32, 32);
        }
    }

    public void draw(Graphics g){
        for (APokemon t : pokemons){
            g.drawImage(pokemonImgs[t.getTowerType()], t.getX(), t.getY(), null);
        }
    }

    public APokemon getTowerPosition(int x, int y) {
        for(APokemon t : pokemons){
            if(t.getX() == x){
                if(t.getY() == y){
                    return t;
                }
            }
        }
        return null;
    }

    public BufferedImage[] getPokemonsImgs(){
        return pokemonImgs;
    }

    public void addTower(APokemon selectTower, int Posx, int Posy) {
        pokemons.add(new APokemon(Posx, Posy, Amount++, selectTower.getTowerType()));
    }

    
    public Playing getPlaying() {
        return playing;
    }


    
    
}
