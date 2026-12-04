
import java.util.Scanner;

public class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a, b, c, s, area;

        System.out.print("Enter three sides: ");
        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();

        s = (a + b + c) / 2;

        area = Math.sqrt(s * (s - a) *
                         (s - b) * (s - c));

        System.out.println("Area = " + area);

        sc.close();
    }
}

