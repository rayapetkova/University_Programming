public class Main {
    public static void main(String[] args) {
        Person bobi = new Person("Bobi", 15);

        Person sasha = new Person();
        sasha.setName("Sasha");
        sasha.setAge(20);

        System.out.printf("Name: %s, Age: %d%n", bobi.getName(), bobi.getAge());
        System.out.printf("Name: %s, Age: %d", sasha.getName(), sasha.getAge());
    }
}