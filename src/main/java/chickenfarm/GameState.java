package chickenfarm;

import java.util.Map;

public class GameState {

    public int chickens;
    public double money;
    public double eggs;
    public Map<String, double[]> upgrades;
    public boolean autoSell;

    public GameState(int chickens, double money, double eggs, Map<String, double[]> upgrades, boolean autoSell) {
        this.chickens = chickens;
        this.money = money;
        this.eggs = eggs;
        this.upgrades = upgrades;
        this.autoSell = autoSell;
    }
}
