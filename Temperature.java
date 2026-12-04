
import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double c, f;

        System.out.print("Enter Celsius: ");
        c = sc.nextDouble();

        f= (9.0 / 5.0) * c + 32;

        System.out.println("Fahrenheit = " + f);

        sc.close();
    }
}
