
import java.util.Scanner;

public class simple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b;
        char operator;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.print("Enter operator: ");
        operator = sc.next().charAt(0);

        if (operator == '+') {
            System.out.println("Result = " + (a + b));
        }
        else if (operator == '-') {
            System.out.println("Result = " + (a - b));
        }
        else if (operator == '*') {
            System.out.println("Result = " + (a * b));
        }
        else if (operator == '/') {
            if (b != 0) {
                System.out.println("Result = " + ((double) a / b));
            } else {
                System.out.println("Cannot divide by zero");
            }
        }
        else {
            System.out.println("Invalid Operator");
        }

        sc.close();
    }
}

