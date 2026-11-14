public class Coffee extends Product {
    public String typeCoffee;
    public int caffeine;

    public Coffee(String name, double price, int count, String typeCoffee, int caffeine) {
        super(name, price, count);
        this.typeCoffee = typeCoffee;
        this.caffeine = caffeine;
    }
}
