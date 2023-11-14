package Controler;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Save.LoadSave;
import Tower.ATower;
import sequence.Playing;

public class TowerControler {
    private Playing playing;
    private BufferedImage[] pokemons;
    private ATower tower;

    public TowerControler(Playing playing){
        this.playing = playing;

        loadTower();
        initTower();
    }

    private void initTower() {
        tower = new ATower(3*32, 6*32, 0, 0);
    }

    public void update(){
        
    }

    private void loadTower() {
        BufferedImage minions = LoadSave.getSpritesMinions();
        pokemons = new BufferedImage[3];
        for (int i = 0; i < 3; i++){
            pokemons[i] = minions.getSubimage((4+i)*32, 32, 32, 32);
        }
    }

    public void draw(Graphics g){
        g.drawImage(pokemons[1], tower.getX(), tower.getY(), null);
    }

    public BufferedImage[] getPokemonsImgs(){
        return pokemons;
    }






    
    public Playing getPlaying() {
        return playing;
    }
}
