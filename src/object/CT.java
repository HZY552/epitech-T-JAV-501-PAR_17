package object;

import java.awt.geom.Point2D;

public class CT {   
    private Point2D.Float pos;
    private int id, CTtype;
    private boolean active = true;

    public CT(float x, float y, int id, int CType){
        pos = new Point2D.Float(x,y);
        this.id = id;
        this.CTtype = CType;
    }

    public void move(float x, float y){
        pos.x = x;
        pos.y = y;
    }
    public int getCTtype() {
        return CTtype;
    }
    public int getId() {
        return id;
    }
    public Point2D.Float getPos() {
        return pos;
    }
    public void setPos(Point2D.Float pos) {
        this.pos = pos;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
}
