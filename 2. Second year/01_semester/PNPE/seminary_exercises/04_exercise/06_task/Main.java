import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = List.of(
            new Student("Raya",5),
            new Student("Raya1",6),
            new Student("Raya2",4),
            new Student("Raya3",6)
        );

        List<String> excellentStudents = students.stream().filter(student -> student.grade == 6).map(student -> student.name).sorted().toList();

        System.out.println(excellentStudents);
    }
}