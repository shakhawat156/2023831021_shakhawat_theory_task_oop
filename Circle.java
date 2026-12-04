
import java.util.Scanner;

public class Circle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double r, a;

        System.out.print("Enter radius: ");
        r = sc.nextDouble();

        a = Math.PI * r * r;

        System.out.println("Area of Circle = " + a);

        sc.close();
    }
}

