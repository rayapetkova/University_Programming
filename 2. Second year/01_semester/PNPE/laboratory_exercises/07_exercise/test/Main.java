import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();

        students.put(1001, "Ivan");
        students.put(1002, "Maria");
        students.put(1003, "Pesho");

        System.out.println(students.get(1001));
        System.out.println(students.containsKey(1004));
    }
}
