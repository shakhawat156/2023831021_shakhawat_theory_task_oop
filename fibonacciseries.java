public class fibonacciseries {
    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        System.out.print(a + " " + b + " ");

        for (int i = 2; i < 20; i++) {
            int next = a + b;

            System.out.print(next + " ");

            a = b;
            b = next;
        }
    }
}
