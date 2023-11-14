package Controler;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Save.LoadSave;
import Tower.ATower;
import sequence.Playing;

public class TowerControler {
    private Playing playing;
    private BufferedImage[] pokemonImgs;
    private ArrayList<ATower> pokemons = new ArrayList<>();
    private int Amount = 0;

    public TowerControler(Playing playing){
        this.playing = playing;

        loadTower();
    }


    /*
    private void initTower() {
        //tower = new ATower(3*32, 6*32, 0, ARCHER);
    }
    */

    public void update(){
        
    }

    private void loadTower() {
        BufferedImage minions = LoadSave.getSpritesMinions();
        pokemonImgs = new BufferedImage[3];
        for (int i = 0; i < 3; i++){
            pokemonImgs[i] = minions.getSubimage((4 + i) * 32, 32, 32, 32);
        }
    }

    public void draw(Graphics g){
        for (ATower t : pokemons){
            g.drawImage(pokemonImgs[t.getTowerType()], t.getX(), t.getY(), null);
        }
    }

    public ATower getTowerPosition(int x, int y) {
        for(ATower t : pokemons){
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

    public void addTower(ATower selectTower, int Posx, int Posy) {
        pokemons.add(new ATower(Posx, Posy, Amount++, selectTower.getTowerType()));
    }

    
    public Playing getPlaying() {
        return playing;
    }


    
    
}
