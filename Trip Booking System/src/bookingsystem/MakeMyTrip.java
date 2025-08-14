package bookingsystem;

public class MakeMyTrip extends BookingSystem {
        public void bookTour ( int packageChoice ) {

            System.out.println("Wishing you a fantastic tour filled with amazing experiences and beautiful sights! Enjoy every moment.");
            System.out.println("You Have Selected The Below Package  ");
            String [] showPackages = {" ","North East India Discovery Tour","Golden Triangle Tour (Delhi – Agra – Jaipur)","Himalayan Adventure Tour (Himachal Pradesh / Uttarakhand)","Goa Leisure & Beach Tour","Royal Rajasthan Tour","South India Temple & Backwater Tour"} ;
            System.out.println((packageChoice)+" ." +showPackages[packageChoice]);

        }

        public void showPackages () {
            String [] showPackages = {" ","North East India Discovery Tour","Golden Triangle Tour (Delhi – Agra – Jaipur)","Himalayan Adventure Tour (Himachal Pradesh / Uttarakhand)","Goa Leisure & Beach Tour","Royal Rajasthan Tour","South India Temple & Backwater Tour"} ;
            int [] priceOfPackages = {0,35000,50000,70000,15000,50000,69000} ;

            System.out.println("********** Package Information **********");
            System.out.println( "Place                    Price(Rs.)");
            for ( int i = 1 ; i < showPackages.length ; i++ ){
                System.out.println((i)+" ."+showPackages[i]+"  ---  "+priceOfPackages[i]);
            }


        }

        public void showTravelTime () {
            String [] estimatedTime = {" ","6 Days / 5 Nights" ,"9 Days / 8 Nights","5 Days / 4 Nights","13 Days / 12 Nights","11 Days / 10 Nights","12 Days / 11 Nights"};
            String [] showPackages = {" ","North East India Discovery Tour","Golden Triangle Tour (Delhi – Agra – Jaipur)","Himalayan Adventure Tour (Himachal Pradesh / Uttarakhand)","Goa Leisure & Beach Tour","Royal Rajasthan Tour","South India Temple & Backwater Tour"} ;
            System.out.println("********** Estimated Time **********");
            for ( int i = 1 ; i < estimatedTime.length ; i++ ){
                System.out.println((i)+" ."+showPackages[i]+"  ---  "+estimatedTime[i]);
            }

        }


    }


