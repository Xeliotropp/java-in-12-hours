package thirdlesson;

import java.util.Scanner;

public class App {
   public static void main(String[] args) {
       // take input with scanner class and learn how to transform it
       Scanner scanner = new Scanner(System.in);

       System.out.print("Enter your name: ");
       String name = scanner.nextLine();
       System.out.print("Enter your age: ");
       int age = scanner.nextInt();
       /*
        *  -----------COMMON PROBLEM--------------
        *  System.out.print("Enter your age: ");
           int age = scanner.nextInt();
           System.out.print("Enter your name: ");
           String name = scanner.nextLine();
           System.out.println("Your name is " + name + "and you are "+ age + " years old");


            ISSUE : detects the new line character as input 
            FIX:
           System.out.print("Enter your age: ");
           int age = scanner.nextInt();
           scanner.nextLine(); <------------------------------ FIX
           System.out.print("Enter your name: ");
           String name = scanner.nextLine();
           System.out.println("Your name is " + name + "and you are "+ age + " years old");

        *
        * */
       System.out.println("Your name is " + name + "and you are "+ age + " years old");

       if (age >= 1) {
           System.out.println("unc");
       }

       scanner.close(); // **IMPORTANT** when working with scanner you must always close it 
   } 
}
