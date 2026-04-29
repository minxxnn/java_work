package state;

public class VendingMachineState {
    private int money;
    private int profit;

    public int getMoney() {
        return money;
    }

    public int getProfit() {
        return profit;
    }

    public void addMoney(int amount) {
        money += amount;
    }

    public void deductMoney(int amount) {
        money -= amount;
    }

    public void addProfit(int amount) {
        profit += amount;
    }

    public void resetMoney() {
        money = 0;
    }
}
