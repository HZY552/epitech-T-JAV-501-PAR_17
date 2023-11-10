package object;

import java.awt.image.BufferedImage;

public class Material {
    private BufferedImage sprite;
    private int id;
    private String name;

    public Material(BufferedImage s,int id, String name){
        this.sprite = s;
        this.id = id;
        this.name = name;
    }

    public BufferedImage getSprite(){
        return sprite;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
