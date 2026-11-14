import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        String text = scanner.nextLine();
        String[] words = text.split("[^А-Яа-я]+");

        ArrayList<String> palindromes = new ArrayList<String>();

        for (String word : words) {
            String reversedWord = new StringBuilder(word).reverse().toString();

            if (word.length() > 1
                && word.equalsIgnoreCase(reversedWord)
                && !palindromes.contains(word)
            ) {
                palindromes.add(word);
            }
        }

        System.out.print("Palindromes: ");

        for (int i = 0; i < palindromes.size(); i++) {
            System.out.print(palindromes.get(i));

            if (i != palindromes.size() - 1) {
                System.out.print(", ");
            }
        }
    }
}

