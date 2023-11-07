package Tower;
/**
 * ITower
 */
public interface ITower {
    public void upgradeDamage();
    public void upgradeRange();
    public int getLevel();
    public int getTargetNumber();
    public void setDamage();
    public int getDamage();
    public void setRange();
    public int getRange();
}
