import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);
                UniversitySystem system = new UniversitySystem();

                boolean running = true;

                while (running) {
                    System.out.println("===== MENU =====");
                    System.out.println("1. Register Student");
                    System.out.println("2. Register Course");
                    System.out.println("3. Enroll Student");
                    System.out.println("4. Assign Grade");
                    System.out.println("5. View Report");
                    System.out.println("6. Exit");

                    int choice = sc.nextInt();

                    try {
                        switch (choice) {

                            case 1:
                                System.out.print("ID: ");
                                int studentId = sc.nextInt();
                                System.out.print("Name: ");
                                String sstudentName = sc.next();
                                system.registerStudent(new Student(studentId,sstudentName));
                                break;

                            case 2:
                                System.out.print("ID: ");
                                int courseId = sc.nextInt();
                                System.out.print("Name: ");
                                String courseName = sc.next();
                                system.registerCourse(new Course(courseId, courseName));
                                break;

                            case 3:
                                System.out.print("Student ID: ");
                                int enrollStudentid = sc.nextInt();
                                System.out.print("Course ID: ");
                                int enrollCourseid = sc.nextInt();
                                system.enroll(enrollStudentid,enrollCourseid);
                                break;

                            case 4:
                                System.out.print("Student ID: ");
                                int gradeStudentid = sc.nextInt();
                                System.out.print("Course ID: ");
                                int gradeCourseid = sc.nextInt();
                                System.out.print("Grade: ");
                                double grade = sc.nextDouble();
                                system.assignGrade(gradeStudentid,gradeCourseid, grade);
                                break;

                            case 5:
                                System.out.print("Student ID: ");
                                int reportid = sc.nextInt();
                                system.printReport(reportid);
                                break;

                            case 6:
                                running = false;
                                System.out.println("thank you for working with us");
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }


            }
        }


