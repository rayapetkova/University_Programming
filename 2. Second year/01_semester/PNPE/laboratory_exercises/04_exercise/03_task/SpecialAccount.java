public class SpecialAccount extends Account {
    public SpecialAccount(double money) {
        super(money);
    }

    @Override
    public double calculateBalance() {
        return getMoney() * 2;
    }
}
