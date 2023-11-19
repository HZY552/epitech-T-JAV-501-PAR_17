package Controler;

import java.util.ArrayList;

import Monsters.Enemy;

import static Save.Constants.Towers.BULBASAUR;
import static Save.Constants.Towers.CHARMENDER;
import static Save.Constants.Towers.SQUIRTLE;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Save.LoadSave;

import Tower.APokemon;
import object.CTAttack;
import sequence.Playing;
import static Save.Constants.CT.*;


public class CTControler {
    private Playing playing;

    private ArrayList<CTAttack> ct_arr= new ArrayList<>();
    private BufferedImage[] ct_imgs;
    private int ct_id = 0;
    
    public CTControler(Playing playing){
        this.playing = playing;
        importImgs();
    }

    public void update(){
        for(CTAttack c : ct_arr){
            if(c.isActive()){
                c.move();
                if(isHittingEnemy(c)){
                    c.setActive(false);
                }
            }
        }

    }

    private boolean isHittingEnemy(CTAttack c) {
        for(Enemy e : playing.getMonsterControler().getEnemies()){
            if(e.getRectangle().contains(c.getPos())){
                System.out.println(c.getDamage());
                e.hurt(c.getDamage());
                return true;
            }
        }
        return false;
    }

    private void importImgs(){
        BufferedImage poke = LoadSave.getSpritesMinions();
        ct_imgs = new BufferedImage[3];
        for(int i = 0; i < 3; i++){
            ct_imgs[i] = poke.getSubimage((7+i) * 32 , 32, 32,32 );
        }
    }

    public void newCT(APokemon p, Enemy e){
        int type = getCtType(p);

        int xDist = (int) (p.getX() - e.getX());
        int yDist = (int) (p.getY() - e.getY());
        int totDis = Math.abs(xDist) + Math.abs(yDist);

        float xPer = (float) Math.abs(xDist) / totDis;

        float xSpeed = xPer * Save.Constants.CT.GetSpeed(type);
        float ySpeed = Save.Constants.CT.GetSpeed(type) - xSpeed;

        if(p.getX() > e.getX()){
            xSpeed *= 1;
        }
        if(p.getY() > e.getY()){
            ySpeed *= 1;
        }

        ct_arr.add(new CTAttack(p.getX() + 16, p.getY() + 16, xSpeed, ySpeed,p.getDamage(), ct_id++, type));
    }

    private int getCtType(APokemon p) {
        switch (p.getTowerType()) {
            case CHARMENDER:
                return FEU;
            case BULBASAUR: 
                return FEUILLE;
            case SQUIRTLE:
                return EAU;
            default:
                return 0;
        }
    }

    public void draw(Graphics g){
        for(CTAttack a : ct_arr){
            if(a.isActive()){
                g.drawImage(ct_imgs[a.getCTtype()], (int)a.getPos().x, (int)a.getPos().y, null);
            }
        }
    }




    public Playing getPlaying() {
        return playing;
    }
}
