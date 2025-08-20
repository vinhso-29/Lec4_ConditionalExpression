package Lec4_ConditionalExpression;

import java.util.Scanner;

public class EvenOrOddChecker1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for an integer
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        // Check if number is even or odd using modulo operator
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }

        scanner.close();
        }
    }
