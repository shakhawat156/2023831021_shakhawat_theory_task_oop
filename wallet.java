public class wallet {
    static double deposit(double balance, double amount) {
        return balance + amount;
    }
    static double withdraw(double balance, double amount) {
     if (balance >= amount) {
         return balance - amount;
        }
    System.out.println("Insufficient Balance");
        return balance;
    }
    public static void main(String[] args) {
    double balance_1 = 1000;
     double balance_2 = 2000;

     balance_1 = deposit(balance_1, 500);
     balance_2 = withdraw(balance_2, 700);
        System.out.println("Wallet 1: " + balance_1);
    System.out.println("Wallet 2: " + balance_2);
    }
}

