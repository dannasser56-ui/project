import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        RegistrationSystem system = new RegistrationSystem();

        String choice = "";

        while (!choice.equals("0")) {

            System.out.println("\nStudent Course Registration System");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Display Available Courses");
            System.out.println("4. Register Student");
            System.out.println("5. Display Registered Courses");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextLine();

            if (choice.equals("1")) {

                System.out.print("Student ID: ");
                String id = input.nextLine();

                System.out.print("Student Name: ");
                String name = input.nextLine();

                system.addStudent(id, name);

            } else if (choice.equals("2")) {

                System.out.print("Course ID: ");
                String id = input.nextLine();

                System.out.print("Course Name: ");
                String name = input.nextLine();

                system.addCourse(id, name);

            } else if (choice.equals("3")) {

                system.displayCourses();

            } else if (choice.equals("4")) {

                System.out.print("Student ID: ");
                String studentId = input.nextLine();

                System.out.print("Course ID: ");
                String courseId = input.nextLine();

                system.registerStudent(studentId, courseId);

            } else if (choice.equals("5")) {

                System.out.print("Student ID: ");
                String id = input.nextLine();

                system.displayRegisteredCourses(id);

            } else if (choice.equals("0")) {

                System.out.println("Goodbye!");

            } else {

                System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}