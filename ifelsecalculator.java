
import java.util.Scanner;

public class ifelsecalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter operator (+, -, *, /):");
        char op = sc.next().charAt(0);

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        if (op == '+') {
            System.out.println("Addition = " + (a + b));

        } else if (op == '-') {
            System.out.println("Subtraction = " + (a - b));

        } else if (op == '*') {
            System.out.println("Multiplication = " + (a * b));

        } else if (op == '/') {

            if (b != 0) {
                System.out.println("Division = " + (a / b));
            } else {
                System.out.println("Cannot divide by zero");
            }

        } else {
            System.out.println("Invalid Operator");
        }

        sc.close();
    }
}
