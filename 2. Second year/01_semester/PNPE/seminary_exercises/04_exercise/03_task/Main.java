import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> words = List.of("Raya", "Aura", "Farming", "Nmz", "Tukanesh");

        List<String> result = words.stream().filter(word -> word.length() > 4).filter(word -> Character.isUpperCase(word.charAt(0))).toList();

        System.out.println(result);
    }
}