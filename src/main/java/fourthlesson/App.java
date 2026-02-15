package fourthlesson;

import java.util.Scanner;

/**
 * App
 */
public class App {

    public static void main(String[] args) {
       // mad libs game 

       Scanner scanner = new Scanner(System.in);

       String adjective1;
       String noun1;
       String verb1;

       String adjective2;
       String adjective3;

       System.out.print("Enter an adjective (describe it): ");
       adjective1 = scanner.nextLine();
       System.out.print("Enter a verb: ");
       verb1 = scanner.nextLine();
       System.out.print("Enter an adjective (describe it): ");
       adjective2 = scanner.nextLine();
       System.out.print("Enter a noun (human or an animal): ");
       noun1 = scanner.nextLine();
       System.out.print("Enter an adjective (describe it): ");
       adjective3 = scanner.nextLine();

       System.out.println("\nToday I went to a " + adjective1 + " zoo.");
       System.out.println("In an exhibit I saw a " + noun1 + ".");
       System.out.println(noun1 + " was " + adjective2 + " and " + verb1 + "!");
       System.out.println("I was " + adjective3 + "!");


       scanner.close();
    }
}
