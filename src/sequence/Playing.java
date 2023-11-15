package sequence;

import java.awt.Graphics;

import Controler.MonsterControler;
import Controler.TowerControler;
import Save.LoadSave;
import main.Game;
import ui.ActionBar;

public class Playing extends GameInter implements ISequence{

    private int[][] lvl;

    private int mouseX, mouseY;
    private ActionBar bottomBar;
    private MonsterControler monsterControler;
    private TowerControler towerControler;

    
    public Playing(Game game){
        super(game);
        loadDefaultlvl();
        bottomBar = new ActionBar(0, 640, 640, 100, this);
        monsterControler = new MonsterControler(this);
        towerControler = new TowerControler(this);

    }


    public void update(){
        updateTime();
        monsterControler.update();
        towerControler.update();
    }


    @Override
    public void render(Graphics g){
        drawlevel(g);
        bottomBar.draw(g);
        towerControler.draw(g);
        monsterControler.draw(g);
        
    }


    public void saveLevel(){
        LoadSave.saveLevel("new_lvl", lvl);
    }

    private void loadDefaultlvl() {
        lvl = LoadSave.GetLvlData("new_lvl");
    }

        

    private void drawlevel(Graphics g){
        for (int y = 0; y<lvl.length; y++){
            for (int x = 0; x<lvl[y].length; x++){
                int id = lvl[y][x];
                if(isAnimation(id)){
                    g.drawImage(getSprite(id,animation), x*32, y*32, null);
                }else{
                    g.drawImage(getSprite(id), x*32, y*32, null);
                }
            }
        }
    }

    public int getTileType(int x,int y){
        int xCord = x / 32;
        int yCord = y / 32;
        if (xCord < 0 || xCord > 19){
            return 0;
        }

        if (yCord < 0 || yCord > 19){
            return 0;
        }

        int id = lvl[y / 32][x / 32];
        return game.getMaterielsControler().getTile(id).getTileType();
    }

    public void setLvl(int[][] lvl){
        this.lvl = lvl;
    }

    public void mouseClicked(int x, int y) {
        if(y>=640){
            bottomBar.mouseClicked(x, y);
        }else{
        }
    }

    @Override
    public void mouseMoved(int x, int y) {
        if(y>=640){
            bottomBar.mouseMoved(x, y);
        }else{
            mouseX = (x / 32) * 32;
            mouseY = (y / 32) * 32;
        }
    }

    @Override
    public void mousePressed(int x, int y) {
        if(y>=640){
            bottomBar.mousePressed(x, y);
        }
    }

    @Override
    public void mouseReleased(int x, int y) {
        bottomBar.mouseReleased(x, y);
    }

    @Override
    public void mouseDragged(int x, int y) {

    }

    public TowerControler getTowerControler() {
        return towerControler;
    }
    public MonsterControler getMonsterControler() {
        return monsterControler;
    }
    public int getMouseX() {
        return mouseX;
    }
    public int getMouseY() {
        return mouseY;
    }

}
