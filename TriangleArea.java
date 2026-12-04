
import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double b, h, a;

        System.out.print("Enter base: ");
        b = sc.nextDouble();

        System.out.print("Enter height: ");
        h = sc.nextDouble();

        a = 0.5 * b * h;

        System.out.println("Area of Triangle = " + a);

        sc.close();
    }
}
