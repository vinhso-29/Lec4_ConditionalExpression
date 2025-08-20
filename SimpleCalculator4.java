package Lec4_ConditionalExpression;
import java.util.Scanner;
public class SimpleCalculator4 {  
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so thu nhat: ");
        double a = scanner.nextDouble();
        System.out.print("Nhap so thu hai: ");
        double b = scanner.nextDouble();
        System.out.print("Nhap toan tu (+, -, *, /): ");
        char op = scanner.next().charAt(0);

        switch (op) {
            case '+' -> System.out.println("Ket qua = " + (a + b));
            case '-' -> System.out.println("Ket qua = " + (a - b));
            case '*' -> System.out.println("Ket qua = " + (a * b));
            case '/' -> {
                if (b != 0) System.out.println("Ket qua = " + (a / b));
                else System.out.println("Loi: chia cho 0");
            }
            default -> System.out.println("Toan tu khong hop le");
        }
    }
}