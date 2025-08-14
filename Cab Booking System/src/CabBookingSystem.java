import java.util.Scanner ;

public class CabBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Cab Booking System ");
        System.out.println("Choose a cab provider:");
        System.out.println("1. Ola");
        System.out.println("2. Uber");
        System.out.println("3. AutoRickshaw");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        CabBooking cab;

        switch (choice) {
            case 1:
                cab = new Ola();
                break;
            case 2:
                cab = new Uber();
                break;
            case 3:
                cab = new AutoRickshaw();
                break;
            default:
                System.out.println("Invalid choice. Please restart the app.");
                sc.close();
                return;
        }

        System.out.println("--- Booking Summary ---");
        cab.bookCab();
        cab.showFare();
        cab.showETA();
        System.out.println(" Booking Confirmed!");

        sc.close();
    }
}
