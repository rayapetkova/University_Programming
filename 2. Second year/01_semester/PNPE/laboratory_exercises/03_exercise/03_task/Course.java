import java.util.ArrayList;

public abstract class Course {
    public String name;
    public ArrayList<Student> students;

    public Course(String name) {
        this.name = name;
        this.students = new ArrayList<>();
    }

    public void addToCourse(Student student) {
        students.add(student);
    }

    public abstract double averageGrade();
}