package chickenfarm;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class Game {
    private Farmer farmer;
    private Farm farm;

    public Game() {
        farmer = new Farmer(0);
        farm = new Farm(farmer);
    }

    public void buyChicken() {
        farm.buyChicken();
    }

    public void buyUpgrade(String type) {
        Upgrade upgrade = farm.getUpgrade(type);
        if (upgrade != null) {
            farm.buyUpgrade(upgrade);
        }
    }

    public Map<String, double[]> getUpgradeInfo() {
        return farm.getUpgradeInfo();
    }

    public int getUpgradeLevel(String type) {
        Upgrade upgrade = farm.getUpgrade(type);
        if (upgrade != null) {
            return upgrade.getLevel();
        }
        return 0;
    }

    public double getUpgradeCost(String type) {
        Upgrade upgrade = farm.getUpgrade(type);
        if (upgrade != null) {
            return upgrade.getLevel();
        }
        return 0;
    }
    public void tick() {
        farm.eggGenerator();
    }

    public void sellEggs() {
        farm.sellEggs();
    }

    public int getChickenCount() {
        return farm.getChickenCount();
    }

    public int getMoney() {
        return (int) farmer.getMoney();
    }

    public int getEggCount() {
        return (int) farm.getEggCount();
    }

    public boolean isAutoSellEnabled() {
        return farm.isAutoSellEnabled();
    }

    public void toggleAutoSell() {
        if (isAutoSellEnabled()) {
            farm.disableAutoSell();
        } else {
            farm.enableAutoSell();
        }
    }


}