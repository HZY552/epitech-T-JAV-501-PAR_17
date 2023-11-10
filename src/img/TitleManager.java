import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class TitleManager {
    public Tile GRASS, WATER, ROAD, BL_WATER_CORNER, TL_WATER_CORNER ;
    private BufferedImage atlas;
    public ArrayList<Tile> tiles = new ArrayList<>();

    public TitleManager() {
        loadAtalas();
        createTiles();
    }
    
    private void createTile() {
        int id = 0;
        tiles.add(GRASS = new Title(getSprite(9,0), id++, "Grass"));
        tiles.add(WATER = new Tile(getSprite(0,0), id++, "Water"));
        tiles.add(ROAD = new Tile(getSprite(8,0), id++, "Road"));
        tiles.add(BL_WATER_CORNER = new Tile(ImgFix.buildImg(getImgs(0,0,5,0)), id++, "BL_Water_Corner"));
        tiles.add(TL_WATER_CORNER = new Tile(ImgFix.getBuildRotImg(getImgs(0,0,5,0),90,1), id++, "TL_Water_Corner"));
    }

    private BufferedImage[] getImgs(int firstX, int firstY, int secondX, int secondY) {
        return new BufferedImage[] { getSprite(firstX, firstY), getSprite(secondX, secondY) };

    }

    private void loadAtalas() {
        atlas = LoadSave.getSpriteAtlas();
    }

    public Tile getTile(int id) {
        return tiles.get(id);
    }

    public BufferedImage getSprite(int id) {
        return tiles.get(id).getSprite();
    }


}
