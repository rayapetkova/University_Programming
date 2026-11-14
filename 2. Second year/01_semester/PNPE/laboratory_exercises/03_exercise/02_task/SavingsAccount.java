public class SavingsAccount extends BankAccount {
    public SavingsAccount(double money) {
        super(money);
    }
    
    @Override
    public double calculateBalance(int period, double interest) {
        return getMoney() + (interest * period);
    }
}