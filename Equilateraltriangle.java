

import java.util.Scanner;

public class Equilateraltriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double s, a;

        System.out.print("Enter side: ");
        s = sc.nextDouble();

        a = (Math.sqrt(3) / 4) * s * s;

        System.out.println("Area = " + a);

        sc.close();
    }
}
