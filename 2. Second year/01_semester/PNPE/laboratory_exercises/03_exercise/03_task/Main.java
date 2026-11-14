import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Student vanko = new Student(
            "Vanko",
            new ArrayList<>(Arrays.asList(4, 3, 5, 6))
        );

        Student maria = new Student(
                "Maria",
                new ArrayList<>(Arrays.asList(6,6,5,4,5))
        );

        Course[] courses = {
            new Maths("Mathematics"),
            new IT("Informatics");
        }

        courses[0].addToCourse(maria);
        courses[0].addToCourse(vanko);

        courses[1].addToCourse(maria);

        for (Course course : courses) {
            System.out.println(course.name);
            System.out.println(course.averageGrade());
        }
    }
}
