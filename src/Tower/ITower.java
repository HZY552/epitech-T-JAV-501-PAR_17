package Tower;
/**
 * ITower
 */
public interface ITower {
    public void upgradeDamage();
    public void upgradeRange();
    public int getLevel();
    public int getTargetNumber();
    public void setDamage(float damage);
    public float getDamage();
    public void setRange(float range);
    public float getRange();
    public int getX();
    public int getY();
    public int getTowerType();
    public int getId();
}
