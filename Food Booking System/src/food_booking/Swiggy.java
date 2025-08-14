package food_booking;
import java.util.* ;

public class Swiggy extends BookingProcess{

    String[] menu = {"", "Tandoori Chicken", "Afgani Chicken", "Paneer Tikka Roll", "Jeera Rice", "Chicken Biryani", "Roti", "Butter Roti"};
     int[] price = {0, 360, 400, 100, 120, 200, 20, 35};

     List<String> orderedItems = new ArrayList<>();
     int total = 0;

    public void showMenu() {
        System.out.println("\n********** MENU **********");
        for (int i = 1; i < menu.length; i++) {
            System.out.println(i + ". " + menu[i] + " - Rs. " + price[i]);
        }
    }

    public void bookFood(int itemChoice) {
        if (itemChoice >= 1 && itemChoice < menu.length) {
            String item = menu[itemChoice];
            int itemPrice = price[itemChoice];
            orderedItems.add(item + " - Rs. " + itemPrice);
            total += itemPrice;
            System.out.println("Added: " + item + " (Rs. " + itemPrice + ")");
        } else {
            System.out.println("Invalid item number.");
        }
    }

    public void showOrderSummary() {
        System.out.println("\n********** ORDER SUMMARY **********");
        if (orderedItems.isEmpty()) {
            System.out.println("No items ordered.");
        } else {
            for (String item : orderedItems) {
                System.out.println(item);
            }
            System.out.println("-----------------------------");
            System.out.println("Total Amount: Rs. " + total);
        }
    }


}





