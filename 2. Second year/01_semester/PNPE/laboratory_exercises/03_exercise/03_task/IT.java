import java.util.ArrayList;

public class IT extends Course {
    public IT(String name) {
        super(name);
    }

    @Override
    public double averageGrade() {
        double sumGrades = 0;
        int gradesCount = 0;

        for (Student student : students) {
            for (int grade : student.getGrades()) {
                sumGrades += grade;
                gradesCount++;
            }
        }

        return sumGrades / gradesCount;
    }
}
