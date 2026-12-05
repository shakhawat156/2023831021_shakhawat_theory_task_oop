class wallet2 {
    private double balance;
    private final int id;
    private static int counter = 1;
    wallet2() {
    this(0);
    }

    wallet2(double balance) {
     this.id = counter++;
     this.balance = balance;
    }
    void deposit(double amount) {
        balance += amount;
    }
    void withdraw(double amount) {
      if (balance >= amount) {
         balance -= amount;
        }
    }
    int getId() {
        return id;
    }
    double getBalance() {
        return balance;
    }
}

public class main2 {
    public static void main(String[] args) {
        wallet2 w1 = new wallet2();
        wallet2 w2 = new wallet2(2000);
        System.out.println("Wallet 1 ID: " + w1.getId());
        System.out.println("Wallet 1 Balance: " + w1.getBalance());
        System.out.println("Wallet 2 ID: " + w2.getId());
        System.out.println("Wallet 2 Balance: " + w2.getBalance());
    }
}
