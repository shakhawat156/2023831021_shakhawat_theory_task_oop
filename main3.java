
class Wallet {
    private double balance;
    private String lastWithdrawMode = "none";
    Wallet(double balance) {
   this.balance = balance;
    }
    void withdraw(double amount) {
      if (balance >= amount) {
          balance -= amount;
            lastWithdrawMode = "normal";
        } else {
            System.out.println("insufficient Balance");
        }
    }
    void withdraw(double amount, String mode) {
        if (mode.equals("atm") || mode.equals("online")) {
            if (balance >= amount) {
            balance -= amount;
                lastWithdrawMode = mode;
            } else {
                System.out.println("insufficient Balance");
            }
        } else {
            System.out.println("invalid mode");
        }
    }
    double getBalance() {
        return balance;
    }
    String getLastWithdrawMode() {
        return lastWithdrawMode;
    }
}
public class main3 {
    public static void main(String[] args) {
        Wallet w = new Wallet(5000);
        w.withdraw(500);
        w.withdraw(1000, "atm");
      System.out.println("Balance: " + w.getBalance());
     System.out.println("Last Mode: " + w.getLastWithdrawMode());
    }
}