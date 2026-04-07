import controller.CourseController;
import controller.StudentController;
import entity.Student;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentController studentController = new StudentController();
        CourseController courseController = new CourseController();
        Scanner scanner = new Scanner(System.in);
        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Student In Courses");
            System.out.println("3. View Student Courses");
            System.out.println("4. Add Courses");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    studentController.add();
                    break;

                case 2:
                    studentController.addStudentInCourse();
                    break;

                case 3:
                    studentController.viewStudentCourses();
                    break;

                case 4:
                    courseController.createCourse();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");


            }
        }
    }
}