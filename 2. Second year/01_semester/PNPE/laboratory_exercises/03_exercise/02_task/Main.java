public class Main {
    public static void main(String[] args) {
        SavingsAccount savingsAccount = new SavingsAccount(1000);
        CurrentAccount currentAccount = new CurrentAccount(3000);

        savingsAccount.addMoney(1000);
        currentAccount.addMoney(500);
        currentAccount.removeMoney(200);

        System.out.printf("Savings account balance: %.2f", savingsAccount.calculateBalance(12, 3));
        System.out.printf("Current account balance: %.2f", currentAccount.calculateBalance(6, 1));
    }
}