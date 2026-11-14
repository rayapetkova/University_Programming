public interface BankOperator {
    void addMoney(double newMoney);
    void removeMoney(double newMoney) throws ShortFundsException;
}
