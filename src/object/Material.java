package object;

import java.awt.image.BufferedImage;

public class Material {
    private BufferedImage sprite;

    public Material(BufferedImage s){
        this.sprite = s;
    }

    public BufferedImage getSprite(){
        return sprite;
    }

    
}
