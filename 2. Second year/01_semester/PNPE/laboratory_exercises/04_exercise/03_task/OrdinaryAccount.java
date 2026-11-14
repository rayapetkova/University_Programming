public class OrdinaryAccount extends Account {
    public OrdinaryAccount(double money) {
        super(money);
    }

    @Override
    public double calculateBalance() {
        return getMoney() * 1.2;
    }
}
