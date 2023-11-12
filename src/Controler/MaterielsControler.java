package Controler;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Save.LoadSave;
import object.Material;

public class MaterielsControler {
    public Material GRASS,WATER,ROAD;
    public BufferedImage minions;
    public ArrayList<Material> materials = new ArrayList<>();

    public MaterielsControler(){
        loadSprites();
        createMaterials();
        
    }

    private void createMaterials(){
        
        int id = 0;
        materials.add(GRASS = new Material(getSprite(9, 0),id++,"Grass")); //[0] = grass
        materials.add(WATER = new Material(getSprite(3, 0),id++,"Water"));//[1] = water
        materials.add(ROAD = new Material(getSprite(8, 0),id++,"Road"));//[2] = road 

    }

    private void loadSprites() {
        minions = LoadSave.getSpritesMinions();
    }

    public BufferedImage getSprite(int i){
        return materials.get(i).getSprite();
    }

    private BufferedImage getSprite(int xCoord, int yCoord){
        return minions.getSubimage(xCoord*32, yCoord*32, 32, 32);
    }

    public Material getMaterial(int id) {
        return materials.get(id);
    }
}
