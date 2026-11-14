import java.util.ArrayList;

public class Maths extends Course {
    public Maths(String name) {
        super(name);
    }

    @Override
    public double averageGrade() {
        double sumGrades = 0;
        int gradesCount = 0;

        for (Student student : students) {
            for (int grade : student.getGrades()) {
                if (grade >= 3) {
                    sumGrades += grade;
                    gradesCount++;
                }
            }
        }

        return sumGrades / gradesCount;
    }
}
