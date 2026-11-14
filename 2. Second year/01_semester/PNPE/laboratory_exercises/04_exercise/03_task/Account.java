public abstract class Account implements BankOperator {
    private double money;

    public Account(double money) {
        this.money = money;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public abstract double calculateBalance();

    @Override
    public void addMoney(double newMoney) {
        money += newMoney;
    }

    @Override
    public void removeMoney(double newMoney) throws ShortFundsException {
        if (newMoney > money) {
            throw new ShortFundsException("No enough money.");
        }

        money -= newMoney;
    }
}