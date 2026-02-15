package sixthlesson;

import java.util.Scanner;

/**
 * App
 */
public class App {

    public static void main(String[] args) {
        // shopping cart program
        Scanner scanner = new Scanner(System.in);
        String item;
        double price;
        int qty;
        char currency = '€';
        double total;
        
        System.out.print("What item would you like to buy? ");

        item = scanner.nextLine();

        System.out.print("What is the price for each? ");
        price = scanner.nextDouble();

        System.out.print("How many do you want? ");
        qty = scanner.nextInt();

        total = price * qty;

        System.out.println(
                "\n\n\n\n--------------YOUR ORDER----------------\n" +
                qty + "x " + item + " ......... " + price + currency +
                "\n\nTOTAL: " + total
                );
        scanner.close();
    }
}
