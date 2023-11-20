package Controler;

import static Save.Constants.Towers.BULBASAUR;
import static Save.Constants.Towers.CHARMENDER;
import static Save.Constants.Towers.SQUIRTLE;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Monsters.AEnemy;
import Save.LoadSave;
import Tower.APokemon;
import Tower.Bulbasaur;
import Tower.Charmender;
import Tower.Squirtle;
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
        for (APokemon p : pokemons){
            p.update();
            attack(p);
        }
    }

    private void attack(APokemon p) {
        for(AEnemy e : playing.getMonsterControler().getEnemies()){
            if(e.isAlive())
                if(isEnemyInRange(p,e)){
                    if(p.isCoolDownOver()){
                        playing.shootEnemy(p, e);
                        p.resetCooldown();
                    }

                }else{
                    //nothing
                }
        }
        
    }

    private boolean isEnemyInRange(APokemon p , AEnemy e){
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
        if(selectTower.getTowerType() == BULBASAUR){
            pokemons.add(new Bulbasaur(Posx, Posy, Amount++, selectTower.getTowerType()));
        }else if( selectTower.getTowerType() == SQUIRTLE){
            pokemons.add(new Squirtle(Posx, Posy, Amount++, selectTower.getTowerType()));
        }else if(selectTower.getTowerType() == CHARMENDER){
            pokemons.add(new Charmender(Posx, Posy, Amount++, selectTower.getTowerType()));
        }
    }

    
    public Playing getPlaying() {
        return playing;
    }


    
    
}
