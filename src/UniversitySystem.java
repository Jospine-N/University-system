import java.util.ArrayList;
import java.util.List;

public class UniversitySystem {




        private List<Student> students = new ArrayList<>();
        private List<Course> courses = new ArrayList<>();

        // Register student
        public void registerStudent(Student student) throws Exception {
            for (Student student1 : students) {
                if (student1.getId() == student.getId()) {
                    throw new Exception("Student already exists!");
                }
            }
            students.add(student);
            System.out.println("Student registered.");
        }

        // Register course
        public void registerCourse(Course c) throws Exception {
            for (Course co : courses) {
                if (co.getId() == c.getId()) {
                    throw new Exception("Course already exists!");
                }
            }
            courses.add(c);
            System.out.println("Course registered.");
        }

        // Find student
        public Student findStudent(int id) throws Exception {
            for (Student student : students) {
                if (student.getId() == id) return student;
            }
            throw new Exception("Student not found!");
        }

        // Find course
        public Course findCourse(int id) throws Exception {
            for (Course course : courses) {
                if (course.getId() == id) return course;
            }
            throw new Exception("Course not found!");
        }

        // Enroll
        public void enroll(int studentId, int courseId) throws Exception {
            Student student = findStudent(studentId);
            Course course = findCourse(courseId);

            for (Enrollment enrollment : student.getEnrollments()) {
                if (enrollment.getCourse().getId() == courseId) {
                    throw new Exception("Already enrolled!");
                }
            }

            Enrollment enrollment = new Enrollment(student, course);
            student.addEnrollment(enrollment);

            System.out.println("Enrollment successful.");
        }

        // Assign grade
        public void assignGrade(int studentId, int courseId, double grade) throws Exception {
            Student student = findStudent(studentId);

            for (Enrollment enrollment : student.getEnrollments()) {
                if (enrollment.getCourse().getId() == courseId) {
                    enrollment.setGrade(grade);
                    System.out.println("Grade assigned.");
                    return;
                }
            }

            throw new Exception("Enrollment not found!");
        }

        // View student report
        public void printReport(int studentId) throws Exception {
            Student student = findStudent(studentId);

            System.out.println("Student: " + student.getName());

            for (Enrollment enrollment : student.getEnrollments()) {
                System.out.println(
                        "Course: " + enrollment.getCourse().getName() +
                                ", Grade: " + enrollment.getGrade()
                );
            }

            System.out.println("GPA: " + student.calculateGPA());
        }
    }

