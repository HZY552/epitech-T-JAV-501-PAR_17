package Tower;

public class ATower {
    private int x, y, id, towerType;


    public ATower(int x, int y, int id, int towerType){
        this.x = x;
        this.y = y;
        this.id = id; 
        this.towerType = towerType;
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getTowerType() {
        return towerType;
    }
    public int getId() {
        return id;
    }
}
