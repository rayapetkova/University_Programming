import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Item> items = List.of(
            new Item("Food", 12),
            new Item("Food", 8),
            new Item("Drink", 3),
            new Item("Drink", 5),
            new Item("Book", 20)
        );

        Map<String, List<Item>> grouped = items.stream().collect(Collectors.groupingBy(item -> item.category));

        System.out.println(grouped);
    }
}