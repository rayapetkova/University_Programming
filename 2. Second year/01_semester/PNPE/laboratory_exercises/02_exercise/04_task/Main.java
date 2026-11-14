public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.printf("%s%n", dog.sound());
        System.out.printf("%s%n", cat.sound());
    }
}