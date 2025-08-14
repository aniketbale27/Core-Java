package demostudentmanagementsystem;
import java.util.Scanner ;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course and Marks to Student");
            System.out.println("3. Display Student Info by ID");
            System.out.println("4. Display All Students");
            System.out.println("5. Generate Grade Report by Student ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter student name: ");
                String name = scanner.nextLine();
                System.out.print("Enter student ID: ");
                int id = scanner.nextInt();
                sms.addStudent(name, id);
            } else if (choice == 2) {
                System.out.print("Enter student ID: ");
                int id = scanner.nextInt();
                Student s = sms.findStudentById(id);
                if (s != null) {
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter course name: ");
                    String cname = scanner.nextLine();
                    System.out.print("Enter course ID: ");
                    int cid = scanner.nextInt();
                    System.out.print("Enter marks: ");
                    int marks = scanner.nextInt();
                    Course c = new Course(cname, cid);
                    c.setMarks(marks);
                    s.addCourse(c);
                } else {
                    System.out.println("Student not found.");
                }
            } else if (choice == 3) {
                System.out.print("Enter student ID: ");
                int id = scanner.nextInt();
                Student s = sms.findStudentById(id);
                if (s != null) {
                    s.displayDetails();
                } else {
                    System.out.println("Student not found.");
                }
            } else if (choice == 4) {
                sms.displayAllStudents();
            } else if (choice == 5) {
                System.out.print("Enter student ID: ");
                int id = scanner.nextInt();
                Student s = sms.findStudentById(id);
                if (s != null) {
                    GradeReport.generate(s);
                } else {
                    System.out.println("Student not found.");
                }
            } else if (choice == 6) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}