
import java.util.Scanner;

public class pos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter an integer: ");
        n = sc.nextInt();

        if (n > 0) {
            System.out.println("Positive ");
        } else {
            System.out.println("Not a Positive ");
        }

        sc.close();
    }
}

