public abstract class BankAccount {
    private double money;

    public BankAccount(double money) {
        this.money = money;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public abstract double calculateBalance(int period, double interest);

    public void addMoney(double newMoney) {
        money += newMoney;
    }

    public void removeMoney(double newMoney) {
        money -= newMoney;
    }
}