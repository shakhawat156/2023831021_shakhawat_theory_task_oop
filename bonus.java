
import java.util.Scanner;

public class bonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int s, a, bonus;

        System.out.print("Enter sales target percentage: ");
        s = sc.nextInt();

        System.out.print("Enter attendance percentage: ");
        a = sc.nextInt();

        if (s>= 95 && a == 100) {
            bonus = 60;
        }
        else if (s>= 95 && a== 90) {
            bonus = 40;
        }
        else if (s>= 80 && a == 100) {
            bonus = 40;
        }
        else if (s>= 80 && a == 90) {
            bonus = 20;
        }
        else {
            bonus = 5;
        }

        System.out.println("Bonus = " + bonus + "%");

        sc.close();
    }
}

