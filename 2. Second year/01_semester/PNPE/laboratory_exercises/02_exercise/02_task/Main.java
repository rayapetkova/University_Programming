import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter radius: ");
        double radius = scanner.nextDouble();

        Circle circle = new Circle(radius);

        System.out.printf("Circle area: %.2f", circle.area());
    }
}