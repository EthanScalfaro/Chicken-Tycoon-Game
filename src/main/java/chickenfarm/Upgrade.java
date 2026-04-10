package chickenfarm;
public abstract class Upgrade {
    protected String type;
    protected double baseCost;
    protected double costInc;
    protected int level;
    protected int maxLevel;
    protected double baseMultiplier;
    protected double multiplierInc;

    public Upgrade(String type, double baseCost, double costInc, double baseMultiplier, double multiplierInc, int maxLevel) {
        this.type = type;
        this.baseCost = baseCost;
        this.costInc = costInc;
        this.baseMultiplier = baseMultiplier;
        this.multiplierInc = multiplierInc;
        this.maxLevel = maxLevel;
        this.level = 0;
    }

    public boolean canUpgrade() {
        return level < maxLevel;
    }

    public void levelUp() {
        if (canUpgrade()) {
            level++;
        }
    }

    public double getCost() {
        return baseCost * Math.pow(costInc, level);
    }

    public double getMultiplier() {
        if(level != 0)
            return (level * multiplierInc) + 1;
        return 1.00;
    }

    public int getLevel() {
        return level;
    }

    public int getMaxLevel() {
        return maxLevel;
    }

    public String getType() {
        return type;
    }


}
