
import java.util.Scanner;

public class studentmedel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double grade;
        boolean completed;
        System.out.print("Enter letter grade point: ");
        grade = sc.nextDouble();
        System.out.print("Completed semester? (true/false): ");
        completed = sc.nextBoolean();
        if (completed) {
            if (grade >= 3.5) {
                System.out.println("Medal Awarded");
            } else {
                System.out.println("No Medal");
            }
        } else {
            System.out.println("Semester Not Completed");
        }
        sc.close();
    }
}

