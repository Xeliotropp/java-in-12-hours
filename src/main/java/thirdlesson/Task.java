package thirdlesson;

import java.util.Scanner;

/**
 * Task
 */
public class Task {

    public static void main(String[] args) {
        // calculate the area of a rectangle

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the side of the rectangle: ");
        double a = scanner.nextInt();
        System.out.print("Enter the other side of the rectangle: ");
        double b = scanner.nextInt();

        double perimeter = a+b;
        double area = a*b;

        System.out.println("The perimeter of the rectangle is " + perimeter + " and the area of the rectangle is: " + area);

        scanner.close();
    }
}
