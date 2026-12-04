
public class dowhileloop {
    public static void main(String[] args) {

        int i = 2;

        System.out.println("Even:");
        do {
            System.out.print(i+ " ");
            i+= 2;
        } while (i <= 20);

        i=1;

        System.out.println("\nOdd:");

        do {
            System.out.print(i + " ");
            i+= 2;
        } while (i <= 19);
    }
}

