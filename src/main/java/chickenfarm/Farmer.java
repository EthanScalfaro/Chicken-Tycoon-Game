package chickenfarm;
public class Farmer {
    private double money;

    public Farmer(double money) {
        this.money = money;
    }

    public double getMoney() {
        return money;
    }

    public void addMoney(double amount) {
        money += amount;
    }

    public void spendMoney(double cost) {
        money -= cost;
    }
}
