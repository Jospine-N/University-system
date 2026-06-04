import java.util.ArrayList;
import java.util.List;

public class Student {

        private int id;
        private String name;
        private List<Enrollment> enrollments;

        public Student(int id, String name) {
            this.id = id;
            this.name = name;
            this.enrollments = new ArrayList<>();
        }

        public int getId() { return id; }
        public String getName() { return name; }

        public List<Enrollment> getEnrollments() {
            return enrollments;
        }

        public void addEnrollment(Enrollment e) {
            enrollments.add(e);
        }

        // Calculate GPA
        public double calculateGPA() {
            if (enrollments.isEmpty()) return 0;

            double total = 0;
            for (Enrollment enrollment : enrollments) {
                total += enrollment.getGrade();
            }
            return total / enrollments.size();
        }
    }

