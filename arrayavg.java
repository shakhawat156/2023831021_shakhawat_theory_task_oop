
import java.util.Scanner;

public class arrayavg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        double sum = 0;

        System.out.print("Enter number of values: ");
        n = sc.nextInt();

        double[] arr = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            arr[i] = sc.nextDouble();
            sum+= arr[i];
        }

        double avg=sum / n;

        System.out.println("Average = " + avg);

        sc.close();
    }
}
