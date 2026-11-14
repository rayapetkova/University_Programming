public class Main {
    public static void main(String[] args) {
        Cafe cafe = new Cafe();

        Coffee arabica = new Coffee(
            "Arabica",
            5.50,
            10,
            "Arabica",
            80
        );

        Coffee robusta = new Coffee(
                "Robusta",
                4.00,
                5,
                "Robusta",
                120
        );


        Tea greenTea = new Tea(
                "Green Tea",
                3.50,
                8,
                "Green",
                5
        );


        Tea blackTea = new Tea(
                "Black Tea",
                4.20,
                3,
                "Black",
                7
        );

        try {
            cafe.addProduct(arabica);
            cafe.addProduct(robusta);
            cafe.addProduct(greenTea);
            cafe.addProduct(blackTea);
        } catch (InvalidProductException e) {
            System.out.printf("%s%n", e.getMessage());
        }

        System.out.println("Before selling: ");
        cafe.printProducts();

        try {
            cafe.sellProduct(arabica);
            cafe.sellProduct(greenTea);
        } catch (InvalidProductCountException e) {
            System.out.printf("%s%n", e.getMessage());
        }

        System.out.println("\nAfter selling:");
        cafe.printProducts();
    }
}
