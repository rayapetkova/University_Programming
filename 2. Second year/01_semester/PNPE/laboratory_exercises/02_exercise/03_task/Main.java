import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        double width = scanner.nextDouble();
        double height = scanner.nextDouble();

        Figure rectangle = new Figure(width, height);

        System.out.printf("Area: %.2f", rectangle.rectangleArea());
    }
}

