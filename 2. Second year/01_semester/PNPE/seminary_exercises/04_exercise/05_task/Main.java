import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> nums = List.of(2, 3, 3, 4, 5, 8, 5, 5);

        List<Integer> result = nums.stream().distinct().toList();

        System.out.println(result);
    }
}