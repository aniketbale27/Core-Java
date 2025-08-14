import java.util.Scanner;

public class RoomBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Welcome to Room Booking System");
        System.out.println("Choose a booking platform:");
        System.out.println("1. OYO");
        System.out.println("2. Airbnb");
        System.out.println("3. DirectHotel");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        RoomBooking booking;

        switch (choice) {
            case 1:
                booking = new OYO();
                break;
            case 2:
                booking = new Airbnb();
                break;
            case 3:
                booking = new DirectHotel();
                break;
            default:
                System.out.println("Invalid choice. Please restart.");
                sc.close();
                return;
        }

        System.out.println("--- Booking Details ---");
        booking.bookRoom();
        booking.showRoomRates();
        booking.showPolicies();
        System.out.println("Booking Confirmed!");

        sc.close();
    }
}