
package Lec4_ConditionalExpression;
import java.util.Scanner;
public class DayOfTheWeek5 {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so (1-7): ");
        int d = scanner.nextInt();
        String day;
        switch (d) {
            case 1 -> day = "Chu Nhat";
            case 2 -> day = "Thu Hai";
            case 3 -> day = "Thu Ba";
            case 4 -> day = "Thu Tư";
            case 5 -> day = "Thu Năm";
            case 6 -> day = "Thu Sau";
            case 7 -> day = "Thu Bay";
            default -> day = "So khong hop le";
        }
        System.out.println(day);
    }
}
