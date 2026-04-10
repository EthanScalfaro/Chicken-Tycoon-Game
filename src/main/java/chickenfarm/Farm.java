package chickenfarm;

import java.util.HashMap;
import java.util.Map;

public class Farm {
    private int chickens;
    private double eggs;
    private boolean autoSell;
    private Farmer farmer;
    private double multiplier;
    private BetterProduction productionUpgrade;
    private GoldenEgg goldenEggUpgrade;
    private AutoSell autoSellUpgrade;


    public Farm(Farmer farmer) {
        this.farmer = farmer;
        chickens = 1;
        eggs = 0;
        multiplier = 1.00;
        autoSell = false;
        productionUpgrade = new BetterProduction();
        goldenEggUpgrade = new GoldenEgg();
        autoSellUpgrade = new AutoSell();
    }

    public Upgrade getUpgrade(String type) {
        if (type.equals("EggProduction")) {
            return productionUpgrade;
        }
        if (type.equals("GoldenEgg")) {
            return goldenEggUpgrade;
        }
        if (type.equals("AutoSell")) {
            return autoSellUpgrade;
        }
        return null;
    }

    public Map<String, double[]> getUpgradeInfo() {
        Map<String, double[]> info = new HashMap<>();
        info.put("EggProduction", new double[]{productionUpgrade.getLevel(), productionUpgrade.getCost(), productionUpgrade.getMaxLevel()});
        info.put("GoldenEgg", new double[]{goldenEggUpgrade.getLevel(), goldenEggUpgrade.getCost(), goldenEggUpgrade.getMaxLevel()});
        info.put("AutoSell", new double[]{autoSellUpgrade.getLevel(), autoSellUpgrade.getCost(), autoSellUpgrade.getMaxLevel()});
        return info;
    }

    public void buyUpgrade(Upgrade upgrade) {
        if (upgrade.canUpgrade() && farmer.getMoney() >= upgrade.getCost()) {
            farmer.spendMoney(upgrade.getCost());
            upgrade.levelUp();
        }
    }

    public void eggGenerator() {
        eggs += (chickens * productionUpgrade.getMultiplier());
        if (autoSell) {
            sellEggs();
        }
    }

    public void sellEggs() {
        double amount = eggs * goldenEggUpgrade.getMultiplier();       //replace with eggPrice
        farmer.addMoney(amount);
        eggs = 0;
    }

    public void buyChicken() {
        if (farmer.getMoney() > (chickens * 2)) {
            farmer.spendMoney(chickens * 2);
            chickens++;
        }
    }

    public void enableAutoSell() {
        autoSell = true;
    }

    public void disableAutoSell() {
        autoSell = false;
    }

    public int getChickenCount() {
        return chickens;
    }

    public int getEggCount() {
        return (int) eggs;
    }

    public boolean isAutoSellEnabled() {
        return autoSell;
    }
}
