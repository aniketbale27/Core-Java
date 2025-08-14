package food_booking;
import java.util.Scanner;

public class BookingProcess {
    public void showMenu() {
        System.out.println("Menu is not available. ");
    }

    public void bookFood(int itemChoice) {
        System.out.println("Booking is not implemented .");
    }

    public void showOrderSummary () {
        System.out.println("No Order Is Placed .");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookingProcess bookingPlatfrom = null;


        System.out.println("Welcome To Our Platform .");
        System.out.println("Please Select The Platform On Which Do You Want To Order !");
        System.out.println("1. Swiggy");
        System.out.println("2. Zomato");
        System.out.println("3. Restaurant");

        String[] platfrom = {" ", "Swiggy", "Zomato", "Restaurant"};
        int restaurantChoice = sc.nextInt();

        switch (restaurantChoice) {
            case 1:
                System.out.println("You Selected " + platfrom[restaurantChoice] + ".");
                bookingPlatfrom = new Swiggy();
                break;

            case 2:
                System.out.println("You Selected " + platfrom[restaurantChoice] + ".");
                bookingPlatfrom = new Zomato();
                break;

            case 3:
                System.out.println("You Selected " + platfrom[restaurantChoice] + ".");
                bookingPlatfrom = new Restaurant();
                break;

            default:
                System.out.println("Invalid Input .");
                System.out.println("Please One's Again");
        }
        bookingPlatfrom.showMenu();
        System.out.println("Select Menu ");
        System.out.println("\nEnter item numbers to order (press 0 to finish):");
        while (true) {
            int itemChoice = sc.nextInt();
            if (itemChoice == 0) {
                bookingPlatfrom.showOrderSummary();
                System.out.println("Thank you for ordering!");
                break;
            } else {
                bookingPlatfrom.bookFood(itemChoice);
            }
        }

        }

    }

