public class Main {
    public static void main(String[] args) {
        OrdinaryAccount ordinaryAccount = new OrdinaryAccount(1000);
        SpecialAccount specialAccount = new SpecialAccount(500);

        ordinaryAccount.addMoney(500);
        specialAccount.addMoney(300);

        System.out.printf("Ordinary account money: %.2f%n", ordinaryAccount.getMoney());
        System.out.printf("Special account money: %.2f%n", specialAccount.getMoney());

        try {
            ordinaryAccount.removeMoney(200);
            specialAccount.removeMoney(100);

            System.out.println("Money withdrawn successfully.");
        } catch (ShortFundsException e) {
            System.out.printf("Error: %s%n", e.getMessage());
        }

        try {
            ordinaryAccount.removeMoney(5000);
        } catch (ShortFundsException e) {
            System.out.printf("Error: %s%n", e.getMessage());
        }

        System.out.printf("Ordinary account balance: %.2f%n", ordinaryAccount.calculateBalance());
        System.out.printf("Special account balance: %.2f%n", specialAccount.calculateBalance());
    }
}
