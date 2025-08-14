import java.util.Scanner;

public class CourseEnrollmentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Course Enrollment System");
        System.out.println("Select a course platform:");
        System.out.println("1. Coursera");
        System.out.println("2. Udemy");
        System.out.println("3. Offline Institute");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        CoursePlatform platform;

        switch (choice) {
            case 1:
                platform = new Coursera();
                break;
            case 2:
                platform = new Udemy();
                break;
            case 3:
                platform = new OfflineInstitute();
                break;
            default:
                System.out.println("Invalid choice. Please restart.");
                sc.close();
                return;
        }

        System.out.println("--- Course Details ---");
        platform.enrollCourse();
        platform.showCourses();
        platform.courseDuration();
        System.out.println("Enrollment Confirmed!");

        sc.close();
    }
}