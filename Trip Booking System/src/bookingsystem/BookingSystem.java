package bookingsystem;

import java.util.Scanner;

public class BookingSystem {
    public void bookTour (int packageChoice) {
        System.out.println("Wishing you a fantastic tour filled with amazing experiences and beautiful sights! Enjoy every moment.");
    }

    public void showPackages () {

    }

    public void showTravelTime () {

    }


    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in ) ;
        BookingSystem bookingSystem = null ;

        System.out.println("Welcome To The World Of Travel .");
        System.out.println("Choose The Platform From Which Want Explore The India .");
        System.out.println("1. MakaMyTrip");
        System.out.println("2. Yatra.com");
        System.out.println("3. Direct Booking");

        int choice = sc.nextInt() ;

        switch ( choice ){

            case 1 :
                System.out.println("You Selected MakeMyTrip Platform .");
                bookingSystem = new MakeMyTrip() ;
                break;

            case 2 :
                System.out.println("You Selected Yatra.com Platform .");
                bookingSystem = new Yatra_Com() ;
                break;

            case 3 :
                System.out.println("You Selected Direct_Booking Platform .");
                bookingSystem = new Direct_Booking() ;
                break;

            default:
                System.out.println("Invalid Input .Please Select From Above Three Platform");


        }

        bookingSystem.showPackages();
        bookingSystem.showTravelTime();

        System.out.println("Select Atleast One Package To Explore .");
        int packageChoice = sc.nextInt() ;

        bookingSystem.bookTour(packageChoice);




    }


}
