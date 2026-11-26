public class Item {
    String category;
    double price;

    public Item(String category, double price) {
        this.category = category;
        this.price = price;
    }

    @Override
    public String toString() {
        return category + " " + price;
    }
}