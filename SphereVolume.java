
import java.util.Scanner;

public class SphereVolume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double r, v;

        System.out.print("Enter radius:");
        r = sc.nextDouble();

        v = (4.0 / 3.0) * Math.PI
                 * r * r * r;

        System.out.println("Volume = " + v);

        sc.close();
    }
}
