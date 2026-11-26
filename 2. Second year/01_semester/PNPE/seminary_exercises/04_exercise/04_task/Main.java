import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 1, 9, 2, 8);

        List<Integer> sorted = numbers.stream().sorted(Comparator.reverseOrder()).toList();

        System.out.println(sorted);
    }
}