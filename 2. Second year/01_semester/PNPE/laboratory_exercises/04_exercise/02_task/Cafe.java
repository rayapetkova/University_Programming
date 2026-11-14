import java.util.ArrayList;

public class Cafe implements Shop {
    public ArrayList<Coffee> coffees;
    public ArrayList<Tea> teas;

    public Cafe() {
        coffees = new ArrayList<>();
        teas = new ArrayList<>();
    }

    @Override
    public void addProduct(Product product) throws InvalidProductException {
        if (product.price < 0 || product.count < 0) {
            throw new InvalidProductException("Invalid price or count");
        }

        if (product instanceof Coffee) {
            coffees.add((Coffee) product);
        } else if (product instanceof Tea) {
            teas.add((Tea) product);
        }
    }

    @Override
    public void sellProduct(Product product) throws InvalidProductCountException {
        for (Coffee coffee : coffees) {
            if (coffee.name.equals(product.name)) {
                if (coffee.count >= 1) {
                    coffee.count--;
                } else {
                    throw new InvalidProductCountException("No more count.");
                }
            }
        }

        for (Tea tea : teas) {
            if (tea.name.equals(product.name)) {
                if (tea.count >= 1) {
                    tea.count--;
                } else {
                    throw new InvalidProductCountException("No more count.");
                }
            }
        }
    }

    @Override
    public void printProducts() {
        System.out.printf("Coffees: %n");

        for (Coffee coffee : coffees) {
            System.out.printf("%s (price: %.2f, count: %d)", coffee.name, coffee.price, coffee.count);
        }

        System.out.printf("Teas: %n");

        for (Tea tea: teas) {
            System.out.printf("%s (price: %.2f, count: %d)", tea.name, tea.price, tea.count);
        }
    }
}
