 class walletencapsulation {
 private double balance;
    walletencapsulation(double balance) {
        this.balance = balance;
    }
    void deposit(double amount) {
        balance += amount;
    }
    void withdraw(double amount) {
        if (balance >= amount) {
         balance -= amount;
        } else {
         System.out.println("Insufficient Balance");
        }
    }
    double getBalance() {
        return balance;
    }
}
public class main {
    public static void main(String[] args) {

        walletencapsulation w = new walletencapsulation(1000);

        w.deposit(500);
        w.withdraw(300);

        System.out.println("Balance: " + w.getBalance());
    }
}
