
package Lec4_ConditionalExpression;
import java.util.Scanner;
public class AgeGroupCategorization2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for age
        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        // Check and categorize age
        if (age >= 0 && age <= 12) {
            System.out.println("Child");
        } else if (age >= 13 && age <= 19) {
            System.out.println("Teenager");
        } else if (age >= 20 && age <= 59) {
            System.out.println("Adult");
        } else if (age >= 60) {
            System.out.println("Senior");
        } else {
            System.out.println("Invalid age entered.");
        }

        scanner.close();
    }
}

