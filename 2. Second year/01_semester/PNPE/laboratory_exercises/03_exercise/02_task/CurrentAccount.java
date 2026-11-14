public class CurrentAccount extends BankAccount {
    public CurrentAccount(double money) {
        super(money);
    }

    @Override
    public double calculateBalance(int period, double interest) {
        return getMoney() + (interest * period) * 2;
    }
}